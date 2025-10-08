package q35;

import android.view.View;
import com.tencent.mm.ui.search.WeAppWebSearchView;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class a0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WeAppWebSearchView f332881d;

    public a0(WeAppWebSearchView weAppWebSearchView) {
        this.f332881d = weAppWebSearchView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/search/WeAppWebSearchView$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WeAppWebSearchView weAppWebSearchView = this.f332881d;
        weAppWebSearchView.getMFtsEditText().m();
        weAppWebSearchView.getMFtsEditText().s();
        ie0.a.h(this, "com/tencent/mm/ui/search/WeAppWebSearchView$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
