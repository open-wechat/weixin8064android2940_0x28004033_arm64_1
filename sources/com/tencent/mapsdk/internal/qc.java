package com.tencent.mapsdk.internal;

import android.content.Context;
import android.os.AsyncTask;
import com.tencent.map.tools.json.JsonUtils;
import com.tencent.map.tools.net.NetResponse;
import com.tencent.mapsdk.core.utils.log.LogUtil;
import com.tencent.mapsdk.internal.so;
import com.tencent.tencentmap.mapsdk.maps.TencentMapOptions;
import com.tencent.tencentmap.mapsdk.maps.model.OverSeaSource;
import java.io.File;
import java.lang.ref.WeakReference;

/* loaded from: classes11.dex */
public final class qc extends AsyncTask<Object, Void, b> {

    /* renamed from: a */
    private final WeakReference<Context> f32330a;

    /* renamed from: b */
    private final WeakReference<a> f32331b;

    /* renamed from: c */
    private final so f32332c;

    public interface a {
        void a(b bVar, so soVar);
    }

    public enum b {
        SUCCESS_UPGRADED,
        SUCCESS_NO_UPDATE,
        FAIL_NET,
        FAIL_DATA_EMPTY,
        FAIL_OTHER
    }

    public qc(Context context, so soVar, a aVar) {
        this.f32330a = new WeakReference<>(context);
        this.f32332c = soVar;
        this.f32331b = new WeakReference<>(aVar);
    }

    private b a() {
        sv svVar;
        boolean z16;
        boolean z17;
        boolean z18;
        if (this.f32330a.get() == null) {
            return b.FAIL_OTHER;
        }
        Context context = this.f32330a.get();
        try {
            de deVar = (de) ((dt) cp.a(dt.class)).i();
            String strA = hn.a();
            String strI = hn.i();
            int i16 = this.f32332c.f32918d;
            String strD = hn.d();
            so soVar = this.f32332c;
            int i17 = soVar.f32920f;
            int[] iArr = so.AnonymousClass3.f32932a;
            int i18 = iArr[soVar.f32923i.ordinal()];
            NetResponse netResponseCheckAuth = deVar.checkAuth(strA, strI, i16, strD, i17, 3, i18 != 1 ? i18 != 2 ? 0 : 1 : 2);
            if (netResponseCheckAuth != null && netResponseCheckAuth.available()) {
                String string = netResponseCheckAuth.toString();
                if (string != null && string.length() != 0) {
                    so soVar2 = this.f32332c;
                    LogUtil.c(kx.f31646i, "\u5f00\u59cb\u66f4\u65b0\u914d\u7f6e\uff1a".concat(string));
                    sw swVar = (sw) JsonUtils.parseToModel(string, sw.class, new Object[0]);
                    if (swVar != null && (svVar = swVar.f32978b) != null) {
                        if (swVar.f32977a != 0) {
                            z18 = soVar2.f32919e;
                            soVar2.f32919e = false;
                        } else {
                            if (soVar2.f32919e) {
                                z16 = false;
                                z17 = true;
                            } else {
                                z17 = true;
                                z16 = true;
                            }
                            soVar2.f32919e = z17;
                            z18 = z16;
                        }
                        LogUtil.c(kx.f31646i, "\u6743\u9650\u662f\u5426\u66f4\u65b0\uff1a".concat(String.valueOf(z18)));
                        boolean z19 = svVar.f32973g != soVar2.f32918d;
                        LogUtil.c(kx.f31646i, "\u534f\u8bae\u7248\u672c\u662f\u5426\u66f4\u65b0\uff1a".concat(String.valueOf(z19)));
                        if (!z18 && !z19) {
                            return b.SUCCESS_NO_UPDATE;
                        }
                        sr srVarA = soVar2.a(svVar);
                        if (srVarA != null) {
                            int i19 = srVarA.f32949d;
                            sx sxVar = srVarA.f32950e;
                            if (sxVar != null) {
                                int i26 = sxVar.f32982d;
                                int i27 = sxVar.f32980b;
                                LogUtil.c(kx.f31646i, "\u7248\u672c\u5bf9\u6bd4: old[" + soVar2.f32917c + "]-new[" + i26 + "]");
                                LogUtil.c(kx.f31646i, "\u6837\u5f0f\u5bf9\u6bd4: old[" + soVar2.f32916b + "]-new[" + i27 + "]");
                                if (i26 != soVar2.f32917c || i27 != soVar2.f32916b || i19 != soVar2.f32915a) {
                                    File file = new File(mz.a(context, (TencentMapOptions) null).b(), soVar2.a());
                                    if (file.exists()) {
                                        ks.b(file);
                                        LogUtil.c(kx.f31646i, "\u5220\u9664\u6d77\u5916\u56fe\u7f13\u5b58\u76ee\u5f55: ".concat(String.valueOf(file)));
                                    }
                                }
                            }
                        }
                        su suVar = svVar.f32974h;
                        if (suVar != null) {
                            String str = suVar.f32966b;
                            LogUtil.c(kx.f31646i, "\u914d\u7f6e\u8fb9\u754c\u7ebf: ".concat(String.valueOf(str)));
                            soVar2.a(str);
                            suVar.f32965a = soVar2.f32920f;
                        }
                        soVar2.f32921g = swVar;
                        OverSeaSource overSeaSource = soVar2.f32923i;
                        my myVarA = my.a(context);
                        int i28 = iArr[overSeaSource.ordinal()];
                        if (i28 == 1) {
                            myVarA.a(er.f30826g, string);
                        } else if (i28 == 2) {
                            myVarA.a("worldMapConfig_BING", string);
                        }
                        soVar2.a(soVar2.f32921g);
                        LogUtil.c(kx.f31646i, "\u914d\u7f6e\u66f4\u65b0\u5b8c\u6210");
                        return b.SUCCESS_UPGRADED;
                    }
                    LogUtil.c(kx.f31646i, "\u914d\u7f6e\u66f4\u65b0\u6570\u636e\u89e3\u6790\u5931\u8d25\uff0c\u4f7f\u7528\u4e0a\u6b21\u7684\u914d\u7f6e");
                    return b.FAIL_DATA_EMPTY;
                }
                return b.FAIL_DATA_EMPTY;
            }
            return b.FAIL_NET;
        } catch (Throwable th6) {
            LogUtil.a(th6.getMessage(), th6);
            return b.FAIL_OTHER;
        }
    }

