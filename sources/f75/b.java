package f75;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.tencent.mm.view.refreshLayout.WxRefreshLayout;
import kotlin.jvm.internal.o;

/* loaded from: classes14.dex */
public final class b extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WxRefreshLayout f227144d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f227145e;

    public b(WxRefreshLayout wxRefreshLayout, boolean z16) {
        this.f227144d = wxRefreshLayout;
        this.f227145e = z16;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        o.g(animation, "animation");
        if (animation.getDuration() == 0) {
            return;
        }
        WxRefreshLayout wxRefreshLayout = this.f227144d;
        wxRefreshLayout.A.f309351e = null;
        i75.g headerPlugin = wxRefreshLayout.getHeaderPlugin();
        n75.a aVar = wxRefreshLayout.f200380h;
        if (headerPlugin == null) {
            aVar.e(m75.b.f303037p);
            return;
        }
        m75.b bVar = aVar.f309330b;
        m75.b bVar2 = m75.b.f303046y;
        if (!(bVar == bVar2)) {
            aVar.e(bVar2);
        }
        boolean z16 = this.f227145e;
        wxRefreshLayout.setRefreshingState(z16);
        wxRefreshLayout.x(z16);
    }
}
