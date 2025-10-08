package com.tencent.thumbplayer.core.downloadproxy.service;

import android.app.ActivityManager;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.text.TextUtils;
import com.tencent.thumbplayer.core.downloadproxy.aidl.ITPDownloadProxyAidl;
import com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPlayListenerAidl;
import com.tencent.thumbplayer.core.downloadproxy.aidl.ITPPreLoadListenerAidl;
import com.tencent.thumbplayer.core.downloadproxy.aidl.TPDownloadParamAidl;
import com.tencent.thumbplayer.core.downloadproxy.aidl.TPDownloadProxyFactoryAidl;
import com.tencent.thumbplayer.core.downloadproxy.api.ITPDLProxyLogListener;
import com.tencent.thumbplayer.core.downloadproxy.api.ITPDownloadProxy;
import com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener;
import com.tencent.thumbplayer.core.downloadproxy.api.ITPPreLoadListener;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDLProxyInitParam;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadParam;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyFactory;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyHelper;
import com.tencent.thumbplayer.core.downloadproxy.apiinner.TPListenerManager;
import com.tencent.thumbplayer.core.downloadproxy.jni.TPDownloadProxyNative;
import com.tencent.thumbplayer.core.downloadproxy.utils.TPDLProxyLog;
import com.tencent.thumbplayer.core.downloadproxy.utils.TPDLProxyUtils;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes14.dex */
public class TPDownloadProxyService extends Service {
    private static final String FILE_NAME = "TPDownloadProxyService";
    private int pid = -1;
    private TPDownloadProxyFactoryAidl.Stub downloadProxyFactory = null;

    public class DownloadProxy extends ITPDownloadProxyAidl.Stub {
        private ITPDownloadProxy downloadProxy;

        /* renamed from: com.tencent.thumbplayer.core.downloadproxy.service.TPDownloadProxyService$DownloadProxy$3 */
        public class AnonymousClass3 implements ITPPreLoadListener {
            final /* synthetic */ ITPPreLoadListenerAidl val$preloadListener;

            public AnonymousClass3(ITPPreLoadListenerAidl iTPPreLoadListenerAidl) {
                iTPPreLoadListenerAidl = iTPPreLoadListenerAidl;
            }

            @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPreLoadListener
            public void onPrepareDownloadProgressUpdate(int i16, int i17, long j16, long j17, String str) {
                try {
                    ITPPreLoadListenerAidl iTPPreLoadListenerAidl = iTPPreLoadListenerAidl;
                    if (iTPPreLoadListenerAidl != null) {
                        iTPPreLoadListenerAidl.onPrepareDownloadProgressUpdate(i16, i17, j16, j17, str);
                    }
                } catch (Throwable th6) {
                    TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "onPrepareDownloadProgressUpdate failed, error:" + th6.toString());
                }
            }

            @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPreLoadListener
            public void onPrepareError(int i16, int i17, String str) {
                try {
                    ITPPreLoadListenerAidl iTPPreLoadListenerAidl = iTPPreLoadListenerAidl;
                    if (iTPPreLoadListenerAidl != null) {
                        iTPPreLoadListenerAidl.onPrepareError(i16, i17, str);
                    }
                } catch (Throwable th6) {
                    TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "onPrepareError failed, error:" + th6.toString());
                }
            }

