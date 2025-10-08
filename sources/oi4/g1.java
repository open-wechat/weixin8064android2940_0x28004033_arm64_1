package oi4;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gif.MMAnimateView;
import com.tencent.mm.plugin.websearch.ui.WebSearchSnsImageLoadingUI;

/* loaded from: classes3.dex */
public final class g1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WebSearchSnsImageLoadingUI f320025d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(WebSearchSnsImageLoadingUI webSearchSnsImageLoadingUI) {
        super(0);
        this.f320025d = webSearchSnsImageLoadingUI;
    }

    @Override // di5.a
    public Object invoke() {
        WebSearchSnsImageLoadingUI webSearchSnsImageLoadingUI = this.f320025d;
        ((MMAnimateView) webSearchSnsImageLoadingUI.findViewById(R.id.im6)).setVisibility(8);
        ((TextView) webSearchSnsImageLoadingUI.findViewById(R.id.iml)).setVisibility(8);
        ((TextView) webSearchSnsImageLoadingUI.findViewById(R.id.dhn)).setVisibility(0);
        ((TextView) webSearchSnsImageLoadingUI.findViewById(R.id.dhe)).setVisibility(0);
        return oh5.f0.f319900a;
    }
}
