package wm2;

import android.view.View;
import java.util.ArrayList;
import wq4.g81;
import wq4.vf2;

/* loaded from: classes2.dex */
public final class d0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ j0 f393592d;

    public d0(j0 j0Var) {
        this.f393592d = j0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        g81 g81Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/upload/postui/postwidget/FinderPostMusicWidget$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        j0 j0Var = this.f393592d;
        vf2 vf2Var = j0Var.f393611h;
        if (vf2Var != null && (g81Var = (g81) vf2Var.getCustom(3)) != null) {
            j0Var.f393612i = tf2.m0.f364225b.a(j0Var.f393607d, g81Var, "originalId=" + j0Var.f393609f, new f0(j0Var));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/upload/postui/postwidget/FinderPostMusicWidget$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
