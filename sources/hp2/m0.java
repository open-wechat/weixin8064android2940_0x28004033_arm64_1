package hp2;

import android.view.View;
import java.util.ArrayList;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public final class m0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ p0 f264196d;

    /* renamed from: e */
    public final /* synthetic */ LinkedList f264197e;

    public m0(p0 p0Var, LinkedList linkedList) {
        this.f264196d = p0Var;
        this.f264197e = linkedList;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/widget/post/PostVideoWidget$refresh$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        LinkedList linkedList = this.f264197e;
        if (linkedList == null) {
            linkedList = new LinkedList();
        }
        this.f264196d.u(linkedList);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/widget/post/PostVideoWidget$refresh$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
