package gb2;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import ba2.s1;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import java.util.ArrayList;
import md2.k4;
import v72.g0;
import wa2.m0;
import wa2.o0;

/* loaded from: classes3.dex */
public final class x extends m implements View.OnClickListener {

    /* renamed from: t, reason: collision with root package name */
    public int f237129t;

    /* renamed from: u, reason: collision with root package name */
    public final g0 f237130u;

    /* renamed from: v, reason: collision with root package name */
    public final TextView f237131v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(Context context, m0 pluginAbility, o0 service) {
        super(context, pluginAbility, service, 4);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(pluginAbility, "pluginAbility");
        kotlin.jvm.internal.o.g(service, "service");
        g0 g0VarA = g0.a(ad.b(context), this, false);
        this.f237130u = g0VarA;
        TextView tagTextView = g0VarA.f379721b.f379926b;
        kotlin.jvm.internal.o.f(tagTextView, "tagTextView");
        this.f237131v = tagTextView;
        ConstraintLayout constraintLayout = g0VarA.f379720a;
        addView(constraintLayout);
        constraintLayout.setOnClickListener(this);
    }

    @Override // wa2.l0
    public void g() {
        s(this.f237131v);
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
        this.f237129t = data.f296807b.f296835e;
        this.f237130u.f379723d.setText(getContext().getResources().getString(R.string.dw8));
        s(this.f237131v);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        o0 service;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/mic/widget/normal/FinderLiveMicNormalGrabRequestWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int id6 = this.f237130u.f379720a.getId();
        if (numValueOf != null && numValueOf.intValue() == id6) {
            if (k4.f304092a.A1()) {
                l92.a bindMicData = getBindMicData();
                if (bindMicData != null && (service = getService()) != null) {
                    service.f(bindMicData);
                }
            } else {
                o0 service2 = getService();
                if (service2 != null) {
                    service2.R(this.f237129t);
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/widget/normal/FinderLiveMicNormalGrabRequestWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
