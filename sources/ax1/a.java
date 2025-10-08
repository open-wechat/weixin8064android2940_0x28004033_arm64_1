package ax1;

import bv4.n0;
import com.eclipsesource.mmv8.V8;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.y;
import xr.k;

/* loaded from: classes8.dex */
public class a implements b {

    /* renamed from: a */
    public V8 f10231a;

    public a() {
        try {
            ((k) ((y) n0.c(y.class))).getClass();
            com.tencent.mm.plugin.appbrand.jsruntime.n0.b();
            this.f10231a = V8.createV8Runtime();
            xw1.a.h(true);
        } catch (Throwable th6) {
            xw1.a.h(false);
            m2.e("EdgeComputingJSScriptEngine", "[EdgeComputingJSScriptEngine] init V8 fail for : %s", th6.getMessage());
        }
    }
}
