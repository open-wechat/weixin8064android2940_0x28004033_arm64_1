package eb2;

import android.animation.ValueAnimator;
import android.content.Context;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import ba2.s1;
import cb2.m;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.widget.RoundCornerConstraintLayout;
import kotlin.jvm.internal.o;
import v72.f0;
import wa2.m0;
import wa2.o0;
import za2.l;

/* loaded from: classes14.dex */
public final class a extends l {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context, m0 pluginAbility, o0 service) {
        super(context, pluginAbility, service);
        o.g(context, "context");
        o.g(pluginAbility, "pluginAbility");
        o.g(service, "service");
    }

    @Override // za2.l
    public void T() {
        f0 f0VarA = f0.a(ad.b(getContext()), this, false);
        RoundCornerConstraintLayout roundCornerConstraintLayout = f0VarA.f379698a;
        o.f(roundCornerConstraintLayout, "getRoot(...)");
        setRoot(roundCornerConstraintLayout);
        FrameLayout finderLiveMicAnchorAudioLayout = f0VarA.f379703f;
        o.f(finderLiveMicAnchorAudioLayout, "finderLiveMicAnchorAudioLayout");
        setFinderLiveMicAnchorAudioLayout(finderLiveMicAnchorAudioLayout);
        RelativeLayout relativeLayout = f0VarA.f379708k.f379930a;
        o.f(relativeLayout, "getRoot(...)");
        setFinderLiveVoteBubbleRoot(relativeLayout);
        RelativeLayout relativeLayout2 = f0VarA.f379702e.f379976a;
        o.f(relativeLayout2, "getRoot(...)");
        setFinderLiveLuckyMoneyBubbleUiRoot(relativeLayout2);
        ConstraintLayout constraintLayout = f0VarA.f379705h.f379909a;
        o.f(constraintLayout, "getRoot(...)");
        setFinderLiveMicNewNormalMicGiftItemLayout(constraintLayout);
        RelativeLayout relativeLayout3 = f0VarA.f379701d.f379931a;
        o.f(relativeLayout3, "getRoot(...)");
        setFinderLiveLotteryBubbleRoot(relativeLayout3);
        TextView finderLiveMicHeartText = f0VarA.f379704g;
        o.f(finderLiveMicHeartText, "finderLiveMicHeartText");
        setFinderLiveMicHeartText(finderLiveMicHeartText);
        setFinderLiveMicTagText(f0VarA.f379707j.f379926b);
        setAnchorAudioCoverView(f0VarA.f379699b);
    }

    @Override // za2.l, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ FrameLayout getAnchorCriticalLayout() {
        return null;
    }

    @Override // za2.l, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ o92.a getBattleResultWidget() {
        return null;
    }

    @Override // za2.l, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ s1 getBattleTipsWidget() {
        return null;
    }

    @Override // za2.l, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ FrameLayout getCriticalGiftLayout() {
        return null;
    }

    @Override // za2.l, gb2.m, cb2.m
    public /* bridge */ /* synthetic */ ValueAnimator getGiftInAnimator() {
        return null;
    }

    @Override // za2.l, gb2.m, wa2.l0
    public m getMicGiftCallback() {
        return this;
    }

    @Override // wa2.i
    public String getTagString() {
        return "GrabCoverAnchorWidget";
    }
}
