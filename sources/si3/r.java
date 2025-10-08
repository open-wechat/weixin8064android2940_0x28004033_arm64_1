package si3;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class r implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n0 f356623d;

    public r(n0 n0Var) {
        this.f356623d = n0Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        StringBuilder sb6 = new StringBuilder("menu ratio update ");
        n0 n0Var = this.f356623d;
        sb6.append(n0Var.D);
        m2.j("MicroMsg.ProfessionalTemplateCorePlugin", sb6.toString(), null);
        if (n0Var.D) {
            return;
        }
        if (n0Var.f356597h == 1 && n0Var.f356598i == null) {
            return;
        }
        m2.j("MicroMsg.ProfessionalTemplateCorePlugin", "menu ratio update >> is use maas", null);
        n0Var.D = true;
    }
}
