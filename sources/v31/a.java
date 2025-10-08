package v31;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import rg0.j1;

/* loaded from: classes6.dex */
public final class a implements Runnable {

    /* renamed from: d */
    public static final a f377997d = new a();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            r2 r2VarD = j1.u().d();
            y2 y2Var = y2.USERINFO_APPBRAND_JSAPI_BIG_DATA_TRANSFER_MMKV_CHECK_CLEAN_TIMESTAMP_LONG;
            if (r2VarD.t(y2Var, 0L) + b.f377999b <= System.currentTimeMillis()) {
                try {
                    r4 r4Var = b.f378000c;
                    boolean z16 = r4Var.T() >= 20971520;
                    m2.j("JsApiIpcBigDataTransfer", "do check  mmkv file too large, needClear[%b]", Boolean.valueOf(z16));
                    if (z16) {
                        r4Var.d();
                    }
                    j1.u().d().x(y2Var, Long.valueOf(System.currentTimeMillis()));
                } catch (Throwable th6) {
                    try {
                        m2.e("JsApiIpcBigDataTransfer", "do check  mmkv file too large, exception = %s", th6);
                        j1.u().d().x(y2.USERINFO_APPBRAND_JSAPI_BIG_DATA_TRANSFER_MMKV_CHECK_CLEAN_TIMESTAMP_LONG, Long.valueOf(System.currentTimeMillis()));
                    } catch (Throwable th7) {
                        j1.u().d().x(y2.USERINFO_APPBRAND_JSAPI_BIG_DATA_TRANSFER_MMKV_CHECK_CLEAN_TIMESTAMP_LONG, Long.valueOf(System.currentTimeMillis()));
                        throw th7;
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }
}
