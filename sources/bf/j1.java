package bf;

import android.provider.Settings;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes8.dex */
public final class j1 extends gi5.b {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o1 f14920b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(Object obj, o1 o1Var) {
        super(obj);
        this.f14920b = o1Var;
    }

    @Override // gi5.b
    public void b(ki5.v property, Object obj, Object obj2) {
        kotlin.jvm.internal.o.g(property, "property");
        if (g1.f14909a[((b) obj2).ordinal()] == 1) {
            o1 o1Var = this.f14920b;
            if (o1Var.f14965q) {
                AppBrandRuntime appBrandRuntime = o1Var.f14958g;
                if (appBrandRuntime != null) {
                    appBrandRuntime.j(25, -1, o1Var.f14966r);
                }
                if (appBrandRuntime != null) {
                    appBrandRuntime.j(24, -1, o1Var.f14967s);
                }
                o1Var.getClass();
                a3.f181960a.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, o1Var.f14968t);
                return;
            }
            AppBrandRuntime appBrandRuntime2 = o1Var.f14958g;
            if (appBrandRuntime2 != null) {
                appBrandRuntime2.Y0(o1Var.f14966r);
            }
            if (appBrandRuntime2 != null) {
                appBrandRuntime2.Y0(o1Var.f14967s);
            }
            o1Var.getClass();
            a3.f181960a.getContentResolver().unregisterContentObserver(o1Var.f14968t);
        }
    }
}
