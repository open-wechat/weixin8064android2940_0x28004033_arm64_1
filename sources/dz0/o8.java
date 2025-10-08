package dz0;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.tencent.mm.plugin.finder.video.FinderFluentVideoView;

/* loaded from: classes4.dex */
public final class o8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pp2.k4 f217314d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d15.v f217315e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o8(pp2.k4 k4Var, d15.v vVar) {
        super(0);
        this.f217314d = k4Var;
        this.f217315e = vVar;
    }

    @Override // di5.a
    public Object invoke() {
        Object obj = this.f217314d;
        boolean z16 = obj instanceof View;
        View view = z16 ? (View) obj : null;
        ViewParent parent = view != null ? view.getParent() : null;
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderVideoSurfaceViewService", "onPerformStart#onFirstFrame " + this.f217315e.f207552c, null);
            viewGroup.removeView(z16 ? (View) obj : null);
            kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.findersdk.api.IFinderFluentVideoView");
            pp2.q6 q6Var = (pp2.q6) obj;
            ((FinderFluentVideoView) q6Var).l0();
            if (!(obj instanceof pp2.q6)) {
                q6Var = null;
            }
            if (q6Var != null) {
                q6Var.setFirstVideoFrameRenderedAfterSurfaceChange(null);
            }
        }
        return oh5.f0.f319900a;
    }
}
