package ef4;

import android.widget.ScrollView;
import com.tencent.mm.plugin.wallet.wecoin.ui.WeCoinEncashView;

/* loaded from: classes10.dex */
public final class e1 implements com.tencent.mm.wallet_core.ui.m {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WeCoinEncashView f220958a;

    public e1(WeCoinEncashView weCoinEncashView) {
        this.f220958a = weCoinEncashView;
    }

    @Override // com.tencent.mm.wallet_core.ui.m
    public final void onVisibleStateChange(boolean z16) {
        WeCoinEncashView weCoinEncashView = this.f220958a;
        if (z16) {
            ScrollView scrollView = weCoinEncashView.f169137i;
            if (scrollView != null) {
                scrollView.postDelayed(new c1(weCoinEncashView), 100L);
                return;
            } else {
                kotlin.jvm.internal.o.o("rootView");
                throw null;
            }
        }
        ScrollView scrollView2 = weCoinEncashView.f169137i;
        if (scrollView2 != null) {
            scrollView2.scrollTo(0, 0);
        } else {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
    }
}
