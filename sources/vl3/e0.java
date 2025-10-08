package vl3;

import android.view.View;
import android.widget.FrameLayout;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import com.tencent.mm.sdk.platformtools.m2;
import y00.u0;

/* loaded from: classes9.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ f0 f384315d;

    /* renamed from: e */
    public final /* synthetic */ s0 f384316e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(f0 f0Var, s0 s0Var) {
        super(0);
        this.f384315d = f0Var;
        this.f384316e = s0Var;
    }

    @Override // di5.a
    public Object invoke() {
        u0 u0Var = this.f384315d.f384323n;
        View viewN = this.f384316e.n(R.id.m63);
        kotlin.jvm.internal.o.f(viewN, "getView(...)");
        ((nk2.b) u0Var).getClass();
        View childAt = ((FrameLayout) viewN).getChildAt(0);
        FinderThumbPlayerProxy finderThumbPlayerProxy = childAt instanceof FinderThumbPlayerProxy ? (FinderThumbPlayerProxy) childAt : null;
        if (finderThumbPlayerProxy != null) {
            m2.j("MicroMsg.FinderVideoPlayHelper", "stop mediaId:" + finderThumbPlayerProxy.getVideoMediaId(), null);
            finderThumbPlayerProxy.setVideoViewFocused(false);
            finderThumbPlayerProxy.stop();
        }
        return oh5.f0.f319900a;
    }
}
