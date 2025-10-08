package va2;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import ba2.s1;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.mic.voiceroom.wave.RipperAnimateView;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.ad;
import oe2.o1;
import oe2.p1;
import oe2.z3;
import wa2.m0;
import wa2.o0;

/* loaded from: classes14.dex */
public final class y extends za2.c {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(Context context, m0 pluginAbility, o0 service) {
        super(context, pluginAbility, service);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(pluginAbility, "pluginAbility");
        kotlin.jvm.internal.o.g(service, "service");
    }

    @Override // za2.c, gb2.m
    public void L() {
        super.L();
        getRoot().getViewTreeObserver().addOnPreDrawListener(new x(this));
    }

    @Override // za2.c
    public void S() {
        View viewInflate = ad.b(getContext()).inflate(R.layout.d6h, (ViewGroup) this, false);
        ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate;
        int i16 = R.id.qrn;
        ImageView imageView = (ImageView) q5.b.a(viewInflate, R.id.qrn);
        if (imageView != null) {
            i16 = R.id.qxy;
            RipperAnimateView ripperAnimateView = (RipperAnimateView) q5.b.a(viewInflate, R.id.qxy);
            if (ripperAnimateView != null) {
                setWaveView(ripperAnimateView);
                getPluginAbility().Y().b(new w(this));
                setFinderLiveMicUserAvatar(imageView);
                kotlin.jvm.internal.o.f(constraintLayout, "getRoot(...)");
                setRoot(constraintLayout);
                return;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i16)));
    }

    @Override // za2.c, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getAnchorAudioModeLayout() {
        return null;
    }

    @Override // za2.c, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ FrameLayout getAnchorCriticalLayout() {
        return null;
    }

    @Override // za2.c, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ o92.a getBattleResultWidget() {
        return null;
    }

    @Override // za2.c, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ s1 getBattleTipsWidget() {
        return null;
    }

    @Override // za2.c, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ FrameLayout getCriticalGiftLayout() {
        return null;
    }

    @Override // za2.c, gb2.m, cb2.m
    public /* bridge */ /* synthetic */ ValueAnimator getGiftInAnimator() {
        return null;
    }

    @Override // za2.c, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getLotteryBubbleRootView() {
        return null;
    }

    @Override // za2.c, gb2.m, wa2.l0
    public cb2.m getMicGiftCallback() {
        return this;
    }

    @Override // wa2.i
    public String getTagString() {
        return "BroadcastAnchorWidget";
    }

    @Override // za2.c, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getVoteBubbleRootView() {
        return null;
    }

    @Override // wa2.i
    public void t(ImageView imageView) {
        xd2.p bindLinkMicUser = getBindLinkMicUser();
        if (bindLinkMicUser == null || imageView == null) {
            return;
        }
        imageView.setVisibility(0);
        boolean zL3 = d3.L3(bindLinkMicUser.f422721c);
        p1 p1Var = p1.f319052a;
        if (zL3) {
            p1Var.a().c(new z3(bindLinkMicUser.f422720b, f40.f119622f), imageView, p1Var.h(o1.f319037s));
        } else {
            p1Var.l().c(new oe2.w(bindLinkMicUser.f422720b, null, 2, null), imageView, p1Var.h(o1.f319037s));
        }
    }
}
