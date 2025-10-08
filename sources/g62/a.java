package g62;

import android.view.View;
import com.tencent.mm.plugin.finder.live.bubble.FrameBubbleContentLayout;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public abstract class a implements h {

    /* renamed from: d */
    public final View f236190d;

    /* renamed from: e */
    public final String f236191e;

    /* renamed from: f */
    public final FrameBubbleContentLayout f236192f;

    public a(View oriRootView, FrameBubbleContentLayout frameBubbleContentLayout) {
        o.g(oriRootView, "oriRootView");
        this.f236190d = oriRootView;
        this.f236191e = "BaseLiveBubbleView_" + r();
        this.f236192f = frameBubbleContentLayout;
        if (frameBubbleContentLayout != null) {
            frameBubbleContentLayout.setSceneStateListener(this);
        }
        if (frameBubbleContentLayout != null) {
            frameBubbleContentLayout.b();
        }
    }

    public View h() {
        return q();
    }

    public final View p(int i16) {
        View view = this.f236192f;
        if (view == null) {
            view = this.f236190d;
        }
        return view.findViewById(i16);
    }

    public final View q() {
        FrameBubbleContentLayout frameBubbleContentLayout = this.f236192f;
        View childAt = frameBubbleContentLayout != null ? frameBubbleContentLayout.getChildAt(0) : null;
        return childAt == null ? this.f236190d : childAt;
    }

    public abstract String r();

    public final int s() {
        View view = this.f236192f;
        if (view == null) {
            view = this.f236190d;
        }
        return view.getVisibility();
    }

    public final boolean t() {
        FrameBubbleContentLayout frameBubbleContentLayout = this.f236192f;
        return frameBubbleContentLayout != null && frameBubbleContentLayout.f105670i == 2;
    }

    public final void u() {
        m2.j(this.f236191e, "requestBubbleHide", null);
        FrameBubbleContentLayout frameBubbleContentLayout = this.f236192f;
        if (frameBubbleContentLayout != null) {
            frameBubbleContentLayout.c();
        }
    }

    public void v() {
        m2.j(this.f236191e, "requestBubbleShow", null);
        FrameBubbleContentLayout frameBubbleContentLayout = this.f236192f;
        if (frameBubbleContentLayout != null) {
            frameBubbleContentLayout.d();
        }
    }
}
