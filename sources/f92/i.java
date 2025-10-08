package f92;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import ba2.s1;
import cb2.m;
import com.tencent.mm.plugin.finder.live.mic.voiceroom.wave.RipperAnimateView;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.storage.d3;
import kotlin.jvm.internal.o;
import oe2.o1;
import oe2.p1;
import oe2.z3;
import wa2.m0;
import wa2.n0;
import wa2.o0;
import xd2.p;

/* loaded from: classes14.dex */
public final class i extends j {
    public RipperAnimateView D;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(Context context, m0 pluginAbility, o0 service) {
        super(context, pluginAbility, service, 1);
        o.g(context, "context");
        o.g(pluginAbility, "pluginAbility");
        o.g(service, "service");
        if (pluginAbility.K() == n0.f390170d) {
            getRoot().setOnClickListener(new e(service, this));
        }
    }

    @Override // gb2.m
    public void L() {
        p bindLinkMicUser = getBindLinkMicUser();
        if (bindLinkMicUser != null) {
            v(getNickTextView());
            t(getAvatarView());
            f(bindLinkMicUser.f422732n, bindLinkMicUser.f422740v, false);
            M(getMicHeartTextView());
        }
        if (z()) {
            getMicHeartTextView().setOnClickListener(this);
            setTouchDelegate(getMicHeartTextView());
        }
        RipperAnimateView ripperAnimateView = this.D;
        if (ripperAnimateView != null) {
            ripperAnimateView.b(getService().a());
        }
        p bindLinkMicUser2 = getBindLinkMicUser();
        if (bindLinkMicUser2 != null) {
            if (d3.L3(bindLinkMicUser2.f422721c)) {
                RipperAnimateView ripperAnimateView2 = this.D;
                if (ripperAnimateView2 != null) {
                    ripperAnimateView2.setAnimateMode(ua2.e.f371652d);
                }
            } else {
                RipperAnimateView ripperAnimateView3 = this.D;
                if (ripperAnimateView3 != null) {
                    ripperAnimateView3.setAnimateMode(ua2.e.f371653e);
                }
            }
        }
        getFinderLiveMicGiftItemLayout().setVisibility(8);
    }

    @Override // f92.j, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getAnchorAudioModeLayout() {
        return null;
    }

    @Override // f92.j, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ FrameLayout getAnchorCriticalLayout() {
        return null;
    }

    @Override // f92.j, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ o92.a getBattleResultWidget() {
        return null;
    }

    @Override // f92.j, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ s1 getBattleTipsWidget() {
        return null;
    }

    @Override // f92.j, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ FrameLayout getCriticalGiftLayout() {
        return null;
    }

    @Override // f92.j, gb2.m, cb2.m
    public ValueAnimator getGiftInAnimator() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new f(this));
        return valueAnimatorOfFloat;
    }

    @Override // f92.j, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getLotteryBubbleRootView() {
        return null;
    }

    @Override // f92.j, gb2.m, wa2.l0
    public m getMicGiftCallback() {
        return this;
    }

    @Override // wa2.i
    public String getTagString() {
        return "KTVSingMicAudioCoverWidget";
    }

    @Override // f92.j, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getVoteBubbleRootView() {
        return null;
    }

    public final RipperAnimateView getWaveView() {
        return this.D;
    }

    public final void setWaveView(RipperAnimateView ripperAnimateView) {
        this.D = ripperAnimateView;
    }

    @Override // wa2.i
    public void t(ImageView imageView) {
        p bindLinkMicUser = getBindLinkMicUser();
        if (bindLinkMicUser == null || imageView == null) {
            return;
        }
        imageView.setVisibility(0);
        boolean zL3 = d3.L3(bindLinkMicUser.f422721c);
        p1 p1Var = p1.f319052a;
        if (zL3) {
            p1Var.a().c(new z3(bindLinkMicUser.f422720b, f40.f119622f), imageView, p1Var.h(o1.f319037s));
        } else {
            p1Var.l().c(new z3(bindLinkMicUser.f422720b, f40.f119622f), imageView, p1Var.h(o1.f319037s));
        }
    }
}
