package ef4;

import android.widget.ScrollView;
import android.widget.TextView;
import com.tencent.mm.plugin.wallet.wecoin.ui.WeCoinEncashView;

/* loaded from: classes10.dex */
public final class c1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeCoinEncashView f220925d;

    public c1(WeCoinEncashView weCoinEncashView) {
        this.f220925d = weCoinEncashView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        WeCoinEncashView weCoinEncashView = this.f220925d;
        TextView textView = weCoinEncashView.f169133e;
        if (textView == null) {
            kotlin.jvm.internal.o.o("mEncashTitleTV");
            throw null;
        }
        textView.getLocationInWindow(iArr);
        ScrollView scrollView = weCoinEncashView.f169137i;
        if (scrollView == null) {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
        scrollView.getLocationInWindow(iArr2);
        ScrollView scrollView2 = weCoinEncashView.f169137i;
        if (scrollView2 != null) {
            scrollView2.scrollBy(0, iArr[1] - iArr2[1]);
        } else {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
    }
}
