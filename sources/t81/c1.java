package t81;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class c1 implements m71.n {

    /* renamed from: a */
    public final /* synthetic */ f1 f362284a;

    public c1(f1 f1Var) {
        this.f362284a = f1Var;
    }

    @Override // m71.n
    public void a(m71.e eVar) {
        f1 f1Var = this.f362284a;
        if (f1Var.f362289b != null) {
            m2.j(f1Var.f362288a, "onLoadEnd from OnSeekCompleteListener", null);
            ((com.tencent.mm.plugin.appbrand.pip.y) f1Var.f362289b).b(f1Var);
            ((com.tencent.mm.plugin.appbrand.pip.y) f1Var.f362289b).e(f1Var, false);
        }
    }
}
