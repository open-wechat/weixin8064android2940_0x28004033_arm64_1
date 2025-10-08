package oi4;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gif.MMAnimateView;
import com.tencent.mm.plugin.websearch.ui.WebSearchImageLoadingUI;

/* loaded from: classes3.dex */
public final class v0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WebSearchImageLoadingUI f320069d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(WebSearchImageLoadingUI webSearchImageLoadingUI) {
        super(0);
        this.f320069d = webSearchImageLoadingUI;
    }

    @Override // di5.a
    public Object invoke() {
        WebSearchImageLoadingUI webSearchImageLoadingUI = this.f320069d;
        ((MMAnimateView) webSearchImageLoadingUI.findViewById(R.id.im6)).setVisibility(8);
        ((TextView) webSearchImageLoadingUI.findViewById(R.id.iml)).setVisibility(8);
        ((TextView) webSearchImageLoadingUI.findViewById(R.id.dhn)).setVisibility(0);
        ((TextView) webSearchImageLoadingUI.findViewById(R.id.dhe)).setVisibility(0);
        return oh5.f0.f319900a;
    }
}
