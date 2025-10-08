package p62;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class p3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ q3 f325044d;

    public p3(q3 q3Var) {
        this.f325044d = q3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/component/FinderLiveGameWelfareTaskBubbleViewCallback$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.a aVar = this.f325044d.f325079h;
        if (aVar != null) {
            aVar.invoke();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/component/FinderLiveGameWelfareTaskBubbleViewCallback$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
