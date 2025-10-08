package hr0;

import android.view.View;
import java.util.ArrayList;
import java.util.Map;
import jr0.r4;
import jr0.z7;
import js0.m7;
import js0.r6;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.q2;

/* loaded from: classes6.dex */
public final class a1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b1 f264411d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z7 f264412e;

    public a1(b1 b1Var, z7 z7Var) {
        this.f264411d = b1Var;
        this.f264412e = z7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/shoot_composing/sidebar/ReplayPlugin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ((js0.o0) ((zj0.k0) bv4.n0.c(zj0.k0.class))).getClass();
        m7 m7Var = (m7) ((zj0.l0) bv4.n0.c(zj0.l0.class));
        kotlinx.coroutines.l.d(m7Var.ga(), null, null, new r6(m7Var, null), 3, null);
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        Map mapDa = m7Var.da();
        mapDa.put("view_id", "sc_click_replay");
        ((kq1.a) vVar).Qb("sc_click_replay", null, mapDa, 6, false);
        View view2 = this.f264411d.f426200d;
        kotlin.jvm.internal.o.g(view2, "<this>");
        view2.performHapticFeedback(6);
        z7 z7Var = this.f264412e;
        q2 q2Var = z7Var.N1;
        if (!((q2Var == null || ((b3) q2Var).Q()) ? false : true)) {
            z7Var.N1 = kotlinx.coroutines.l.d(z7Var.f283093J, null, null, new r4(z7Var, null), 3, null);
        }
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/shoot_composing/sidebar/ReplayPlugin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
