package hb2;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import ba2.s1;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import java.util.ArrayList;
import md2.k4;
import ph5.n0;
import tw4.u7;
import v72.c1;
import wa2.m0;
import wa2.o0;
import xd2.p;

/* loaded from: classes3.dex */
public final class j extends gb2.m implements View.OnClickListener {

    /* renamed from: t, reason: collision with root package name */
    public int f260439t;

    /* renamed from: u, reason: collision with root package name */
    public final c1 f260440u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(Context context, m0 pluginAbility, o0 service) {
        super(context, pluginAbility, service, 4);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(pluginAbility, "pluginAbility");
        kotlin.jvm.internal.o.g(service, "service");
        c1 c1VarA = c1.a(ad.b(context), this, false);
        this.f260440u = c1VarA;
        ConstraintLayout constraintLayout = c1VarA.f379666a;
        addView(constraintLayout);
        constraintLayout.setOnClickListener(this);
    }

    @Override // gb2.m
    public void L() {
        this.f260440u.f379666a.setBackground(o() ? getContext().getResources().getDrawable(R.drawable.cq6) : getContext().getResources().getDrawable(R.drawable.cq5));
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
        this.f260439t = data.f296807b.f296835e;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        l92.a bindMicData;
        o0 service;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/mic/widget/pk/FinderLiveVisitorCrossRoomPkGrabWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int id6 = this.f260440u.f379666a.getId();
        if (numValueOf != null && numValueOf.intValue() == id6) {
            if (k4.f304092a.A1()) {
                if (o() && getPluginAbility().Y().n() && (bindMicData = getBindMicData()) != null && (service = getService()) != null) {
                    service.f(bindMicData);
                }
            } else if (o()) {
                o0 service2 = getService();
                if (service2 != null) {
                    service2.R(this.f260439t);
                }
            } else {
                p pVar = (p) n0.X(getPluginAbility().Y().g());
                if (pVar != null) {
                    u7.makeText(getContext(), getContext().getResources().getString(R.string.m8q, pVar.f422722d), 1).show();
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/widget/pk/FinderLiveVisitorCrossRoomPkGrabWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
