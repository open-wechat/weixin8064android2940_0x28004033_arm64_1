package va2;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import ba2.s1;
import com.tencent.mm.plugin.finder.live.mic.voiceroom.wave.RipperAnimateView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.ad;
import wa2.m0;
import wa2.o0;

/* loaded from: classes14.dex */
public final class d0 extends gb2.m {

    /* renamed from: t */
    public final v72.i f380555t;

    /* renamed from: u */
    public final RipperAnimateView f380556u;

    /* renamed from: v */
    public final ab2.c f380557v;

    /* renamed from: w */
    public boolean f380558w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(Context context, m0 pluginAbility, o0 service) {
        super(context, pluginAbility, service, 1);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(pluginAbility, "pluginAbility");
        kotlin.jvm.internal.o.g(service, "service");
        v72.i iVarA = v72.i.a(ad.b(context), this, false);
        this.f380555t = iVarA;
        iVarA.f379753h.setVisibility(4);
        iVarA.f379754i.f379686a.setVisibility(4);
        addView(iVarA.f379746a);
        RipperAnimateView ripperAnimateView = iVarA.f379756k;
        this.f380556u = ripperAnimateView;
        if (ripperAnimateView != null) {
            ripperAnimateView.b(service.a());
        }
        this.f380557v = new b0(this);
        setClipChildren(false);
    }

    @Override // gb2.m
    public void G(boolean z16) {
        if (this.f380558w == z16) {
            ab2.c cVar = this.f380557v;
            boolean z17 = false;
            if (cVar != null && ((b0) cVar).c() == z16) {
                z17 = true;
            }
            if (!z17) {
                return;
            }
        }
        m2.j(getTAG(), "notifyUserVolumeChange notTalking:" + z16 + " lastNotTalking: " + this.f380558w, null);
        this.f380558w = z16;
        ah0.v.V(new c0(z16, this));
    }

    @Override // gb2.m
    public void L() {
        RipperAnimateView ripperAnimateView = this.f380556u;
        if (ripperAnimateView != null) {
            ripperAnimateView.b(getService().a());
        }
        xd2.p bindLinkMicUser = getBindLinkMicUser();
        if (bindLinkMicUser != null) {
            if (d3.L3(bindLinkMicUser.f422721c)) {
                if (ripperAnimateView != null) {
                    ripperAnimateView.setAnimateMode(ua2.e.f371652d);
                }
            } else if (ripperAnimateView != null) {
                ripperAnimateView.setAnimateMode(ua2.e.f371653e);
            }
        }
        if (getBindLinkMicUser() != null) {
            t(this.f380555t.f379755j);
        }
    }

    @Override // gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getAnchorAudioModeLayout() {
        return null;
    }

    @Override // gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ FrameLayout getAnchorCriticalLayout() {
        return null;
    }

    @Override // gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ o92.a getBattleResultWidget() {
        return null;
    }

    @Override // gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ s1 getBattleTipsWidget() {
        return null;
    }

    @Override // gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ FrameLayout getCriticalGiftLayout() {
        return null;
    }

    @Override // gb2.m, cb2.m
    public /* bridge */ /* synthetic */ ValueAnimator getGiftInAnimator() {
        return null;
    }

    @Override // gb2.m, cb2.m
    public /* bridge */ /* synthetic */ ViewGroup getGiftRootView() {
        return null;
    }

    @Override // gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getLotteryBubbleRootView() {
        return null;
    }

    @Override // gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getLuckyMoneyRootView() {
        return null;
    }

    @Override // gb2.m, wa2.l0
    public cb2.m getMicGiftCallback() {
        return this;
    }

    @Override // wa2.i
    public String getTagString() {
        return "FinderLiveVoiceRoomFloatVisitorWidget";
    }

    @Override // gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getVoteBubbleRootView() {
        return null;
    }
}
