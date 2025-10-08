package si3;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class q implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n0 f356620d;

    public q(n0 n0Var) {
        this.f356620d = n0Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        li3.c cVar = (li3.c) obj;
        boolean z16 = cVar.f298294b;
        n0 n0Var = this.f356620d;
        if (!z16) {
            m2.j("MicroMsg.ProfessionalTemplateCorePlugin", "unSelectBeauty", null);
            kotlinx.coroutines.l.d(n0Var.f356596g, null, null, new p(n0Var, null), 3, null);
            return;
        }
        Bundle bundle = cVar.f298295c;
        Integer numValueOf = bundle != null ? Integer.valueOf(bundle.getInt("PARAM_1_INT")) : null;
        m2.j("MicroMsg.ProfessionalTemplateCorePlugin", "MENU_BEAUTY >> " + numValueOf, null);
        if (numValueOf != null) {
            kotlinx.coroutines.l.d(n0Var.f356596g, null, null, new o(numValueOf.intValue(), n0Var, null), 3, null);
        }
    }
}
