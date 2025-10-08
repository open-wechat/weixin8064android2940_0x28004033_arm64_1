package ep2;

import android.view.View;
import com.tencent.mm.plugin.finder.webview.ad.ExpandableScrollFrameLayout;
import com.tencent.mm.plugin.finder.webview.ad.ScrollFrameLayout;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class v implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ a0 f223005d;

    public v(a0 a0Var) {
        this.f223005d = a0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/webview/ad/ScrollWebViewDialogHelper$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        a0 a0Var = this.f223005d;
        ScrollFrameLayout scrollFrameLayout = a0Var.f222948l;
        if (scrollFrameLayout instanceof ExpandableScrollFrameLayout) {
            ((ExpandableScrollFrameLayout) scrollFrameLayout).m();
        } else {
            a0Var.f222937a.a().dismiss();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/webview/ad/ScrollWebViewDialogHelper$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
