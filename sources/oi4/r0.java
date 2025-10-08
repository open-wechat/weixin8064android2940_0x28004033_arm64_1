package oi4;

import android.widget.Button;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gif.MMAnimateView;
import com.tencent.mm.plugin.websearch.ui.WebSearchImageLoadingUI;

/* loaded from: classes3.dex */
public final class r0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WebSearchImageLoadingUI f320049d;

    public r0(WebSearchImageLoadingUI webSearchImageLoadingUI) {
        this.f320049d = webSearchImageLoadingUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WebSearchImageLoadingUI webSearchImageLoadingUI = this.f320049d;
        ((MMAnimateView) webSearchImageLoadingUI.findViewById(R.id.im6)).setVisibility(8);
        ((TextView) webSearchImageLoadingUI.findViewById(R.id.iml)).setVisibility(8);
        ((TextView) webSearchImageLoadingUI.findViewById(R.id.dhn)).setVisibility(8);
        ((Button) webSearchImageLoadingUI.findViewById(R.id.dhe)).setVisibility(8);
        ((TextView) webSearchImageLoadingUI.findViewById(R.id.dkg)).setVisibility(0);
        ((Button) webSearchImageLoadingUI.findViewById(R.id.dkd)).setVisibility(0);
        ((Button) webSearchImageLoadingUI.findViewById(R.id.dkd)).setOnClickListener(new q0(webSearchImageLoadingUI));
    }
}
