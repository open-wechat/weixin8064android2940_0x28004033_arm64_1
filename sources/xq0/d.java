package xq0;

import android.view.View;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes6.dex */
public final class d implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ l f426276d;

    /* renamed from: e */
    public final /* synthetic */ jr0.z7 f426277e;

    public d(l lVar, jr0.z7 z7Var) {
        this.f426276d = lVar;
        this.f426277e = z7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/shoot_composing/FavoritePlugin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        l lVar = this.f426276d;
        lVar.f426499o = !lVar.f426499o;
        lVar.f();
        zj0.k0 k0Var = (zj0.k0) bv4.n0.c(zj0.k0.class);
        String templateId = lVar.f426500p;
        boolean z16 = lVar.f426499o;
        ((js0.o0) k0Var).getClass();
        kotlin.jvm.internal.o.g(templateId, "templateId");
        js0.m7 m7Var = (js0.m7) ((zj0.l0) bv4.n0.c(zj0.l0.class));
        m7Var.getClass();
        kotlinx.coroutines.l.d(m7Var.ga(), null, null, new js0.f7(m7Var, templateId, z16, null), 3, null);
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        m7Var.Db(z16);
        Map mapDa = m7Var.da();
        String str = !z16 ? "sc_template_cancel_favorite" : "sc_template_favorite";
        mapDa.put("view_id", str);
        ((kq1.a) vVar).Qb(str, null, mapDa, 6, false);
        String templateId2 = lVar.f426500p;
        boolean z17 = lVar.f426499o;
        jr0.z7 z7Var = this.f426277e;
        z7Var.getClass();
        kotlin.jvm.internal.o.g(templateId2, "templateId");
        kotlinx.coroutines.l.d(z7Var.f283093J, null, null, new jr0.n3(z7Var, templateId2, z17, null), 3, null);
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/shoot_composing/FavoritePlugin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
