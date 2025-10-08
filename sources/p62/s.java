package p62;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class s implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ t f325108d;

    public s(t tVar) {
        this.f325108d = tVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/component/FinderLiveAllowanceGiftCardViewCallback$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.a aVar = this.f325108d.f325135i;
        if (aVar != null) {
            aVar.invoke();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/component/FinderLiveAllowanceGiftCardViewCallback$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
