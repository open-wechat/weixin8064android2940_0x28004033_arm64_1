package w92;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import ba2.s1;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.mic.voiceroom.wave.RipperAnimateView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import wa2.k0;
import wa2.m0;
import wa2.o0;
import xd2.p;

/* loaded from: classes14.dex */
public class o extends b {
    public RipperAnimateView F;
    public Drawable G;
    public boolean H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(Context context, m0 pluginAbility, o0 service) {
        super(context, pluginAbility, service);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(pluginAbility, "pluginAbility");
        kotlin.jvm.internal.o.g(service, "service");
    }

    @Override // w92.b, gb2.m
    public void H() {
        if (E()) {
            gb2.m.O(this, 0, 1, null);
        } else {
            R();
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
            r(getFinderLiveMicUserAvatar(), getMicTagTextView(), getMicTagLayout());
        }
        if (z()) {
            getMicHeartTextView().setOnClickListener(this);
            setTouchDelegate(getMicHeartTextView());
        }
        RipperAnimateView ripperAnimateView = this.F;
        if (ripperAnimateView != null) {
            ripperAnimateView.b(getService().a());
        }
        p bindLinkMicUser2 = getBindLinkMicUser();
        if (bindLinkMicUser2 != null) {
            if (d3.L3(bindLinkMicUser2.f422721c)) {
                RipperAnimateView ripperAnimateView2 = this.F;
                if (ripperAnimateView2 != null) {
                    ripperAnimateView2.setAnimateMode(ua2.e.f371652d);
                }
            } else {
                RipperAnimateView ripperAnimateView3 = this.F;
                if (ripperAnimateView3 != null) {
                    ripperAnimateView3.setAnimateMode(ua2.e.f371653e);
                }
            }
        }
        ViewGroup giftRootView = getGiftRootView();
        if (giftRootView != null) {
            giftRootView.setTranslationY(-is4.a.b(getContext(), 10));
        }
        e();
        getPluginAbility().Y().b(new k(this));
    }

    @Override // wa2.l0
    public void e() {
        String str;
        String str2;
        M(getMicHeartTextView());
        boolean z16 = this.H;
        k0 k0VarY = getPluginAbility().Y();
        p curBindLinkMicUser = getCurBindLinkMicUser();
        String str3 = "";
        if (curBindLinkMicUser == null || (str = curBindLinkMicUser.f422719a) == null) {
            str = "";
        }
        if (z16 != k0VarY.h(str)) {
            k0 k0VarY2 = getPluginAbility().Y();
            p curBindLinkMicUser2 = getCurBindLinkMicUser();
            if (curBindLinkMicUser2 != null && (str2 = curBindLinkMicUser2.f422719a) != null) {
                str3 = str2;
            }
            this.H = k0VarY2.h(str3);
            g();
        }
    }

    @Override // w92.b, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getAnchorAudioModeLayout() {
        return null;
    }

    @Override // w92.b, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ FrameLayout getAnchorCriticalLayout() {
        return null;
    }

    @Override // w92.b, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ o92.a getBattleResultWidget() {
        return null;
    }

    @Override // w92.b, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ s1 getBattleTipsWidget() {
        return null;
    }

    @Override // w92.b, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ FrameLayout getCriticalGiftLayout() {
        return null;
    }

    @Override // w92.b, gb2.m, cb2.m
    public ValueAnimator getGiftInAnimator() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new l(this));
        return valueAnimatorOfFloat;
    }

    @Override // w92.b, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getLotteryBubbleRootView() {
        return null;
    }

    @Override // w92.b, gb2.m, wa2.l0
    public cb2.m getMicGiftCallback() {
        return this;
    }

    @Override // wa2.i
    public Drawable getTagLayoutBackgroundDrawable() throws Resources.NotFoundException {
        Drawable drawable = this.G;
        if (drawable != null) {
            return drawable;
        }
        Drawable drawable2 = getContext().getResources().getDrawable(R.color.q2);
        kotlin.jvm.internal.o.f(drawable2, "getDrawable(...)");
        return drawable2;
    }

    @Override // wa2.i
    public String getTagString() {
        return "KTVRoomVisitorWidget";
    }

    @Override // gb2.m, wa2.i
    public String getTagText() throws Resources.NotFoundException {
        String string = getContext().getResources().getString(R.string.mjl);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }

    @Override // wa2.i
    public int getTagTextColor() {
        return getContext().getResources().getColor(R.color.aaz);
    }

    @Override // w92.b, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getVoteBubbleRootView() {
        return null;
    }

    @Override // wa2.i
    public void r(View view, TextView textView, ViewGroup viewGroup) {
        String str;
        super.r(view, textView, viewGroup);
        m2.j(getTAG(), "showMicTagLayout isSelfSinger: " + this.H, null);
        if (viewGroup == null) {
            return;
        }
        k0 k0VarY = getPluginAbility().Y();
        p bindLinkMicUser = getBindLinkMicUser();
        if (bindLinkMicUser == null || (str = bindLinkMicUser.f422719a) == null) {
            str = "";
        }
        viewGroup.setVisibility(k0VarY.h(str) ? 0 : 8);
    }

    @Override // gb2.m
    public boolean y() {
        return false;
    }
}
