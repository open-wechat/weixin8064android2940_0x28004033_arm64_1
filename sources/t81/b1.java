package t81;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class b1 implements m71.m {

    /* renamed from: a */
    public final /* synthetic */ f1 f362282a;

    public b1(f1 f1Var) {
        this.f362282a = f1Var;
    }

    @Override // m71.m
    public void a(m71.e eVar) {
        this.f362282a.f362290c = true;
        f1 f1Var = this.f362282a;
        if (f1Var.f362289b != null) {
            m2.j(f1Var.f362288a, "onLoadEnd from OnPreparedListener", null);
            f1 f1Var2 = this.f362282a;
            ((com.tencent.mm.plugin.appbrand.pip.y) f1Var2.f362289b).b(f1Var2);
        }
    }
}
