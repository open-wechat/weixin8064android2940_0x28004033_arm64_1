package oi4;

import android.view.View;
import com.tencent.mm.plugin.websearch.ui.WebSearchImageLoadingUI;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class q0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WebSearchImageLoadingUI f320047d;

    public q0(WebSearchImageLoadingUI webSearchImageLoadingUI) {
        this.f320047d = webSearchImageLoadingUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/websearch/ui/WebSearchImageLoadingUI$onError$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f320047d.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/websearch/ui/WebSearchImageLoadingUI$onError$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
