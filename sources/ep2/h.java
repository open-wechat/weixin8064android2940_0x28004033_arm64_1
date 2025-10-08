package ep2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class h implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ i f222956d;

    public h(i iVar) {
        this.f222956d = iVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/webview/ad/FinderScrollDialog$initRootView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f222956d.d();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/webview/ad/FinderScrollDialog$initRootView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
