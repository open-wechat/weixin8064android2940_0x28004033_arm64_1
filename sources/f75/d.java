package f75;

import android.animation.Animator;
import com.tencent.mm.view.refreshLayout.WxRefreshLayout;

/* loaded from: classes14.dex */
public final class d extends k75.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WxRefreshLayout f227150d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f227151e;

    public d(WxRefreshLayout wxRefreshLayout, boolean z16) {
        this.f227150d = wxRefreshLayout;
        this.f227151e = z16;
    }

    @Override // k75.a
    public void b(Animator animator) {
        if (animator != null && animator.getDuration() == 0) {
            return;
        }
        WxRefreshLayout wxRefreshLayout = this.f227150d;
        wxRefreshLayout.getCValues().f236621f = false;
        if (this.f227151e) {
            wxRefreshLayout.E(true);
        }
        n75.a aVar = wxRefreshLayout.f200380h;
        if (aVar.f309330b == m75.b.f303034m) {
            aVar.c(m75.b.f303037p);
        }
    }
}
