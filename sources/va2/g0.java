package va2;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import ba2.s1;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import wa2.m0;
import wa2.o0;

/* loaded from: classes14.dex */
public final class g0 extends gb2.m {

    /* renamed from: t */
    public final v72.b0 f380574t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(Context context, m0 pluginAbility, o0 service) {
        super(context, pluginAbility, service, 4);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(pluginAbility, "pluginAbility");
        kotlin.jvm.internal.o.g(service, "service");
        v72.b0 b0VarA = v72.b0.a(ad.b(context), this, false);
        this.f380574t = b0VarA;
        addView(b0VarA.f379646a);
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
        return "GrabRequestWidget";
    }

    @Override // gb2.m, wa2.l0
    public /* bridge */ /* synthetic */ ViewGroup getVoteBubbleRootView() {
        return null;
    }

    @Override // gb2.m, wa2.i
    public void l(be2.a widgetMode, l92.a data) {
        kotlin.jvm.internal.o.g(widgetMode, "widgetMode");
        kotlin.jvm.internal.o.g(data, "data");
        super.l(widgetMode, data);
        v72.b0 b0Var = this.f380574t;
        b0Var.f379650e.setVisibility(4);
        b0Var.f379647b.f379686a.setVisibility(4);
        b0Var.f379648c.s(R.raw.icons_filled_me, R.color.aej);
        b0Var.f379649d.setBackgroundResource(R.drawable.z3);
    }
}
