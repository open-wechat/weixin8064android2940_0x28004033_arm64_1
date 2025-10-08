package com.tencent.thumbplayer.datatransport;

import com.tencent.thumbplayer.api.TPPlayerMgr;
import com.tencent.thumbplayer.config.TPPlayerConfig;
import com.tencent.thumbplayer.core.downloadproxy.api.ITPDLProxyLogListener;
import com.tencent.thumbplayer.core.downloadproxy.api.ITPDownloadProxy;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyFactory;
import com.tencent.thumbplayer.datatransport.config.TPProxyConfig;
import com.tencent.thumbplayer.datatransport.config.TPProxyServiceConfig;
import com.tencent.thumbplayer.utils.TPGlobalEventNofication;
import com.tencent.thumbplayer.utils.TPLogUtil;
import com.tencent.thumbplayer.utils.TPNetworkChangeMonitor;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes14.dex */
public class TPProxyGlobalManager implements TPGlobalEventNofication.OnGlobalEventChangeListener, TPNetworkChangeMonitor.OnNetStatusChangeListener {
    private static final String TAG = "TPProxyGlobalManager";
    private int mAppBackOrFront;
    private ConcurrentHashMap<Integer, ITPProxyManagerAdapter> mServiceTypeDownloadProxyMap;
    private String mUpc;
    private int mUpcState;

