package j05;

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;

/* loaded from: classes.dex */
public final class i implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d */
    public final /* synthetic */ FrameLayout f275517d;

    /* renamed from: e */
    public final /* synthetic */ k f275518e;

    public i(FrameLayout frameLayout, k kVar) {
        this.f275517d = frameLayout;
        this.f275518e = kVar;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        View childAt;
        FrameLayout frameLayout = this.f275517d;
        if (frameLayout.getChildCount() == 0 || (childAt = frameLayout.getChildAt(0)) == null) {
            return;
        }
        int height = childAt.getHeight();
        k kVar = this.f275518e;
        int i16 = kVar.f275522d;
        int i17 = height - i16;
        if (i16 != 0 && height != 0 && i17 != 0 && i17 > 0) {
            frameLayout.post(new h(frameLayout, i17));
        }
        kVar.f275522d = height;
    }
}
