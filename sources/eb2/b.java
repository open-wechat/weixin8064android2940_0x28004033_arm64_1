package eb2;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import ba2.s1;
import com.tencent.mm.plugin.finder.live.view.FinderFixedTextView;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.MMPAGView;
import kotlin.jvm.internal.o;
import wa2.m0;
import wa2.o0;
import za2.m;

/* loaded from: classes14.dex */
public final class b extends m {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context, m0 pluginAbility, o0 service) {
        super(context, pluginAbility, service);
        o.g(context, "context");
        o.g(pluginAbility, "pluginAbility");
        o.g(service, "service");
    }

    @Override // za2.m
    public void S() {
        v72.o oVarA = v72.o.a(ad.b(getContext()), this, false);
        MMPAGView finderLiveMicStateAudioWaveIcon = oVarA.f379906l;
        o.f(finderLiveMicStateAudioWaveIcon, "finderLiveMicStateAudioWaveIcon");
        setFinderLiveMicStateAudioWaveIcon(finderLiveMicStateAudioWaveIcon);
        FrameLayout finderLiveMicMuteIcon = oVarA.f379899e;
        o.f(finderLiveMicMuteIcon, "finderLiveMicMuteIcon");
        setFinderLiveMicMuteIcon(finderLiveMicMuteIcon);
        WeImageView finderLiveMicMuteIconWe = oVarA.f379900f;
        o.f(finderLiveMicMuteIconWe, "finderLiveMicMuteIconWe");
        setFinderLiveMicMuteIconWe(finderLiveMicMuteIconWe);
        ConstraintLayout constraintLayout = oVarA.f379895a;
        o.f(constraintLayout, "getRoot(...)");
        setRoot(constraintLayout);
        ConstraintLayout constraintLayout2 = oVarA.f379901g.f379909a;
        o.f(constraintLayout2, "getRoot(...)");
        setFinderLiveMicNewNormalMicGiftItemLayout(constraintLayout2);
        ImageView finderLiveMicStateAudioAvatar = oVarA.f379903i;
        o.f(finderLiveMicStateAudioAvatar, "finderLiveMicStateAudioAvatar");
        setFinderLiveMicStateAudioAvatar(finderLiveMicStateAudioAvatar);
        FinderFixedTextView finderLiveMicStateAudioName = oVarA.f379905k;
        o.f(finderLiveMicStateAudioName, "finderLiveMicStateAudioName");
        setFinderLiveMicStateAudioName(finderLiveMicStateAudioName);
        ImageView finderLiveMicStateAudioBg = oVarA.f379904j;
        o.f(finderLiveMicStateAudioBg, "finderLiveMicStateAudioBg");
        setFinderLiveMicStateAudioBg(finderLiveMicStateAudioBg);
        TextView finderLiveMicHeartText = oVarA.f379898d;
        o.f(finderLiveMicHeartText, "finderLiveMicHeartText");
        setFinderLiveMicHeartText(finderLiveMicHeartText);
        TextView finderLiveMicUserLevel = oVarA.f379908n;
        o.f(finderLiveMicUserLevel, "finderLiveMicUserLevel");
        setFinderLiveMicUserLevel(finderLiveMicUserLevel);
        RelativeLayout relativeLayout = oVarA.f379897c.f379976a;
        o.f(relativeLayout, "getRoot(...)");
        setFinderLiveLuckyMoneyBubbleUiRoot(relativeLayout);
        setFinderLiveMicTagText(oVarA.f379907m.f379926b);
    }

    @Override // za2.m, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getAnchorAudioModeLayout() {
        return null;
    }

    @Override // za2.m, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ FrameLayout getAnchorCriticalLayout() {
        return null;
    }

    @Override // za2.m, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ o92.a getBattleResultWidget() {
        return null;
    }

    @Override // za2.m, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ s1 getBattleTipsWidget() {
        return null;
    }

    @Override // za2.m, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ FrameLayout getCriticalGiftLayout() {
        return null;
    }

    @Override // za2.m, gb2.m, cb2.m
    public /* bridge */ /* synthetic */ ValueAnimator getGiftInAnimator() {
        return null;
    }

    @Override // za2.m, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getLotteryBubbleRootView() {
        return null;
    }

    @Override // za2.m, gb2.m, wa2.l0
    public cb2.m getMicGiftCallback() {
        return this;
    }

    @Override // wa2.i
    public String getTagString() {
        return "GrabCoverAudioWidget";
    }

    @Override // za2.m, gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getVoteBubbleRootView() {
        return null;
    }
}
