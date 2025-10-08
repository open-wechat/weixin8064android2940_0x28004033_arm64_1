package f75;

import android.animation.Animator;
import com.tencent.mm.view.refreshLayout.WxRefreshLayout;

/* loaded from: classes14.dex */
public final class h extends k75.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WxRefreshLayout f227165d;

    public h(WxRefreshLayout wxRefreshLayout) {
        this.f227165d = wxRefreshLayout;
    }

    @Override // k75.a
    public void b(Animator animator) {
        boolean z16 = false;
        if (animator != null && animator.getDuration() == 0) {
            z16 = true;
        }
        if (z16) {
            return;
        }
        this.f227165d.setDirectLoadingState(true);
    }
}
