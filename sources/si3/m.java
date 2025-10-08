package si3;

import android.os.Bundle;
import com.tencent.mm.plugin.recordvideo.model.ImproveRecordMaasFilterItem;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class m implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n0 f356587d;

    public m(n0 n0Var) {
        this.f356587d = n0Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        li3.c cVar = (li3.c) obj;
        boolean z16 = cVar.f298294b;
        n0 n0Var = this.f356587d;
        if (!z16) {
            m2.j("MicroMsg.ProfessionalTemplateCorePlugin", "select none filter", null);
            kotlinx.coroutines.l.d(n0Var.f356596g, null, null, new l(n0Var, null), 3, null);
            return;
        }
        Bundle bundle = cVar.f298295c;
        ImproveRecordMaasFilterItem improveRecordMaasFilterItem = bundle != null ? (ImproveRecordMaasFilterItem) bundle.getParcelable("PARAM_1_PARCELABLE") : null;
        if (improveRecordMaasFilterItem == null) {
            return;
        }
        kotlinx.coroutines.l.d(n0Var.f356596g, null, null, new k(improveRecordMaasFilterItem, n0Var, null), 3, null);
    }
}
