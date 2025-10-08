package hr0;

import android.view.View;
import java.util.ArrayList;
import js0.b7;
import js0.m7;
import js0.v5;
import js0.w5;

/* loaded from: classes6.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ f f264407d;

    public a(f fVar) {
        this.f264407d = fVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/shoot_composing/sidebar/BackgroundPlugin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m7 m7Var = (m7) ((zj0.l0) bv4.n0.c(zj0.l0.class));
        kotlinx.coroutines.l.d(m7Var.ga(), null, null, new b7(m7Var, null), 3, null);
        f fVar = this.f264407d;
        View view2 = fVar.f426200d;
        kotlin.jvm.internal.o.g(view2, "<this>");
        view2.performHapticFeedback(6);
        fVar.f264439o = !fVar.f264439o;
        fVar.b();
        if (fVar.f264439o) {
            m7 m7Var2 = (m7) ((zj0.l0) bv4.n0.c(zj0.l0.class));
            kotlinx.coroutines.l.d(m7Var2.ga(), null, null, new w5(m7Var2, null), 3, null);
        } else {
            m7 m7Var3 = (m7) ((zj0.l0) bv4.n0.c(zj0.l0.class));
            kotlinx.coroutines.l.d(m7Var3.ga(), null, null, new v5(m7Var3, null), 3, null);
        }
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/shoot_composing/sidebar/BackgroundPlugin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