            @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPreLoadListener
            public void onPrepareOK() {
                try {
                    ITPPreLoadListenerAidl iTPPreLoadListenerAidl = iTPPreLoadListenerAidl;
                    if (iTPPreLoadListenerAidl != null) {
                        iTPPreLoadListenerAidl.onPrepareOK();
                    }
                } catch (Throwable th6) {
                    TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "onPrepareOK failed, error:" + th6.toString());
                }
            }
        }

        /* renamed from: com.tencent.thumbplayer.core.downloadproxy.service.TPDownloadProxyService$DownloadProxy$4 */
        public class AnonymousClass4 implements ITPPreLoadListener {
            final /* synthetic */ ITPPreLoadListenerAidl val$preloadListener;

            public AnonymousClass4(ITPPreLoadListenerAidl iTPPreLoadListenerAidl) {
                iTPPreLoadListenerAidl = iTPPreLoadListenerAidl;
            }

            @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPreLoadListener
            public void onPrepareDownloadProgressUpdate(int i16, int i17, long j16, long j17, String str) {
                try {
                    ITPPreLoadListenerAidl iTPPreLoadListenerAidl = iTPPreLoadListenerAidl;
                    if (iTPPreLoadListenerAidl != null) {
                        iTPPreLoadListenerAidl.onPrepareDownloadProgressUpdate(i16, i17, j16, j17, str);
                    }
                } catch (Throwable th6) {
                    TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "onPrepareDownloadProgressUpdate failed, error:" + th6.toString());
                }
            }

            @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPreLoadListener
            public void onPrepareError(int i16, int i17, String str) {
                try {
                    ITPPreLoadListenerAidl iTPPreLoadListenerAidl = iTPPreLoadListenerAidl;
                    if (iTPPreLoadListenerAidl != null) {
                        iTPPreLoadListenerAidl.onPrepareError(i16, i17, str);
                    }
                } catch (Throwable th6) {
                    TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "onPrepareError failed, error:" + th6.toString());
                }
            }

            @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPreLoadListener
            public void onPrepareOK() {
                try {
                    ITPPreLoadListenerAidl iTPPreLoadListenerAidl = iTPPreLoadListenerAidl;
                    if (iTPPreLoadListenerAidl != null) {
                        iTPPreLoadListenerAidl.onPrepareOK();
                    }
                } catch (Throwable th6) {
                    TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "onPrepareOK failed, error:" + th6.toString());
                }
            }
        }

        public DownloadProxy(int i16) {
            this.downloadProxy = null;
            this.downloadProxy = TPDownloadProxyFactory.getTPDownloadProxy(i16);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPDownloadProxyAidl
        public int checkResourceStatus(String str, String str2, int i16) {
            try {
                return this.downloadProxy.checkResourceStatus(str, str2, i16);
            } catch (Throwable th6) {
                TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "checkResourceStatus failed, error:" + th6.toString());
                return -1;
            }
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPDownloadProxyAidl
        public int clearCache(String str, String str2, int i16) {
            try {
                return this.downloadProxy.clearCache(str, str2, i16);
            } catch (Throwable th6) {
                TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "checkResourceStatus failed, error:" + th6.toString());
                return -1;
            }
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPDownloadProxyAidl
        public String getClipPlayUrl(int i16, int i17, int i18) {
            return this.downloadProxy.getClipPlayUrl(i16, i17, i18);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPDownloadProxyAidl
        public String getNativeInfo(int i16) {
            try {
                return this.downloadProxy.getNativeInfo(i16);
            } catch (Throwable th6) {
                TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "getNativeInfo failed, error:" + th6.toString());
                return null;
            }
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPDownloadProxyAidl
        public String getPlayErrorCodeStr(int i16) {
            return this.downloadProxy.getPlayErrorCodeStr(i16);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPDownloadProxyAidl
        public String getPlayUrl(int i16, int i17) {
            return this.downloadProxy.getPlayUrl(i16, i17);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPDownloadProxyAidl
        public long getResourceSize(String str, String str2) {
            try {
                return this.downloadProxy.getResourceSize(str, str2);
            } catch (Throwable th6) {
                TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "getResourceSize failed, error:" + th6.toString());
                return -1L;
            }
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPDownloadProxyAidl
        public int init(String str) {
            try {
                TPDLProxyInitParam tPDLProxyInitParam = (TPDLProxyInitParam) TPDLProxyUtils.serializeToObject(str);
                if (tPDLProxyInitParam != null) {
                    return this.downloadProxy.init(TPDownloadProxyHelper.getContext(), tPDLProxyInitParam);
                }
                TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "param is null");
                return -1;
            } catch (Throwable th6) {
                TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "init failed, error:" + th6.toString());
                return -2;
            }
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPDownloadProxyAidl
        public int pauseDownload(int i16) {
            return this.downloadProxy.pauseDownload(i16);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPDownloadProxyAidl
        public void pushEvent(int i16) {
            this.downloadProxy.pushEvent(i16);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPDownloadProxyAidl
        public int resumeDownload(int i16) {
            return this.downloadProxy.resumeDownload(i16);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPDownloadProxyAidl
        public boolean setClipInfo(int i16, int i17, String str, TPDownloadParamAidl tPDownloadParamAidl) {
            return this.downloadProxy.setClipInfo(i16, i17, str, new TPDownloadParam(tPDownloadParamAidl.getUrlList(), tPDownloadParamAidl.getDlType(), tPDownloadParamAidl.getExtInfoMap()));
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPDownloadProxyAidl
        public void setMaxStorageSizeMB(long j16) {
            this.downloadProxy.setMaxStorageSizeMB(j16);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPDownloadProxyAidl
        public void setPlayState(int i16, int i17) {
            this.downloadProxy.setPlayState(i16, i17);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPDownloadProxyAidl
        public void setUserData(Map map) {
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    if (entry != null) {
                        try {
                            if (entry.getValue() != null) {
                                this.downloadProxy.setUserData((String) entry.getKey(), entry.getValue());
                            }
                        } catch (Throwable th6) {
                            TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "setUserData failed, error:" + th6.toString());
                        }
                    }
                }
            }
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPDownloadProxyAidl
        public int startClipPlay(String str, int i16, ITPPlayListenerAidl iTPPlayListenerAidl) {
            return this.downloadProxy.startClipPlay(str, i16, new ITPPlayListener() { // from class: com.tencent.thumbplayer.core.downloadproxy.service.TPDownloadProxyService.DownloadProxy.2
                final /* synthetic */ ITPPlayListenerAidl val$playListener;

                public AnonymousClass2(ITPPlayListenerAidl iTPPlayListenerAidl2) {
                    iTPPlayListenerAidl = iTPPlayListenerAidl2;
                }

                @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
                public long getAdvRemainTime() {
                    try {
                        ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                        if (iTPPlayListenerAidl2 != null) {
                            return iTPPlayListenerAidl2.getAdvRemainTime();
                        }
                        return -1L;
                    } catch (Throwable th6) {
                        TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "getAdvRemainTime failed, error:" + th6.toString());
                        return -1L;
                    }
                }

                @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
                public String getContentType(int i17, String str2, String str3) {
                    try {
                        ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                        return iTPPlayListenerAidl2 != null ? iTPPlayListenerAidl2.getContentType(i17, str2, str3) : "";
                    } catch (Throwable th6) {
                        TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "getContentType key failed, error:" + th6.toString());
                        return "";
                    }
                }

                @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
                public int getCurrentPlayClipNo() {
                    try {
                        ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                        if (iTPPlayListenerAidl2 != null) {
                            return iTPPlayListenerAidl2.getCurrentPlayClipNo();
                        }
                        return -1;
                    } catch (Throwable th6) {
                        TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "getCurrentPlayClipNo failed, error:" + th6.toString());
                        return -1;
                    }
                }

                @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
                public long getCurrentPlayOffset() {
                    try {
                        ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                        if (iTPPlayListenerAidl2 != null) {
                            return iTPPlayListenerAidl2.getCurrentPlayOffset();
                        }
                        return -1L;
                    } catch (Throwable th6) {
                        TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "getCurrentPlayOffset failed, error:" + th6.toString());
                        return -1L;
                    }
                }

                @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
                public long getCurrentPosition() {
                    try {
                        ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                        if (iTPPlayListenerAidl2 != null) {
                            return iTPPlayListenerAidl2.getCurrentPosition();
                        }
                        return -1L;
                    } catch (Throwable th6) {
                        TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "getCurrentPosition failed, error:" + th6.toString());
                        return -1L;
                    }
                }

                @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
                public String getDataFilePath(int i17, String str2, String str3) {
                    try {
                        ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                        return iTPPlayListenerAidl2 != null ? iTPPlayListenerAidl2.getDataFilePath(i17, str2, str3) : "";
                    } catch (Throwable th6) {
                        TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "getDataFilePath key failed, error:" + th6.toString());
                        return "";
                    }
                }

                @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
                public long getDataTotalSize(int i17, String str2, String str3) {
                    try {
                        ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                        if (iTPPlayListenerAidl2 != null) {
                            return iTPPlayListenerAidl2.getDataTotalSize(i17, str2, str3);
                        }
                        return -1L;
                    } catch (Throwable th6) {
                        TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "getDataTotalSize key failed, error:" + th6.toString());
                        return -1L;
                    }
                }

                @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
                public String getM3U8Content(int i17, String str2, String str3) {
                    try {
                        ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                        return iTPPlayListenerAidl2 != null ? iTPPlayListenerAidl2.getM3U8Content(i17, str2, str3) : "";
                    } catch (Throwable th6) {
                        TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "getM3U8Content key failed, error:" + th6.toString());
                        return "";
                    }
                }

                @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
                public Object getPlayInfo(long j16) {
                    try {
                        ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                        if (iTPPlayListenerAidl2 != null) {
                            return iTPPlayListenerAidl2.getPlayInfo(Long.toString(j16));
                        }
                        return null;
                    } catch (Throwable th6) {
                        TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "getPlayInfo type failed, error:" + th6.toString());
                        return null;
                    }
                }

                @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
                public long getPlayerBufferLength() {
                    try {
                        ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                        if (iTPPlayListenerAidl2 != null) {
                            return iTPPlayListenerAidl2.getPlayerBufferLength();
                        }
                        return -1L;
                    } catch (Throwable th6) {
                        TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "getPlayerBufferLength failed, error:" + th6.toString());
                        return -1L;
                    }
                }

                @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
                public void onDownloadCdnUrlExpired(Map<String, String> map) {
                    try {
                        ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                        if (iTPPlayListenerAidl2 != null) {
                            iTPPlayListenerAidl2.onDownloadCdnUrlExpired(map);
                        }
                    } catch (Throwable th6) {
                        TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "onDownloadCdnUrlExpired failed, error:" + th6.toString());
                    }
                }

                @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
                public void onDownloadCdnUrlInfoUpdate(String str2, String str3, String str4, String str5) {
                    try {
                        ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                        if (iTPPlayListenerAidl2 != null) {
                            iTPPlayListenerAidl2.onDownloadCdnUrlInfoUpdate(str2, str3, str4, str5);
                        }
                    } catch (Throwable th6) {
                        TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "onDownloadCdnUrlInfoUpdate failed, error:" + th6.toString());
                    }
                }

                @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
                public void onDownloadCdnUrlUpdate(String str2) {
                    try {
                        ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                        if (iTPPlayListenerAidl2 != null) {
                            iTPPlayListenerAidl2.onDownloadCdnUrlUpdate(str2);
                        }
                    } catch (Throwable th6) {
                        TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "onDownloadCdnUrlUpdate failed, error:" + th6.toString());
                    }
                }

                @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
                public void onDownloadError(int i17, int i18, String str2) {
                    try {
                        ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                        if (iTPPlayListenerAidl2 != null) {
                            iTPPlayListenerAidl2.onDownloadError(i17, i18, str2);
                        }
                    } catch (Throwable th6) {
                        TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "onDownloadError failed, error:" + th6.toString());
                    }
                }

                @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
                public void onDownloadFinish() {
                    try {
                        ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                        if (iTPPlayListenerAidl2 != null) {
                            iTPPlayListenerAidl2.onDownloadFinish();
                        }
                    } catch (Throwable th6) {
                        TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "onDownloadFinish failed, error:" + th6.toString());
                    }
                }

                @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
                public void onDownloadProgressUpdate(int i17, int i18, long j16, long j17, String str2) {
                    try {
                        ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                        if (iTPPlayListenerAidl2 != null) {
                            iTPPlayListenerAidl2.onDownloadProgressUpdate(i17, i18, j16, j17, str2);
                        }
                    } catch (Throwable th6) {
                        TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "onDownloadProgressUpdate failed, error:" + th6.toString());
                    }
                }

                @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
                public void onDownloadProtocolUpdate(String str2, String str3) {
                    try {
                        ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                        if (iTPPlayListenerAidl2 != null) {
                            iTPPlayListenerAidl2.onDownloadProtocolUpdate(str2, str3);
                        }
                    } catch (Throwable th6) {
                        TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "onDownloadProtocolUpdate failed, error:" + th6.toString());
                    }
                }

                @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
                public void onDownloadStatusUpdate(int i17) {
                    try {
                        ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                        if (iTPPlayListenerAidl2 != null) {
                            iTPPlayListenerAidl2.onDownloadStatusUpdate(i17);
                        }
                    } catch (Throwable th6) {
                        TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "onDownloadStatusUpdate failed, error:" + th6.toString());
                    }
                }

                @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
                public Object onPlayCallback(int i17, Object obj, Object obj2, Object obj3, Object obj4) {
                    try {
                        ArrayList arrayList = new ArrayList();
                        if (obj != null) {
                            arrayList.add(obj);
                        }
                        if (obj != null) {
                            arrayList.add(obj2);
                        }
                        if (obj != null) {
                            arrayList.add(obj3);
                        }
                        ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                        if (iTPPlayListenerAidl2 == null) {
                            return null;
                        }
                        iTPPlayListenerAidl2.onPlayCallback(i17, arrayList);
                        return null;
                    } catch (Throwable th6) {
                        TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "onPlayCallback failed, error:" + th6.toString());
                        return null;
                    }
                }

                @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
                public int onReadData(int i17, String str2, String str3, long j16, long j17) {
                    try {
                        ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                        if (iTPPlayListenerAidl2 != null) {
                            return iTPPlayListenerAidl2.onReadData(i17, str2, str3, j16, j17);
                        }
                        return -1;
                    } catch (Throwable th6) {
                        TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "onReadData key failed, error:" + th6.toString());
                        return -1;
                    }
                }

                @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
                public int onStartReadData(int i17, String str2, String str3, long j16, long j17) {
                    try {
                        ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                        if (iTPPlayListenerAidl2 != null) {
                            return iTPPlayListenerAidl2.onStartReadData(i17, str2, str3, j16, j17);
                        }
                        return -1;
                    } catch (Throwable th6) {
                        TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "onStartReadData key failed, error:" + th6.toString());
                        return -1;
                    }
                }

                @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
                public int onStopReadData(int i17, String str2, String str3, int i18) {
                    try {
                        ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                        if (iTPPlayListenerAidl2 != null) {
                            return iTPPlayListenerAidl2.onStopReadData(i17, str2, str3, i18);
                        }
                        return -1;
                    } catch (Throwable th6) {
                        TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "onStopReadData key failed, error:" + th6.toString());
                        return -1;
                    }
                }

                @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
                public Object getPlayInfo(String str2) {
                    try {
                        ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                        if (iTPPlayListenerAidl2 != null) {
                            return iTPPlayListenerAidl2.getPlayInfo(str2);
                        }
                        return null;
                    } catch (Throwable th6) {
                        TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "getPlayInfo key failed, error:" + th6.toString());
                        return null;
                    }
                }
            });
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPDownloadProxyAidl
        public int startClipPreload(String str, int i16, ITPPreLoadListenerAidl iTPPreLoadListenerAidl) {
            return this.downloadProxy.startClipPreload(str, i16, new ITPPreLoadListener() { // from class: com.tencent.thumbplayer.core.downloadproxy.service.TPDownloadProxyService.DownloadProxy.4
                final /* synthetic */ ITPPreLoadListenerAidl val$preloadListener;

                public AnonymousClass4(ITPPreLoadListenerAidl iTPPreLoadListenerAidl2) {
                    iTPPreLoadListenerAidl = iTPPreLoadListenerAidl2;
                }

                @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPreLoadListener
                public void onPrepareDownloadProgressUpdate(int i162, int i17, long j16, long j17, String str2) {
                    try {
                        ITPPreLoadListenerAidl iTPPreLoadListenerAidl2 = iTPPreLoadListenerAidl;
                        if (iTPPreLoadListenerAidl2 != null) {
                            iTPPreLoadListenerAidl2.onPrepareDownloadProgressUpdate(i162, i17, j16, j17, str2);
                        }
                    } catch (Throwable th6) {
                        TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "onPrepareDownloadProgressUpdate failed, error:" + th6.toString());
                    }
                }

                @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPreLoadListener
                public void onPrepareError(int i162, int i17, String str2) {
                    try {
                        ITPPreLoadListenerAidl iTPPreLoadListenerAidl2 = iTPPreLoadListenerAidl;
                        if (iTPPreLoadListenerAidl2 != null) {
                            iTPPreLoadListenerAidl2.onPrepareError(i162, i17, str2);
                        }
                    } catch (Throwable th6) {
                        TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "onPrepareError failed, error:" + th6.toString());
                    }
                }

                @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPreLoadListener
                public void onPrepareOK() {
                    try {
                        ITPPreLoadListenerAidl iTPPreLoadListenerAidl2 = iTPPreLoadListenerAidl;
                        if (iTPPreLoadListenerAidl2 != null) {
                            iTPPreLoadListenerAidl2.onPrepareOK();
                        }
                    } catch (Throwable th6) {
                        TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "onPrepareOK failed, error:" + th6.toString());
                    }
                }
            });
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPDownloadProxyAidl
        public int startPlay(String str, TPDownloadParamAidl tPDownloadParamAidl, ITPPlayListenerAidl iTPPlayListenerAidl) {
            try {
                return this.downloadProxy.startPlay(str, new TPDownloadParam(tPDownloadParamAidl.getUrlList(), tPDownloadParamAidl.getDlType(), tPDownloadParamAidl.getExtInfoMap()), new ITPPlayListener() { // from class: com.tencent.thumbplayer.core.downloadproxy.service.TPDownloadProxyService.DownloadProxy.1
                    final /* synthetic */ ITPPlayListenerAidl val$playListener;

                    public AnonymousClass1(ITPPlayListenerAidl iTPPlayListenerAidl2) {
                        iTPPlayListenerAidl = iTPPlayListenerAidl2;
                    }

                    @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
                    public long getAdvRemainTime() {
                        try {
                            ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                            if (iTPPlayListenerAidl2 != null) {
                                return iTPPlayListenerAidl2.getAdvRemainTime();
                            }
                            return -1L;
                        } catch (Throwable th6) {
                            TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "getAdvRemainTime failed, error:" + th6.toString());
                            return -1L;
                        }
                    }

                    @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
                    public String getContentType(int i16, String str2, String str3) {
                        try {
                            ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                            return iTPPlayListenerAidl2 != null ? iTPPlayListenerAidl2.getContentType(i16, str2, str3) : "";
                        } catch (Throwable th6) {
                            TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "getContentType key failed, error:" + th6.toString());
                            return "";
                        }
                    }

                    @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
                    public int getCurrentPlayClipNo() {
                        try {
                            ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                            if (iTPPlayListenerAidl2 != null) {
                                return iTPPlayListenerAidl2.getCurrentPlayClipNo();
                            }
                            return -1;
                        } catch (Throwable th6) {
                            TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "getCurrentPlayClipInfo failed, error:" + th6.toString());
                            return -1;
                        }
                    }

                    @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
                    public long getCurrentPlayOffset() {
                        try {
                            ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                            if (iTPPlayListenerAidl2 != null) {
                                return iTPPlayListenerAidl2.getCurrentPlayOffset();
                            }
                            return -1L;
                        } catch (Throwable th6) {
                            TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "getCurrentPlayOffset failed, error:" + th6.toString());
                            return -1L;
                        }
                    }

                    @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
                    public long getCurrentPosition() {
                        try {
                            ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                            if (iTPPlayListenerAidl2 != null) {
                                return iTPPlayListenerAidl2.getCurrentPosition();
                            }
                            return -1L;
                        } catch (Throwable th6) {
                            TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "getCurrentPosition failed, error:" + th6.toString());
                            return -1L;
                        }
                    }

                    @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
                    public String getDataFilePath(int i16, String str2, String str3) {
                        try {
                            ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                            return iTPPlayListenerAidl2 != null ? iTPPlayListenerAidl2.getDataFilePath(i16, str2, str3) : "";
                        } catch (Throwable th6) {
                            TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "getDataFilePath key failed, error:" + th6.toString());
                            return "";
                        }
                    }

                    @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
                    public long getDataTotalSize(int i16, String str2, String str3) {
                        try {
                            ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                            if (iTPPlayListenerAidl2 != null) {
                                return iTPPlayListenerAidl2.getDataTotalSize(i16, str2, str3);
                            }
                            return -1L;
                        } catch (Throwable th6) {
                            TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "getDataTotalSize key failed, error:" + th6.toString());
                            return -1L;
                        }
                    }

                    @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
                    public String getM3U8Content(int i16, String str2, String str3) {
                        try {
                            ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                            return iTPPlayListenerAidl2 != null ? iTPPlayListenerAidl2.getM3U8Content(i16, str2, str3) : "";
                        } catch (Throwable th6) {
                            TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "getM3U8Content key failed, error:" + th6.toString());
                            return "";
                        }
                    }

                    @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
                    public Object getPlayInfo(long j16) {
                        try {
                            return iTPPlayListenerAidl.getPlayInfo(Long.toString(j16));
                        } catch (Throwable th6) {
                            TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "getPlayInfo type failed, error:" + th6.toString());
                            return null;
                        }
                    }

                    @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
                    public long getPlayerBufferLength() {
                        try {
                            ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                            if (iTPPlayListenerAidl2 != null) {
                                return iTPPlayListenerAidl2.getPlayerBufferLength();
                            }
                            return -1L;
                        } catch (Throwable th6) {
                            TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "getPlayerBufferLength failed, error:" + th6.toString());
                            return -1L;
                        }
                    }

                    @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
                    public void onDownloadCdnUrlExpired(Map<String, String> map) {
                        try {
                            ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                            if (iTPPlayListenerAidl2 != null) {
                                iTPPlayListenerAidl2.onDownloadCdnUrlExpired(map);
                            }
                        } catch (Throwable th6) {
                            TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "onDownloadCdnUrlExpired failed, error:" + th6.toString());
                        }
                    }

                    @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
                    public void onDownloadCdnUrlInfoUpdate(String str2, String str3, String str4, String str5) {
                        try {
                            ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                            if (iTPPlayListenerAidl2 != null) {
                                iTPPlayListenerAidl2.onDownloadCdnUrlInfoUpdate(str2, str3, str4, str5);
                            }
                        } catch (Throwable th6) {
                            TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "onDownloadCdnUrlInfoUpdate failed, error:" + th6.toString());
                        }
                    }

                    @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
                    public void onDownloadCdnUrlUpdate(String str2) {
                        try {
                            ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                            if (iTPPlayListenerAidl2 != null) {
                                iTPPlayListenerAidl2.onDownloadCdnUrlUpdate(str2);
                            }
                        } catch (Throwable th6) {
                            TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "onDownloadCdnUrlUpdate failed, error:" + th6.toString());
                        }
                    }

                    @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
                    public void onDownloadError(int i16, int i17, String str2) {
                        try {
                            ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                            if (iTPPlayListenerAidl2 != null) {
                                iTPPlayListenerAidl2.onDownloadError(i16, i17, str2);
                            }
                        } catch (Throwable th6) {
                            TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "onDownloadError failed, error:" + th6.toString());
                        }
                    }

                    @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
                    public void onDownloadFinish() {
                        try {
                            ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                            if (iTPPlayListenerAidl2 != null) {
                                iTPPlayListenerAidl2.onDownloadFinish();
                            }
                        } catch (Throwable th6) {
                            TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "onDownlaodFinish failed, error:" + th6.toString());
                        }
                    }

                    @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
                    public void onDownloadProgressUpdate(int i16, int i17, long j16, long j17, String str2) {
                        try {
                            ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                            if (iTPPlayListenerAidl2 != null) {
                                iTPPlayListenerAidl2.onDownloadProgressUpdate(i16, i17, j16, j17, str2);
                            }
                        } catch (Throwable th6) {
                            TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "onDownlaodProgressUpdate failed, error:" + th6.toString());
                        }
                    }

                    @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
                    public void onDownloadProtocolUpdate(String str2, String str3) {
                        try {
                            ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                            if (iTPPlayListenerAidl2 != null) {
                                iTPPlayListenerAidl2.onDownloadProtocolUpdate(str2, str3);
                            }
                        } catch (Throwable th6) {
                            TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "onDownloadProtocolUpdate failed, error:" + th6.toString());
                        }
                    }

                    @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
                    public void onDownloadStatusUpdate(int i16) {
                        try {
                            ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                            if (iTPPlayListenerAidl2 != null) {
                                iTPPlayListenerAidl2.onDownloadStatusUpdate(i16);
                            }
                        } catch (Throwable th6) {
                            TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "onDownloadStatusUpdate failed, error:" + th6.toString());
                        }
                    }

                    @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
                    public Object onPlayCallback(int i16, Object obj, Object obj2, Object obj3, Object obj4) {
                        try {
                            ArrayList arrayList = new ArrayList();
                            if (obj != null) {
                                arrayList.add(obj);
                            }
                            if (obj2 != null) {
                                arrayList.add(obj2);
                            }
                            if (obj3 != null) {
                                arrayList.add(obj3);
                            }
                            ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                            if (iTPPlayListenerAidl2 == null) {
                                return null;
                            }
                            iTPPlayListenerAidl2.onPlayCallback(i16, arrayList);
                            return null;
                        } catch (Throwable th6) {
                            TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "onPlayCallback failed, error:" + th6.toString());
                            return null;
                        }
                    }

                    @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
                    public int onReadData(int i16, String str2, String str3, long j16, long j17) {
                        try {
                            ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                            if (iTPPlayListenerAidl2 != null) {
                                return iTPPlayListenerAidl2.onReadData(i16, str2, str3, j16, j17);
                            }
                            return -1;
                        } catch (Throwable th6) {
                            TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "onReadData key failed, error:" + th6.toString());
                            return -1;
                        }
                    }

                    @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
                    public int onStartReadData(int i16, String str2, String str3, long j16, long j17) {
                        try {
                            ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                            if (iTPPlayListenerAidl2 != null) {
                                return iTPPlayListenerAidl2.onStartReadData(i16, str2, str3, j16, j17);
                            }
                            return -1;
                        } catch (Throwable th6) {
                            TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "onStartReadData key failed, error:" + th6.toString());
                            return -1;
                        }
                    }

                    @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
                    public int onStopReadData(int i16, String str2, String str3, int i17) {
                        try {
                            ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                            if (iTPPlayListenerAidl2 != null) {
                                return iTPPlayListenerAidl2.onStopReadData(i16, str2, str3, i17);
                            }
                            return -1;
                        } catch (Throwable th6) {
                            TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "onStopReadData key failed, error:" + th6.toString());
                            return -1;
                        }
                    }

                    @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
                    public Object getPlayInfo(String str2) {
                        try {
                            return iTPPlayListenerAidl.getPlayInfo(str2);
                        } catch (Throwable th6) {
                            TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "getPlayInfo key failed, error:" + th6.toString());
                            return null;
                        }
                    }
                });
            } catch (Throwable th6) {
                TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "startPlay failed, error:" + th6.toString());
                return -1;
            }
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPDownloadProxyAidl
        public int startPreload(String str, TPDownloadParamAidl tPDownloadParamAidl, ITPPreLoadListenerAidl iTPPreLoadListenerAidl) {
            return this.downloadProxy.startPreload(str, new TPDownloadParam(tPDownloadParamAidl.getUrlList(), tPDownloadParamAidl.getDlType(), tPDownloadParamAidl.getExtInfoMap()), new ITPPreLoadListener() { // from class: com.tencent.thumbplayer.core.downloadproxy.service.TPDownloadProxyService.DownloadProxy.3
                final /* synthetic */ ITPPreLoadListenerAidl val$preloadListener;

                public AnonymousClass3(ITPPreLoadListenerAidl iTPPreLoadListenerAidl2) {
                    iTPPreLoadListenerAidl = iTPPreLoadListenerAidl2;
                }

                @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPreLoadListener
                public void onPrepareDownloadProgressUpdate(int i16, int i17, long j16, long j17, String str2) {
                    try {
                        ITPPreLoadListenerAidl iTPPreLoadListenerAidl2 = iTPPreLoadListenerAidl;
                        if (iTPPreLoadListenerAidl2 != null) {
                            iTPPreLoadListenerAidl2.onPrepareDownloadProgressUpdate(i16, i17, j16, j17, str2);
                        }
                    } catch (Throwable th6) {
                        TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "onPrepareDownloadProgressUpdate failed, error:" + th6.toString());
                    }
                }

                @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPreLoadListener
                public void onPrepareError(int i16, int i17, String str2) {
                    try {
                        ITPPreLoadListenerAidl iTPPreLoadListenerAidl2 = iTPPreLoadListenerAidl;
                        if (iTPPreLoadListenerAidl2 != null) {
                            iTPPreLoadListenerAidl2.onPrepareError(i16, i17, str2);
                        }
                    } catch (Throwable th6) {
                        TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "onPrepareError failed, error:" + th6.toString());
                    }
                }

                @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPreLoadListener
                public void onPrepareOK() {
                    try {
                        ITPPreLoadListenerAidl iTPPreLoadListenerAidl2 = iTPPreLoadListenerAidl;
                        if (iTPPreLoadListenerAidl2 != null) {
                            iTPPreLoadListenerAidl2.onPrepareOK();
                        }
                    } catch (Throwable th6) {
                        TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "onPrepareOK failed, error:" + th6.toString());
                    }
                }
            });
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPDownloadProxyAidl
        public void startTask(int i16) {
            this.downloadProxy.startTask(i16);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPDownloadProxyAidl
        public void stopPlay(int i16) {
            this.downloadProxy.stopPlay(i16);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPDownloadProxyAidl
        public void stopPreload(int i16) {
            this.downloadProxy.stopPreload(i16);
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.ITPDownloadProxyAidl
        public void updateTaskInfo(int i16, Map map) {
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    if (entry != null) {
                        try {
                            if (entry.getValue() != null) {
                                this.downloadProxy.updateTaskInfo(i16, (String) entry.getKey(), entry.getValue());
                            }
                        } catch (Throwable th6) {
                            TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "updateTaskInfo failed, error:" + th6.toString());
                        }
                    }
                }
            }
        }

        /* renamed from: com.tencent.thumbplayer.core.downloadproxy.service.TPDownloadProxyService$DownloadProxy$1 */
        /* loaded from: classes15.dex */
        public class AnonymousClass1 implements ITPPlayListener {
            final /* synthetic */ ITPPlayListenerAidl val$playListener;

            public AnonymousClass1(ITPPlayListenerAidl iTPPlayListenerAidl2) {
                iTPPlayListenerAidl = iTPPlayListenerAidl2;
            }

            @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
            public long getAdvRemainTime() {
                try {
                    ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                    if (iTPPlayListenerAidl2 != null) {
                        return iTPPlayListenerAidl2.getAdvRemainTime();
                    }
                    return -1L;
                } catch (Throwable th6) {
                    TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "getAdvRemainTime failed, error:" + th6.toString());
                    return -1L;
                }
            }

            @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
            public String getContentType(int i16, String str2, String str3) {
                try {
                    ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                    return iTPPlayListenerAidl2 != null ? iTPPlayListenerAidl2.getContentType(i16, str2, str3) : "";
                } catch (Throwable th6) {
                    TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "getContentType key failed, error:" + th6.toString());
                    return "";
                }
            }

            @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
            public int getCurrentPlayClipNo() {
                try {
                    ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                    if (iTPPlayListenerAidl2 != null) {
                        return iTPPlayListenerAidl2.getCurrentPlayClipNo();
                    }
                    return -1;
                } catch (Throwable th6) {
                    TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "getCurrentPlayClipInfo failed, error:" + th6.toString());
                    return -1;
                }
            }

            @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
            public long getCurrentPlayOffset() {
                try {
                    ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                    if (iTPPlayListenerAidl2 != null) {
                        return iTPPlayListenerAidl2.getCurrentPlayOffset();
                    }
                    return -1L;
                } catch (Throwable th6) {
                    TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "getCurrentPlayOffset failed, error:" + th6.toString());
                    return -1L;
                }
            }

            @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
            public long getCurrentPosition() {
                try {
                    ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                    if (iTPPlayListenerAidl2 != null) {
                        return iTPPlayListenerAidl2.getCurrentPosition();
                    }
                    return -1L;
                } catch (Throwable th6) {
                    TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "getCurrentPosition failed, error:" + th6.toString());
                    return -1L;
                }
            }

            @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
            public String getDataFilePath(int i16, String str2, String str3) {
                try {
                    ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                    return iTPPlayListenerAidl2 != null ? iTPPlayListenerAidl2.getDataFilePath(i16, str2, str3) : "";
                } catch (Throwable th6) {
                    TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "getDataFilePath key failed, error:" + th6.toString());
                    return "";
                }
            }

            @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
            public long getDataTotalSize(int i16, String str2, String str3) {
                try {
                    ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                    if (iTPPlayListenerAidl2 != null) {
                        return iTPPlayListenerAidl2.getDataTotalSize(i16, str2, str3);
                    }
                    return -1L;
                } catch (Throwable th6) {
                    TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "getDataTotalSize key failed, error:" + th6.toString());
                    return -1L;
                }
            }

            @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
            public String getM3U8Content(int i16, String str2, String str3) {
                try {
                    ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                    return iTPPlayListenerAidl2 != null ? iTPPlayListenerAidl2.getM3U8Content(i16, str2, str3) : "";
                } catch (Throwable th6) {
                    TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "getM3U8Content key failed, error:" + th6.toString());
                    return "";
                }
            }

            @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
            public Object getPlayInfo(long j16) {
                try {
                    return iTPPlayListenerAidl.getPlayInfo(Long.toString(j16));
                } catch (Throwable th6) {
                    TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "getPlayInfo type failed, error:" + th6.toString());
                    return null;
                }
            }

            @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
            public long getPlayerBufferLength() {
                try {
                    ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                    if (iTPPlayListenerAidl2 != null) {
                        return iTPPlayListenerAidl2.getPlayerBufferLength();
                    }
                    return -1L;
                } catch (Throwable th6) {
                    TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "getPlayerBufferLength failed, error:" + th6.toString());
                    return -1L;
                }
            }

            @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
            public void onDownloadCdnUrlExpired(Map<String, String> map) {
                try {
                    ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                    if (iTPPlayListenerAidl2 != null) {
                        iTPPlayListenerAidl2.onDownloadCdnUrlExpired(map);
                    }
                } catch (Throwable th6) {
                    TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "onDownloadCdnUrlExpired failed, error:" + th6.toString());
                }
            }

            @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
            public void onDownloadCdnUrlInfoUpdate(String str2, String str3, String str4, String str5) {
                try {
                    ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                    if (iTPPlayListenerAidl2 != null) {
                        iTPPlayListenerAidl2.onDownloadCdnUrlInfoUpdate(str2, str3, str4, str5);
                    }
                } catch (Throwable th6) {
                    TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "onDownloadCdnUrlInfoUpdate failed, error:" + th6.toString());
                }
            }

            @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
            public void onDownloadCdnUrlUpdate(String str2) {
                try {
                    ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                    if (iTPPlayListenerAidl2 != null) {
                        iTPPlayListenerAidl2.onDownloadCdnUrlUpdate(str2);
                    }
                } catch (Throwable th6) {
                    TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "onDownloadCdnUrlUpdate failed, error:" + th6.toString());
                }
            }

            @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
            public void onDownloadError(int i16, int i17, String str2) {
                try {
                    ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                    if (iTPPlayListenerAidl2 != null) {
                        iTPPlayListenerAidl2.onDownloadError(i16, i17, str2);
                    }
                } catch (Throwable th6) {
                    TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "onDownloadError failed, error:" + th6.toString());
                }
            }

            @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
            public void onDownloadFinish() {
                try {
                    ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                    if (iTPPlayListenerAidl2 != null) {
                        iTPPlayListenerAidl2.onDownloadFinish();
                    }
                } catch (Throwable th6) {
                    TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "onDownlaodFinish failed, error:" + th6.toString());
                }
            }

            @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
            public void onDownloadProgressUpdate(int i16, int i17, long j16, long j17, String str2) {
                try {
                    ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                    if (iTPPlayListenerAidl2 != null) {
                        iTPPlayListenerAidl2.onDownloadProgressUpdate(i16, i17, j16, j17, str2);
                    }
                } catch (Throwable th6) {
                    TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "onDownlaodProgressUpdate failed, error:" + th6.toString());
                }
            }

            @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
            public void onDownloadProtocolUpdate(String str2, String str3) {
                try {
                    ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                    if (iTPPlayListenerAidl2 != null) {
                        iTPPlayListenerAidl2.onDownloadProtocolUpdate(str2, str3);
                    }
                } catch (Throwable th6) {
                    TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "onDownloadProtocolUpdate failed, error:" + th6.toString());
                }
            }

            @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
            public void onDownloadStatusUpdate(int i16) {
                try {
                    ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                    if (iTPPlayListenerAidl2 != null) {
                        iTPPlayListenerAidl2.onDownloadStatusUpdate(i16);
                    }
                } catch (Throwable th6) {
                    TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "onDownloadStatusUpdate failed, error:" + th6.toString());
                }
            }

            @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
            public Object onPlayCallback(int i16, Object obj, Object obj2, Object obj3, Object obj4) {
                try {
                    ArrayList arrayList = new ArrayList();
                    if (obj != null) {
                        arrayList.add(obj);
                    }
                    if (obj2 != null) {
                        arrayList.add(obj2);
                    }
                    if (obj3 != null) {
                        arrayList.add(obj3);
                    }
                    ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                    if (iTPPlayListenerAidl2 == null) {
                        return null;
                    }
                    iTPPlayListenerAidl2.onPlayCallback(i16, arrayList);
                    return null;
                } catch (Throwable th6) {
                    TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "onPlayCallback failed, error:" + th6.toString());
                    return null;
                }
            }

            @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
            public int onReadData(int i16, String str2, String str3, long j16, long j17) {
                try {
                    ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                    if (iTPPlayListenerAidl2 != null) {
                        return iTPPlayListenerAidl2.onReadData(i16, str2, str3, j16, j17);
                    }
                    return -1;
                } catch (Throwable th6) {
                    TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "onReadData key failed, error:" + th6.toString());
                    return -1;
                }
            }

            @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
            public int onStartReadData(int i16, String str2, String str3, long j16, long j17) {
                try {
                    ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                    if (iTPPlayListenerAidl2 != null) {
                        return iTPPlayListenerAidl2.onStartReadData(i16, str2, str3, j16, j17);
                    }
                    return -1;
                } catch (Throwable th6) {
                    TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "onStartReadData key failed, error:" + th6.toString());
                    return -1;
                }
            }

            @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
            public int onStopReadData(int i16, String str2, String str3, int i17) {
                try {
                    ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                    if (iTPPlayListenerAidl2 != null) {
                        return iTPPlayListenerAidl2.onStopReadData(i16, str2, str3, i17);
                    }
                    return -1;
                } catch (Throwable th6) {
                    TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "onStopReadData key failed, error:" + th6.toString());
                    return -1;
                }
            }

            @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
            public Object getPlayInfo(String str2) {
                try {
                    return iTPPlayListenerAidl.getPlayInfo(str2);
                } catch (Throwable th6) {
                    TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "getPlayInfo key failed, error:" + th6.toString());
                    return null;
                }
            }
        }

        /* renamed from: com.tencent.thumbplayer.core.downloadproxy.service.TPDownloadProxyService$DownloadProxy$2 */
        /* loaded from: classes15.dex */
        public class AnonymousClass2 implements ITPPlayListener {
            final /* synthetic */ ITPPlayListenerAidl val$playListener;

            public AnonymousClass2(ITPPlayListenerAidl iTPPlayListenerAidl2) {
                iTPPlayListenerAidl = iTPPlayListenerAidl2;
            }

            @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
            public long getAdvRemainTime() {
                try {
                    ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                    if (iTPPlayListenerAidl2 != null) {
                        return iTPPlayListenerAidl2.getAdvRemainTime();
                    }
                    return -1L;
                } catch (Throwable th6) {
                    TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "getAdvRemainTime failed, error:" + th6.toString());
                    return -1L;
                }
            }

            @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
            public String getContentType(int i17, String str2, String str3) {
                try {
                    ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                    return iTPPlayListenerAidl2 != null ? iTPPlayListenerAidl2.getContentType(i17, str2, str3) : "";
                } catch (Throwable th6) {
                    TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "getContentType key failed, error:" + th6.toString());
                    return "";
                }
            }

            @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
            public int getCurrentPlayClipNo() {
                try {
                    ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                    if (iTPPlayListenerAidl2 != null) {
                        return iTPPlayListenerAidl2.getCurrentPlayClipNo();
                    }
                    return -1;
                } catch (Throwable th6) {
                    TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "getCurrentPlayClipNo failed, error:" + th6.toString());
                    return -1;
                }
            }

            @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
            public long getCurrentPlayOffset() {
                try {
                    ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                    if (iTPPlayListenerAidl2 != null) {
                        return iTPPlayListenerAidl2.getCurrentPlayOffset();
                    }
                    return -1L;
                } catch (Throwable th6) {
                    TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "getCurrentPlayOffset failed, error:" + th6.toString());
                    return -1L;
                }
            }

            @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
            public long getCurrentPosition() {
                try {
                    ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                    if (iTPPlayListenerAidl2 != null) {
                        return iTPPlayListenerAidl2.getCurrentPosition();
                    }
                    return -1L;
                } catch (Throwable th6) {
                    TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "getCurrentPosition failed, error:" + th6.toString());
                    return -1L;
                }
            }

            @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
            public String getDataFilePath(int i17, String str2, String str3) {
                try {
                    ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                    return iTPPlayListenerAidl2 != null ? iTPPlayListenerAidl2.getDataFilePath(i17, str2, str3) : "";
                } catch (Throwable th6) {
                    TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "getDataFilePath key failed, error:" + th6.toString());
                    return "";
                }
            }

            @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
            public long getDataTotalSize(int i17, String str2, String str3) {
                try {
                    ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                    if (iTPPlayListenerAidl2 != null) {
                        return iTPPlayListenerAidl2.getDataTotalSize(i17, str2, str3);
                    }
                    return -1L;
                } catch (Throwable th6) {
                    TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "getDataTotalSize key failed, error:" + th6.toString());
                    return -1L;
                }
            }

            @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
            public String getM3U8Content(int i17, String str2, String str3) {
                try {
                    ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                    return iTPPlayListenerAidl2 != null ? iTPPlayListenerAidl2.getM3U8Content(i17, str2, str3) : "";
                } catch (Throwable th6) {
                    TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "getM3U8Content key failed, error:" + th6.toString());
                    return "";
                }
            }

            @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
            public Object getPlayInfo(long j16) {
                try {
                    ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                    if (iTPPlayListenerAidl2 != null) {
                        return iTPPlayListenerAidl2.getPlayInfo(Long.toString(j16));
                    }
                    return null;
                } catch (Throwable th6) {
                    TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "getPlayInfo type failed, error:" + th6.toString());
                    return null;
                }
            }

            @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
            public long getPlayerBufferLength() {
                try {
                    ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                    if (iTPPlayListenerAidl2 != null) {
                        return iTPPlayListenerAidl2.getPlayerBufferLength();
                    }
                    return -1L;
                } catch (Throwable th6) {
                    TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "getPlayerBufferLength failed, error:" + th6.toString());
                    return -1L;
                }
            }

            @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
            public void onDownloadCdnUrlExpired(Map<String, String> map) {
                try {
                    ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                    if (iTPPlayListenerAidl2 != null) {
                        iTPPlayListenerAidl2.onDownloadCdnUrlExpired(map);
                    }
                } catch (Throwable th6) {
                    TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "onDownloadCdnUrlExpired failed, error:" + th6.toString());
                }
            }

            @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
            public void onDownloadCdnUrlInfoUpdate(String str2, String str3, String str4, String str5) {
                try {
                    ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                    if (iTPPlayListenerAidl2 != null) {
                        iTPPlayListenerAidl2.onDownloadCdnUrlInfoUpdate(str2, str3, str4, str5);
                    }
                } catch (Throwable th6) {
                    TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "onDownloadCdnUrlInfoUpdate failed, error:" + th6.toString());
                }
            }

            @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
            public void onDownloadCdnUrlUpdate(String str2) {
                try {
                    ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                    if (iTPPlayListenerAidl2 != null) {
                        iTPPlayListenerAidl2.onDownloadCdnUrlUpdate(str2);
                    }
                } catch (Throwable th6) {
                    TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "onDownloadCdnUrlUpdate failed, error:" + th6.toString());
                }
            }

            @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
            public void onDownloadError(int i17, int i18, String str2) {
                try {
                    ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                    if (iTPPlayListenerAidl2 != null) {
                        iTPPlayListenerAidl2.onDownloadError(i17, i18, str2);
                    }
                } catch (Throwable th6) {
                    TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "onDownloadError failed, error:" + th6.toString());
                }
            }

            @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
            public void onDownloadFinish() {
                try {
                    ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                    if (iTPPlayListenerAidl2 != null) {
                        iTPPlayListenerAidl2.onDownloadFinish();
                    }
                } catch (Throwable th6) {
                    TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "onDownloadFinish failed, error:" + th6.toString());
                }
            }

            @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
            public void onDownloadProgressUpdate(int i17, int i18, long j16, long j17, String str2) {
                try {
                    ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                    if (iTPPlayListenerAidl2 != null) {
                        iTPPlayListenerAidl2.onDownloadProgressUpdate(i17, i18, j16, j17, str2);
                    }
                } catch (Throwable th6) {
                    TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "onDownloadProgressUpdate failed, error:" + th6.toString());
                }
            }

            @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
            public void onDownloadProtocolUpdate(String str2, String str3) {
                try {
                    ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                    if (iTPPlayListenerAidl2 != null) {
                        iTPPlayListenerAidl2.onDownloadProtocolUpdate(str2, str3);
                    }
                } catch (Throwable th6) {
                    TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "onDownloadProtocolUpdate failed, error:" + th6.toString());
                }
            }

            @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
            public void onDownloadStatusUpdate(int i17) {
                try {
                    ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                    if (iTPPlayListenerAidl2 != null) {
                        iTPPlayListenerAidl2.onDownloadStatusUpdate(i17);
                    }
                } catch (Throwable th6) {
                    TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "onDownloadStatusUpdate failed, error:" + th6.toString());
                }
            }

            @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
            public Object onPlayCallback(int i17, Object obj, Object obj2, Object obj3, Object obj4) {
                try {
                    ArrayList arrayList = new ArrayList();
                    if (obj != null) {
                        arrayList.add(obj);
                    }
                    if (obj != null) {
                        arrayList.add(obj2);
                    }
                    if (obj != null) {
                        arrayList.add(obj3);
                    }
                    ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                    if (iTPPlayListenerAidl2 == null) {
                        return null;
                    }
                    iTPPlayListenerAidl2.onPlayCallback(i17, arrayList);
                    return null;
                } catch (Throwable th6) {
                    TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "onPlayCallback failed, error:" + th6.toString());
                    return null;
                }
            }

            @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
            public int onReadData(int i17, String str2, String str3, long j16, long j17) {
                try {
                    ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                    if (iTPPlayListenerAidl2 != null) {
                        return iTPPlayListenerAidl2.onReadData(i17, str2, str3, j16, j17);
                    }
                    return -1;
                } catch (Throwable th6) {
                    TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "onReadData key failed, error:" + th6.toString());
                    return -1;
                }
            }

            @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
            public int onStartReadData(int i17, String str2, String str3, long j16, long j17) {
                try {
                    ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                    if (iTPPlayListenerAidl2 != null) {
                        return iTPPlayListenerAidl2.onStartReadData(i17, str2, str3, j16, j17);
                    }
                    return -1;
                } catch (Throwable th6) {
                    TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "onStartReadData key failed, error:" + th6.toString());
                    return -1;
                }
            }

            @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
            public int onStopReadData(int i17, String str2, String str3, int i18) {
                try {
                    ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                    if (iTPPlayListenerAidl2 != null) {
                        return iTPPlayListenerAidl2.onStopReadData(i17, str2, str3, i18);
                    }
                    return -1;
                } catch (Throwable th6) {
                    TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "onStopReadData key failed, error:" + th6.toString());
                    return -1;
                }
            }

            @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPPlayListener
            public Object getPlayInfo(String str2) {
                try {
                    ITPPlayListenerAidl iTPPlayListenerAidl2 = iTPPlayListenerAidl;
                    if (iTPPlayListenerAidl2 != null) {
                        return iTPPlayListenerAidl2.getPlayInfo(str2);
                    }
                    return null;
                } catch (Throwable th6) {
                    TPDLProxyLog.e(TPDownloadProxyService.FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "getPlayInfo key failed, error:" + th6.toString());
                    return null;
                }
            }
        }
    }

    private boolean isExistMainProcess() {
        int i16;
        try {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getRunningAppProcesses()) {
                String str = runningAppProcessInfo.processName;
                if (!TextUtils.isEmpty(str) && str.equals(getPackageName())) {
                    int i17 = this.pid;
                    if (i17 != -1 && i17 != (i16 = runningAppProcessInfo.pid)) {
                        this.pid = i16;
                        return false;
                    }
                    this.pid = runningAppProcessInfo.pid;
                    TPDLProxyLog.i(FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "app main exist!");
                    return true;
                }
            }
        } catch (Throwable th6) {
            TPDLProxyLog.i(FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "isExistMainProcess failed, error:" + th6.toString());
        }
        return false;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        if (this.downloadProxyFactory == null) {
            this.downloadProxyFactory = new DownloadProxyFactory();
        }
        TPDLProxyLog.i(FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "on bind!");
        isExistMainProcess();
        return this.downloadProxyFactory;
    }

    @Override // android.app.Service
    public void onRebind(Intent intent) {
        TPDLProxyLog.i(FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "on rebind!");
        isExistMainProcess();
        super.onRebind(intent);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i16, int i17) {
        super.onStartCommand(intent, i16, i17);
        TPDLProxyLog.i(FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "on start command!");
        return 2;
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        TPDLProxyLog.i(FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, "on unbind!");
        super.onUnbind(intent);
        if (isExistMainProcess()) {
            return true;
        }
        try {
            TPDownloadProxyNative.getInstance().stopAllDownload(3);
            TPListenerManager.getInstance().removeAllPlayListener();
            TPListenerManager.getInstance().removeAllPreLoadListener();
            return true;
        } catch (Throwable th6) {
            TPDLProxyLog.e(FILE_NAME, 0, ITPDLProxyLogListener.COMMON_TAG, th6.toString());
            return true;
        }
    }

    public class DownloadProxyFactory extends TPDownloadProxyFactoryAidl.Stub {
        private HashMap<Integer, ITPDownloadProxyAidl> mvTPDownloadProxyMap;

        private DownloadProxyFactory() {
            this.mvTPDownloadProxyMap = new HashMap<>();
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.TPDownloadProxyFactoryAidl
        public String getNativeVersion() {
            return TPDownloadProxyFactory.getNativeVersion();
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.TPDownloadProxyFactoryAidl
        public synchronized ITPDownloadProxyAidl getTPDownloadProxy(int i16) {
            ITPDownloadProxyAidl downloadProxy;
            downloadProxy = this.mvTPDownloadProxyMap.get(Integer.valueOf(i16));
            if (downloadProxy == null) {
                downloadProxy = TPDownloadProxyService.this.new DownloadProxy(i16);
                this.mvTPDownloadProxyMap.put(Integer.valueOf(i16), downloadProxy);
            }
            return downloadProxy;
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.TPDownloadProxyFactoryAidl
        public boolean isReadyForDownload() {
            return TPDownloadProxyFactory.isReadyForDownload();
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.aidl.TPDownloadProxyFactoryAidl
        public boolean isReadyForPlay() {
            return TPDownloadProxyFactory.isReadyForPlay();
        }

        public /* synthetic */ DownloadProxyFactory(TPDownloadProxyService tPDownloadProxyService, AnonymousClass1 anonymousClass1) {
            this();
        }
    }
}
