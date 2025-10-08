package w92;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import ba2.s1;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.widget.RoundCornerRelativeLayout;
import java.util.ArrayList;
import md2.k4;
import v72.j0;
import wa2.m0;
import wa2.n0;
import wa2.o0;

/* loaded from: classes14.dex */
public final class h extends gb2.m implements View.OnClickListener {

    /* renamed from: t */
    public final j0 f389930t;

    /* renamed from: u */
    public int f389931u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Context context, m0 pluginAbility, o0 service) {
        super(context, pluginAbility, service, 4);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(pluginAbility, "pluginAbility");
        kotlin.jvm.internal.o.g(service, "service");
        j0 j0VarA = j0.a(ad.b(context), this, false);
        this.f389930t = j0VarA;
        RoundCornerRelativeLayout roundCornerRelativeLayout = j0VarA.f379772b.f379686a;
        kotlin.jvm.internal.o.f(roundCornerRelativeLayout, "getRoot(...)");
        ConstraintLayout constraintLayout = j0VarA.f379771a;
        addView(constraintLayout);
        if (pluginAbility.K() == n0.f390170d) {
            constraintLayout.setOnClickListener(this);
        }
        roundCornerRelativeLayout.setVisibility(4);
    }

    @Override // wa2.l0
    public void g() {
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

    /* JADX WARN: Removed duplicated region for block: B:30:0x005c  */
    @Override // gb2.m, wa2.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void l(be2.a r4, l92.a r5) {
        /*
            r3 = this;
            java.lang.String r0 = "widgetMode"
            kotlin.jvm.internal.o.g(r4, r0)
            java.lang.String r0 = "data"
            kotlin.jvm.internal.o.g(r5, r0)
            super.l(r4, r5)
            l92.h r4 = r5.f296807b
            int r4 = r4.f296835e
            r3.f389931u = r4
            v72.j0 r4 = r3.f389930t
            android.widget.TextView r5 = r4.f379775e
            md2.k4 r0 = md2.k4.f304092a
            boolean r1 = r0.B1()
            if (r1 == 0) goto L2f
            android.content.Context r1 = r3.getContext()
            android.content.res.Resources r1 = r1.getResources()
            r2 = 2131764288(0x7f102440, float:1.9159705E38)
            java.lang.String r1 = r1.getString(r2)
            goto L3e
        L2f:
            android.content.Context r1 = r3.getContext()
            android.content.res.Resources r1 = r1.getResources()
            r2 = 2131763647(0x7f1021bf, float:1.9158405E38)
            java.lang.String r1 = r1.getString(r2)
        L3e:
            r5.setText(r1)
            android.view.View r5 = r4.f379774d
            r1 = 2131232902(0x7f080886, float:1.8081926E38)
            r5.setBackgroundResource(r1)
            wa2.m0 r5 = r3.getPluginAbility()
            ei0.v0 r5 = r5.h()
            r1 = 0
            if (r5 == 0) goto L5c
            boolean r5 = r5.V()
            r2 = 1
            if (r5 != r2) goto L5c
            goto L5d
        L5c:
            r2 = r1
        L5d:
            if (r2 == 0) goto L74
            boolean r5 = r0.B1()
            if (r5 != 0) goto L74
            com.tencent.mm.ui.widget.imageview.WeImageView r5 = r4.f379773c
            r0 = 2131690890(0x7f0f058a, float:1.9010836E38)
            r5.setImageResource(r0)
            android.widget.TextView r4 = r4.f379775e
            r5 = 4
            r4.setVisibility(r5)
            goto L81
        L74:
            com.tencent.mm.ui.widget.imageview.WeImageView r5 = r4.f379773c
            r0 = 2131691078(0x7f0f0646, float:1.9011218E38)
            r5.setImageResource(r0)
            android.widget.TextView r4 = r4.f379775e
            r4.setVisibility(r1)
        L81:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: w92.h.l(be2.a, l92.a):void");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        o0 service;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/mic/ktv/widget/FinderLiveKTVRoomGrabWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int id6 = this.f389930t.f379771a.getId();
        if (numValueOf != null && numValueOf.intValue() == id6) {
            if (k4.f304092a.A1()) {
                l92.a bindMicData = getBindMicData();
                if (bindMicData != null && (service = getService()) != null) {
                    service.f(bindMicData);
                }
            } else {
                o0 service2 = getService();
                if (service2 != null) {
                    service2.R(this.f389931u);
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/ktv/widget/FinderLiveKTVRoomGrabWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
