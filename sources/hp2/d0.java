package hp2;

import android.view.View;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.c40;

/* loaded from: classes2.dex */
public final class d0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ p0 f264161d;

    public d0(p0 p0Var) {
        this.f264161d = p0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/widget/post/PostVideoWidget$initFakeVideoLogic$1$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        p0 p0Var = this.f264161d;
        String str = p0Var.C;
        p0Var.getClass();
        LinkedList linkedList = new LinkedList();
        c40 c40Var = p0Var.B;
        if (c40Var != null) {
            linkedList.add(p0Var.r(c40Var));
        }
        p0Var.u(linkedList);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/widget/post/PostVideoWidget$initFakeVideoLogic$1$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