    @Override // android.os.AsyncTask
    public final /* synthetic */ b doInBackground(Object[] objArr) {
        return a();
    }

    @Override // android.os.AsyncTask
    public final /* synthetic */ void onPostExecute(b bVar) {
        b bVar2 = bVar;
        super.onPostExecute(bVar2);
        WeakReference<a> weakReference = this.f32331b;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f32331b.get().a(bVar2, this.f32332c);
    }

    private void a(b bVar) {
        super.onPostExecute(bVar);
        WeakReference<a> weakReference = this.f32331b;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f32331b.get().a(bVar, this.f32332c);
    }

    private b a(Context context, String str) {
        sv svVar;
        boolean z16;
        if (str != null && str.length() != 0) {
            so soVar = this.f32332c;
            LogUtil.c(kx.f31646i, "\u5f00\u59cb\u66f4\u65b0\u914d\u7f6e\uff1a".concat(str));
            sw swVar = (sw) JsonUtils.parseToModel(str, sw.class, new Object[0]);
            if (swVar != null && (svVar = swVar.f32978b) != null) {
                if (swVar.f32977a != 0) {
                    z16 = soVar.f32919e;
                    soVar.f32919e = false;
                } else {
                    z16 = !soVar.f32919e;
                    soVar.f32919e = true;
                }
                LogUtil.c(kx.f31646i, "\u6743\u9650\u662f\u5426\u66f4\u65b0\uff1a".concat(String.valueOf(z16)));
                boolean z17 = svVar.f32973g != soVar.f32918d;
                LogUtil.c(kx.f31646i, "\u534f\u8bae\u7248\u672c\u662f\u5426\u66f4\u65b0\uff1a".concat(String.valueOf(z17)));
                if (!(z17 | z16)) {
                    return b.SUCCESS_NO_UPDATE;
                }
                sr srVarA = soVar.a(svVar);
                if (srVarA != null) {
                    int i16 = srVarA.f32949d;
                    sx sxVar = srVarA.f32950e;
                    if (sxVar != null) {
                        int i17 = sxVar.f32982d;
                        int i18 = sxVar.f32980b;
                        LogUtil.c(kx.f31646i, "\u7248\u672c\u5bf9\u6bd4: old[" + soVar.f32917c + "]-new[" + i17 + "]");
                        LogUtil.c(kx.f31646i, "\u6837\u5f0f\u5bf9\u6bd4: old[" + soVar.f32916b + "]-new[" + i18 + "]");
                        if (i17 != soVar.f32917c || i18 != soVar.f32916b || i16 != soVar.f32915a) {
                            File file = new File(mz.a(context, (TencentMapOptions) null).b(), soVar.a());
                            if (file.exists()) {
                                ks.b(file);
                                LogUtil.c(kx.f31646i, "\u5220\u9664\u6d77\u5916\u56fe\u7f13\u5b58\u76ee\u5f55: ".concat(String.valueOf(file)));
                            }
                        }
                    }
                }
                su suVar = svVar.f32974h;
                if (suVar != null) {
                    String str2 = suVar.f32966b;
                    LogUtil.c(kx.f31646i, "\u914d\u7f6e\u8fb9\u754c\u7ebf: ".concat(String.valueOf(str2)));
                    soVar.a(str2);
                    suVar.f32965a = soVar.f32920f;
                }
                soVar.f32921g = swVar;
                OverSeaSource overSeaSource = soVar.f32923i;
                my myVarA = my.a(context);
                int i19 = so.AnonymousClass3.f32932a[overSeaSource.ordinal()];
                if (i19 == 1) {
                    myVarA.a(er.f30826g, str);
                } else if (i19 == 2) {
                    myVarA.a("worldMapConfig_BING", str);
                }
                soVar.a(soVar.f32921g);
                LogUtil.c(kx.f31646i, "\u914d\u7f6e\u66f4\u65b0\u5b8c\u6210");
                return b.SUCCESS_UPGRADED;
            }
            LogUtil.c(kx.f31646i, "\u914d\u7f6e\u66f4\u65b0\u6570\u636e\u89e3\u6790\u5931\u8d25\uff0c\u4f7f\u7528\u4e0a\u6b21\u7684\u914d\u7f6e");
            return b.FAIL_DATA_EMPTY;
        }
        return b.FAIL_DATA_EMPTY;
    }
}
