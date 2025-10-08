package oi4;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gif.MMAnimateView;
import com.tencent.mm.plugin.websearch.ui.WebSearchImageLoadingUI;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class t0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WebSearchImageLoadingUI f320059d;

    /* renamed from: e */
    public final /* synthetic */ String f320060e;

    public t0(WebSearchImageLoadingUI webSearchImageLoadingUI, String str) {
        this.f320059d = webSearchImageLoadingUI;
        this.f320060e = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/websearch/ui/WebSearchImageLoadingUI$startImageSearch$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WebSearchImageLoadingUI webSearchImageLoadingUI = this.f320059d;
        ((MMAnimateView) webSearchImageLoadingUI.findViewById(R.id.im6)).setVisibility(0);
        ((TextView) webSearchImageLoadingUI.findViewById(R.id.iml)).setVisibility(0);
        ((TextView) webSearchImageLoadingUI.findViewById(R.id.dhn)).setVisibility(8);
        ((Button) webSearchImageLoadingUI.findViewById(R.id.dhe)).setVisibility(8);
        WebSearchImageLoadingUI webSearchImageLoadingUI2 = this.f320059d;
        String str = webSearchImageLoadingUI2.f171646g;
        long j16 = webSearchImageLoadingUI2.f171645f;
        int i16 = webSearchImageLoadingUI2.f171649m;
        String imagePath = this.f320060e;
        kotlin.jvm.internal.o.f(imagePath, "$imagePath");
        webSearchImageLoadingUI2.M6(str, j16, i16, imagePath);
        ie0.a.h(this, "com/tencent/mm/plugin/websearch/ui/WebSearchImageLoadingUI$startImageSearch$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
