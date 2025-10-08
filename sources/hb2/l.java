package hb2;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import ba2.s1;
import com.tencent.mm.ui.ad;
import java.util.ArrayList;
import md2.k4;
import v72.b1;
import wa2.m0;
import wa2.o0;

/* loaded from: classes3.dex */
public final class l extends gb2.m implements View.OnClickListener {

    /* renamed from: t, reason: collision with root package name */
    public int f260446t;

    /* renamed from: u, reason: collision with root package name */
    public final b1 f260447u;

    /* renamed from: v, reason: collision with root package name */
    public final TextView f260448v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(Context context, m0 pluginAbility, o0 service) {
        super(context, pluginAbility, service, 4);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(pluginAbility, "pluginAbility");
        kotlin.jvm.internal.o.g(service, "service");
        b1 b1VarA = b1.a(ad.b(context), this, false);
        this.f260447u = b1VarA;
        TextView tagTextView = b1VarA.f379652b.f379926b;
        kotlin.jvm.internal.o.f(tagTextView, "tagTextView");
        this.f260448v = tagTextView;
        ConstraintLayout constraintLayout = b1VarA.f379651a;
        addView(constraintLayout);
        constraintLayout.setOnClickListener(this);
    }

    @Override // wa2.l0
    public void g() {
        s(this.f260448v);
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
        this.f260446t = data.f296807b.f296835e;
        s(this.f260448v);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        o0 service;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/mic/widget/pk/FinderLiveVisitorSinglePkGrabWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int id6 = this.f260447u.f379651a.getId();
        if (numValueOf != null && numValueOf.intValue() == id6) {
            if (k4.f304092a.A1()) {
                l92.a bindMicData = getBindMicData();
                if (bindMicData != null && (service = getService()) != null) {
                    service.f(bindMicData);
                }
            } else {
                o0 service2 = getService();
                if (service2 != null) {
                    service2.R(this.f260446t);
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/widget/pk/FinderLiveVisitorSinglePkGrabWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
