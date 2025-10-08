package qz0;

import com.tencent.mm.plugin.account.bind.ui.AutoBottomScrollView;

/* loaded from: classes6.dex */
public class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AutoBottomScrollView f340964d;

    public a(AutoBottomScrollView autoBottomScrollView) {
        this.f340964d = autoBottomScrollView;
    }

    @Override // java.lang.Runnable
    public void run() {
        AutoBottomScrollView autoBottomScrollView = this.f340964d;
        autoBottomScrollView.smoothScrollTo(0, autoBottomScrollView.getBottom());
    }
}
