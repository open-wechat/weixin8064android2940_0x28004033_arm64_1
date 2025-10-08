package oi4;

import android.view.View;
import com.tencent.mm.plugin.websearch.ui.WebSearchSnsImageLoadingUI;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class b1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WebSearchSnsImageLoadingUI f320003d;

    public b1(WebSearchSnsImageLoadingUI webSearchSnsImageLoadingUI) {
        this.f320003d = webSearchSnsImageLoadingUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/websearch/ui/WebSearchSnsImageLoadingUI$onError$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f320003d.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/websearch/ui/WebSearchSnsImageLoadingUI$onError$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
