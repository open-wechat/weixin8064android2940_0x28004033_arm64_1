package q35;

import android.view.View;
import com.tencent.mm.ui.search.WeAppWebSearchView;
import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class z implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WeAppWebSearchView f332903d;

    public z(WeAppWebSearchView weAppWebSearchView) {
        this.f332903d = weAppWebSearchView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/search/WeAppWebSearchView$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        x xVar = this.f332903d.f196634m;
        if (xVar != null) {
            o.d(view);
            xVar.onClickCancelBtn(view);
        }
        ie0.a.h(this, "com/tencent/mm/ui/search/WeAppWebSearchView$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
