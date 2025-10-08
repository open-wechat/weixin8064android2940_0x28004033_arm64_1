package vi2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class x0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g1 f382436d;

    public x0(g1 g1Var) {
        this.f382436d = g1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/post/PostExtendLinkUIC$checkDramaVisible$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        g1 g1Var = this.f382436d;
        g1Var.getClass();
        g1Var.E3(76);
        di5.a aVar = g1Var.f382256i;
        if (aVar != null) {
            aVar.invoke();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/post/PostExtendLinkUIC$checkDramaVisible$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
