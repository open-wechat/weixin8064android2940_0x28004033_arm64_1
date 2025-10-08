package rs2;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fts.ui.e3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import ox0.i2;
import r53.i3;

/* loaded from: classes9.dex */
public class j extends o0 {

    /* renamed from: c */
    public final /* synthetic */ k f349069c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(k kVar) {
        super(kVar);
        this.f349069c = kVar;
    }

    @Override // rs2.o0, js2.f
    public void b(Context context, js2.e eVar, js2.g gVar, Object... objArr) {
        super.b(context, eVar, gVar, objArr);
        k kVar = (k) gVar;
        n0 n0Var = (n0) eVar;
        e3.h(n0Var.f349101a, this.f349069c.f283906d);
        if (x8.K0(kVar.f349119q.f233147g)) {
            ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(n0Var.f349103c, kVar.f349119q.f233145e);
        } else {
            ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(n0Var.f349103c, kVar.f349119q.f233147g);
        }
        if (d3.d4(kVar.f349119q.f233147g) || d3.g4(kVar.f349119q.f233147g)) {
            rg0.j1.i();
            d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).fa().n(kVar.f349119q.f233147g, true);
            ((i2) ((mx0.b0) bv4.n0.c(mx0.b0.class))).Ra(n0Var.f349104d.getContext(), n0Var.f349104d, kVar.C, d3VarN.V0(), d3VarN.O0(), is4.a.h(context, R.dimen.j4));
        } else {
            e3.a(kVar.C, n0Var.f349104d);
        }
        e3.a(kVar.f349123u, n0Var.f349105e);
        e3.a(kVar.f349125w, n0Var.f349108h);
    }
}
