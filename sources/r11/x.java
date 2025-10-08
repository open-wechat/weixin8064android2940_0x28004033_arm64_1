package r11;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class x extends i0 {

    /* renamed from: g */
    public boolean f341467g;

    /* renamed from: h */
    public final /* synthetic */ f0 f341468h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(f0 f0Var, k0 k0Var, AppBrandRuntime appBrandRuntime) {
        super(k0Var, appBrandRuntime);
        this.f341468h = f0Var;
    }

    @Override // r11.i0, r11.j0, gt4.c
    public void a() {
        this.f341467g = false;
        f0 f0Var = this.f341468h;
        if (f0Var.f341406w) {
            e0 e0Var = f0Var.C;
            e0Var.f341393a = 0;
            f0 f0Var2 = e0Var.f341394b;
            m2.j(f0Var2.f341404u, "resetSuspendFlag, appId:%s", f0Var2.f341405v.f70470m);
        }
        super.a();
    }

    @Override // gt4.c
    public void b() {
        this.f341467g = false;
        this.f341468h.H.b(this);
        this.f341419f = 0;
        try {
            a3.f181960a.unregisterComponentCallbacks(this);
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:166:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0183  */
    @Override // gt4.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean c(android.os.Message r13) {
        /*
            Method dump skipped, instructions count: 456
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: r11.x.c(android.os.Message):boolean");
    }

    @Override // gt4.c, gt4.a
    public String getName() {
        return "|Background";
    }
}