    /* renamed from: com.tencent.thumbplayer.datatransport.TPProxyGlobalManager$1 */
    public class AnonymousClass1 implements ITPDLProxyLogListener {
        public AnonymousClass1() {
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPDLProxyLogListener
        public int d(String str, int i16, String str2, String str3) {
            TPLogUtil.d(str2, "[" + str + ":" + i16 + "] " + str3);
            return 0;
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPDLProxyLogListener
        public int e(String str, int i16, String str2, String str3) {
            TPLogUtil.e(str2, "[" + str + ":" + i16 + "] " + str3);
            return 0;
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPDLProxyLogListener
        public int i(String str, int i16, String str2, String str3) {
            TPLogUtil.i(str2, "[" + str + ":" + i16 + "] " + str3);
            return 0;
        }

        @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPDLProxyLogListener
        public int w(String str, int i16, String str2, String str3) {
            TPLogUtil.w(str2, "[" + str + ":" + i16 + "] " + str3);
            return 0;
        }
    }

    public static class InstanceHolder {
        private static TPProxyGlobalManager instance = new TPProxyGlobalManager();

        private InstanceHolder() {
        }
    }

    public /* synthetic */ TPProxyGlobalManager(AnonymousClass1 anonymousClass1) {
        this();
    }

    public static TPProxyGlobalManager getInstance() {
        return InstanceHolder.instance;
    }

    private void pushAllProxyManagerEvent(int i16) {
        Iterator<ITPProxyManagerAdapter> it = this.mServiceTypeDownloadProxyMap.values().iterator();
        while (it.hasNext()) {
            it.next().pushEvent(i16);
        }
    }

    private void pushAllProxyManagerUpcChanged(String str, int i16) {
        this.mUpc = str;
        this.mUpcState = i16;
        for (ITPProxyManagerAdapter iTPProxyManagerAdapter : this.mServiceTypeDownloadProxyMap.values()) {
            iTPProxyManagerAdapter.getDownloadProxy().setUserData(TPDownloadProxyEnum.USER_UPC, str);
            iTPProxyManagerAdapter.getDownloadProxy().setUserData(TPDownloadProxyEnum.USER_UPC_STATE, Integer.valueOf(i16));
        }
    }

    public ITPProxyManagerAdapter getPlayerProxy(int i16) {
        if (i16 < 0) {
            return null;
        }
        if (this.mServiceTypeDownloadProxyMap.containsKey(Integer.valueOf(i16))) {
            return this.mServiceTypeDownloadProxyMap.get(Integer.valueOf(i16));
        }
        ITPDownloadProxy tPDownloadProxy = TPDownloadProxyFactory.getTPDownloadProxy(i16);
        if (tPDownloadProxy != null) {
            try {
                int iInit = tPDownloadProxy.init(TPPlayerMgr.getAppContext(), TPProxyConfig.getProxyInitParam(i16));
                if (iInit < 0) {
                    TPLogUtil.i(TAG, "downloadProxy init failed with status:" + iInit + " downloadProxy:" + tPDownloadProxy);
                    return null;
                }
                tPDownloadProxy.setLogListener(new ITPDLProxyLogListener() { // from class: com.tencent.thumbplayer.datatransport.TPProxyGlobalManager.1
                    public AnonymousClass1() {
                    }

                    @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPDLProxyLogListener
                    public int d(String str, int i162, String str2, String str3) {
                        TPLogUtil.d(str2, "[" + str + ":" + i162 + "] " + str3);
                        return 0;
                    }

                    @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPDLProxyLogListener
                    public int e(String str, int i162, String str2, String str3) {
                        TPLogUtil.e(str2, "[" + str + ":" + i162 + "] " + str3);
                        return 0;
                    }

                    @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPDLProxyLogListener
                    public int i(String str, int i162, String str2, String str3) {
                        TPLogUtil.i(str2, "[" + str + ":" + i162 + "] " + str3);
                        return 0;
                    }

                    @Override // com.tencent.thumbplayer.core.downloadproxy.api.ITPDLProxyLogListener
                    public int w(String str, int i162, String str2, String str3) {
                        TPLogUtil.w(str2, "[" + str + ":" + i162 + "] " + str3);
                        return 0;
                    }
                });
                TPProxyServiceConfig proxyConfig = TPProxyConfig.getProxyConfig(i16);
                int networkStatus = TPNetworkChangeMonitor.getNetworkStatus();
                if (networkStatus == 1) {
                    tPDownloadProxy.pushEvent(1);
                    tPDownloadProxy.pushEvent(10);
                } else if (networkStatus == 2) {
                    tPDownloadProxy.pushEvent(2);
                    tPDownloadProxy.pushEvent(9);
                } else if (networkStatus == 3) {
                    tPDownloadProxy.pushEvent(2);
                    tPDownloadProxy.pushEvent(10);
                }
                tPDownloadProxy.pushEvent(this.mAppBackOrFront);
                tPDownloadProxy.setUserData(TPDownloadProxyEnum.USER_UPC, this.mUpc);
                tPDownloadProxy.setUserData(TPDownloadProxyEnum.USER_UPC_STATE, Integer.valueOf(this.mUpcState));
                long j16 = proxyConfig.maxUseStorageMB;
                if (j16 > 0) {
                    tPDownloadProxy.setMaxStorageSizeMB(j16);
                }
                TPProxyManagerAdapterImpl tPProxyManagerAdapterImpl = new TPProxyManagerAdapterImpl(tPDownloadProxy);
                this.mServiceTypeDownloadProxyMap.put(Integer.valueOf(i16), tPProxyManagerAdapterImpl);
                TPLogUtil.i(TAG, "getPlayerProxy, init proxy succeeded, serviceType:" + i16);
                return tPProxyManagerAdapterImpl;
            } catch (Throwable th6) {
                TPLogUtil.e(TAG, "init proxy failed:" + th6);
            }
        }
        return null;
    }

    @Override // com.tencent.thumbplayer.utils.TPGlobalEventNofication.OnGlobalEventChangeListener
    public void onEvent(int i16, int i17, int i18, Object obj) {
        TPLogUtil.i(TAG, "onEvent eventId: " + i16 + ", arg1: " + i17 + ", arg2: " + i18 + ", object" + obj);
        switch (i16) {
            case 100001:
                this.mAppBackOrFront = 13;
                pushAllProxyManagerEvent(13);
                break;
            case 100002:
                this.mAppBackOrFront = 14;
                pushAllProxyManagerEvent(14);
                break;
            case TPGlobalEventNofication.EVENT_ID_UPC_CHANGED /* 100003 */:
                pushAllProxyManagerUpcChanged((String) obj, i17);
                break;
        }
    }

    @Override // com.tencent.thumbplayer.utils.TPNetworkChangeMonitor.OnNetStatusChangeListener
    public void onStatusChanged(int i16, int i17, int i18, int i19) {
        if (i17 == 1) {
            pushAllProxyManagerEvent(1);
            pushAllProxyManagerEvent(10);
        } else if (i17 == 2) {
            pushAllProxyManagerEvent(2);
            pushAllProxyManagerEvent(9);
        } else if (i17 == 3) {
            pushAllProxyManagerEvent(2);
            pushAllProxyManagerEvent(10);
        }
    }

    public void proxyInit() {
        getInstance().getPlayerProxy(TPPlayerConfig.getProxyServiceType());
    }

    public void updateDataReportEnable(boolean z16) {
        Iterator<ITPProxyManagerAdapter> it = this.mServiceTypeDownloadProxyMap.values().iterator();
        while (it.hasNext()) {
            it.next().getDownloadProxy().setUserData(TPDownloadProxyEnum.USER_PROXY_CONFIG, TPProxyServiceConfig.Helper.reportEnableJsonConfig(z16));
        }
    }

    public void updateMaxStorageSizeMB(long j16) {
        Iterator<ITPProxyManagerAdapter> it = this.mServiceTypeDownloadProxyMap.values().iterator();
        while (it.hasNext()) {
            ITPDownloadProxy downloadProxy = it.next().getDownloadProxy();
            if (downloadProxy != null && j16 > 0) {
                downloadProxy.setMaxStorageSizeMB(j16);
            }
        }
    }

    public void updateMaxUseMemoryMB(long j16) {
        for (ITPProxyManagerAdapter iTPProxyManagerAdapter : this.mServiceTypeDownloadProxyMap.values()) {
            if (iTPProxyManagerAdapter.getDownloadProxy() != null && j16 > 0) {
                iTPProxyManagerAdapter.getDownloadProxy().setUserData(TPDownloadProxyEnum.USER_PROXY_CONFIG, TPProxyServiceConfig.Helper.maxUseMemoryMBJsonConfig(j16));
            }
        }
    }

    public void updateVodCachedEnable(boolean z16) {
        for (ITPProxyManagerAdapter iTPProxyManagerAdapter : this.mServiceTypeDownloadProxyMap.values()) {
            if (iTPProxyManagerAdapter.getDownloadProxy() != null) {
                iTPProxyManagerAdapter.getDownloadProxy().setUserData(TPDownloadProxyEnum.USER_SERVICE_CONFIG, TPProxyServiceConfig.Helper.vodCachedEnableJsonConfig(z16));
            }
        }
    }

    private TPProxyGlobalManager() {
        this.mAppBackOrFront = 0;
        this.mUpc = "";
        this.mUpcState = 0;
        if (this.mServiceTypeDownloadProxyMap == null) {
            this.mServiceTypeDownloadProxyMap = new ConcurrentHashMap<>();
        }
        TPGlobalEventNofication.addEventListener(this);
        TPNetworkChangeMonitor.getInstance().addOnNetStatusChangeListener(this);
    }

    public void updateMaxStorageSizeMB(int i16, long j16) {
        ITPProxyManagerAdapter iTPProxyManagerAdapter = this.mServiceTypeDownloadProxyMap.get(Integer.valueOf(i16));
        if (iTPProxyManagerAdapter == null || iTPProxyManagerAdapter.getDownloadProxy() == null || j16 <= 0) {
            return;
        }
        iTPProxyManagerAdapter.getDownloadProxy().setMaxStorageSizeMB(j16);
    }

    public void updateDataReportEnable(int i16, boolean z16) {
        ITPProxyManagerAdapter iTPProxyManagerAdapter = this.mServiceTypeDownloadProxyMap.get(Integer.valueOf(i16));
        if (iTPProxyManagerAdapter == null || iTPProxyManagerAdapter.getDownloadProxy() == null) {
            return;
        }
        iTPProxyManagerAdapter.getDownloadProxy().setUserData(TPDownloadProxyEnum.USER_PROXY_CONFIG, TPProxyServiceConfig.Helper.reportEnableJsonConfig(z16));
    }

    public void updateMaxUseMemoryMB(int i16, long j16) {
        ITPProxyManagerAdapter iTPProxyManagerAdapter = this.mServiceTypeDownloadProxyMap.get(Integer.valueOf(i16));
        if (iTPProxyManagerAdapter == null || iTPProxyManagerAdapter.getDownloadProxy() == null || j16 <= 0) {
            return;
        }
        iTPProxyManagerAdapter.getDownloadProxy().setUserData(TPDownloadProxyEnum.USER_PROXY_CONFIG, TPProxyServiceConfig.Helper.maxUseMemoryMBJsonConfig(j16));
    }

    public void updateVodCachedEnable(int i16, boolean z16) {
        ITPProxyManagerAdapter iTPProxyManagerAdapter = this.mServiceTypeDownloadProxyMap.get(Integer.valueOf(i16));
        if (iTPProxyManagerAdapter == null || iTPProxyManagerAdapter.getDownloadProxy() == null) {
            return;
        }
        iTPProxyManagerAdapter.getDownloadProxy().setUserData(TPDownloadProxyEnum.USER_SERVICE_CONFIG, TPProxyServiceConfig.Helper.vodCachedEnableJsonConfig(z16));
    }
}
