package rd2;

import android.view.animation.Animation;
import com.tencent.mm.plugin.finder.live.view.finderlivelogo.FinderLiveLogoGroupView;
import com.tencent.mm.plugin.finder.live.view.finderlivelogo.FinderLiveLogoItemView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class a implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderLiveLogoGroupView f344451a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FinderLiveLogoItemView f344452b;

    public a(FinderLiveLogoGroupView finderLiveLogoGroupView, FinderLiveLogoItemView finderLiveLogoItemView) {
        this.f344451a = finderLiveLogoGroupView;
        this.f344452b = finderLiveLogoItemView;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        m2.j("FinderLiveLogoGroupView", "#render animatorOut onAnimationEnd", null);
        this.f344451a.f109954f.removeView(this.f344452b);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
