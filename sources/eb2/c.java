package eb2;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import ba2.s1;
import cb2.m;
import com.tencent.mm.plugin.finder.live.view.FinderFixedTextView;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import v72.h0;
import wa2.m0;
import wa2.o0;
import za2.o;

/* loaded from: classes14.dex */
public final class c extends o {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Context context, m0 pluginAbility, o0 service) {
        super(context, pluginAbility, service);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(pluginAbility, "pluginAbility");
        kotlin.jvm.internal.o.g(service, "service");
    }

    @Override // za2.o
    public void U() {
        h0 h0VarA = h0.a(ad.b(getContext()), this, false);
        FrameLayout finderLiveMicMuteIcon = h0VarA.f379738e;
        kotlin.jvm.internal.o.f(finderLiveMicMuteIcon, "finderLiveMicMuteIcon");
        setFinderLiveMicMuteIcon(finderLiveMicMuteIcon);
        WeImageView finderLiveMicMuteIconWe = h0VarA.f379739f;
        kotlin.jvm.internal.o.f(finderLiveMicMuteIconWe, "finderLiveMicMuteIconWe");
        setFinderLiveMicMuteIconWe(finderLiveMicMuteIconWe);
        RelativeLayout relativeLayout = h0VarA.f379734a;
        kotlin.jvm.internal.o.f(relativeLayout, "getRoot(...)");
        setRoot(relativeLayout);
        ConstraintLayout constraintLayout = h0VarA.f379740g.f379909a;
        kotlin.jvm.internal.o.f(constraintLayout, "getRoot(...)");
        setFinderLiveMicNewNormalMicGiftItemLayout(constraintLayout);
        setFinderLiveVideoLinkBottomBarUserLevel(h0VarA.f379744k);
        FinderFixedTextView finderLiveVideoLinkBottomBarName = h0VarA.f379743j;
        kotlin.jvm.internal.o.f(finderLiveVideoLinkBottomBarName, "finderLiveVideoLinkBottomBarName");
        setFinderLiveVideoLinkBottomBarName(finderLiveVideoLinkBottomBarName);
        setFinderLiveMicHeartText(h0VarA.f379737d);
        setFinderLiveMicTagText(h0VarA.f379742i.f379926b);
        RelativeLayout relativeLayout2 = h0VarA.f379736c.f379976a;
        kotlin.jvm.internal.o.f(relativeLayout2, "getRoot(...)");
        setFinderLiveLuckyMoneyBubbleUiRoot(relativeLayout2);
    }

    @Override // za2.o, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getAnchorAudioModeLayout() {
        return null;
    }

    @Override // za2.o, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ FrameLayout getAnchorCriticalLayout() {
        return null;
    }

    @Override // za2.o, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ o92.a getBattleResultWidget() {
        return null;
    }

    @Override // za2.o, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ s1 getBattleTipsWidget() {
        return null;
    }

    @Override // za2.o, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ FrameLayout getCriticalGiftLayout() {
        return null;
    }

    @Override // za2.o, gb2.m, cb2.m
    public /* bridge */ /* synthetic */ ValueAnimator getGiftInAnimator() {
        return null;
    }

    @Override // za2.o, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getLotteryBubbleRootView() {
        return null;
    }

    @Override // za2.o, gb2.m, wa2.l0
    public m getMicGiftCallback() {
        return this;
    }

    @Override // wa2.i
    public String getTagString() {
        return "GrabCoverVideoWidget";
    }

    @Override // za2.o, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getVoteBubbleRootView() {
        return null;
    }
}
