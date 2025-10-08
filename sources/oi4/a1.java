package oi4;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gif.MMAnimateView;
import com.tencent.mm.plugin.websearch.ui.WebSearchSnsImageLoadingUI;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class a1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WebSearchSnsImageLoadingUI f319997d;

    public a1(WebSearchSnsImageLoadingUI webSearchSnsImageLoadingUI) {
        this.f319997d = webSearchSnsImageLoadingUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/websearch/ui/WebSearchSnsImageLoadingUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WebSearchSnsImageLoadingUI webSearchSnsImageLoadingUI = this.f319997d;
        ((MMAnimateView) webSearchSnsImageLoadingUI.findViewById(R.id.im6)).setVisibility(0);
        ((TextView) webSearchSnsImageLoadingUI.findViewById(R.id.iml)).setVisibility(0);
        ((TextView) webSearchSnsImageLoadingUI.findViewById(R.id.dhn)).setVisibility(8);
        ((Button) webSearchSnsImageLoadingUI.findViewById(R.id.dhe)).setVisibility(8);
        webSearchSnsImageLoadingUI.L6(webSearchSnsImageLoadingUI.f171666q);
        ie0.a.h(this, "com/tencent/mm/plugin/websearch/ui/WebSearchSnsImageLoadingUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
