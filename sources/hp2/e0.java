package hp2;

import android.view.View;
import java.util.ArrayList;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public final class e0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ p0 f264171d;

    public e0(p0 p0Var) {
        this.f264171d = p0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/widget/post/PostVideoWidget$initNormalVideoLogic$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        p0 p0Var = this.f264171d;
        p0Var.getClass();
        LinkedList linkedList = new LinkedList();
        ArrayList arrayList2 = p0Var.f264238y;
        if (arrayList2 != null) {
            int i16 = 0;
            for (Object obj : arrayList2) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                linkedList.add(p0Var.q((String) obj, i16));
                i16 = i17;
            }
        }
        p0Var.u(linkedList);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/widget/post/PostVideoWidget$initNormalVideoLogic$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
