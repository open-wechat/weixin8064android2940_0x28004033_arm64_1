package ep2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class j implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ l f222971d;

    public j(l lVar) {
        this.f222971d = lVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/webview/ad/FinderViewScrollContainer$initRootView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f222971d.b();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/webview/ad/FinderViewScrollContainer$initRootView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
