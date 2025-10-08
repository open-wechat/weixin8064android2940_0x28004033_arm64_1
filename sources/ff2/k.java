package ff2;

import android.view.ViewTreeObserver;
import com.tencent.mm.ui.widget.RoundCornerRelativeLayout;

/* loaded from: classes2.dex */
public final class k implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RoundCornerRelativeLayout f228685d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RoundCornerRelativeLayout f228686e;

    public k(RoundCornerRelativeLayout roundCornerRelativeLayout, RoundCornerRelativeLayout roundCornerRelativeLayout2) {
        this.f228685d = roundCornerRelativeLayout;
        this.f228686e = roundCornerRelativeLayout2;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        RoundCornerRelativeLayout roundCornerRelativeLayout = this.f228685d;
        roundCornerRelativeLayout.setRadius(this.f228686e.getHeight() / 2.0f);
        ViewTreeObserver viewTreeObserver = roundCornerRelativeLayout.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.removeOnGlobalLayoutListener(this);
        }
    }
}
