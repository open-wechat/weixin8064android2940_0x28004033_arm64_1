package com.tencent.mm.plugin.finder.live.plugin;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import c75.r;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import wq4.rk1;
import y62.h4;

/* loaded from: classes.dex */
public final class u3 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t4 f108492d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f108493e;

    public u3(t4 t4Var, ViewGroup viewGroup) {
        this.f108492d = t4Var;
        this.f108493e = viewGroup;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        y62.n4 n4Var;
        kotlin.jvm.internal.o.g(animation, "animation");
        t4 t4Var = this.f108492d;
        t4.t1(t4Var, false);
        y62.u4 u4Var = (y62.u4) t4Var.T0(y62.u4.class);
        if (u4Var != null) {
            Context context = this.f108493e.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            t3 t3Var = new t3(t4Var);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            y62.e4 e4Var = (y62.e4) u4Var.controller(y62.e4.class);
            linkedHashMap.put("switch_type", Integer.valueOf((e4Var == null || !e4Var.f430513n) ? 0 : 1));
            ((yc2.h0) bv4.n0.c(yc2.h0.class)).Nc("live_anchor_gesture_features_switch", "view_exp", linkedHashMap);
            com.tencent.mm.ui.widget.dialog.v1 v1Var = new com.tencent.mm.ui.widget.dialog.v1(context);
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
            View view = v1Var.f198618f;
            kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type android.view.ViewGroup");
            v1Var.B.addView(layoutInflaterFrom.inflate(R.layout.alw, (ViewGroup) view, false), 0, new FrameLayout.LayoutParams(-1, -1));
            v1Var.a();
            View view2 = v1Var.f198618f;
            view2.setPadding(view2.getPaddingLeft(), v1Var.f198618f.getPaddingTop(), v1Var.f198618f.getPaddingRight(), v1Var.f198618f.getPaddingBottom() + t4Var.f108365t1);
            v1Var.f198628s = new y62.o4(t3Var, u4Var);
            v1Var.f198618f.findViewById(R.id.f40426bz2).setOnClickListener(new y62.p4(v1Var));
            h82.a0 a0Var = h82.a0.f259810a;
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(h82.a0.f259812c);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.GestureEffectAnchorSettingController", "gestureInfoList size:" + arrayList.size(), null);
            View rootView = v1Var.f198618f;
            kotlin.jvm.internal.o.f(rootView, "rootView");
            y62.n4 n4Var2 = new y62.n4(u4Var, rootView, arrayList);
            u4Var.f431881m = n4Var2;
            View view3 = n4Var2.f431310c;
            if (view3 != null) {
                view3.setOnClickListener(new y62.q4(v1Var));
            }
            WxRecyclerView wxRecyclerView = (WxRecyclerView) v1Var.f198618f.findViewById(R.id.d_0);
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList(ph5.d0.q(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList3.add(new y62.j4((rk1) it.next()));
            }
            arrayList2.addAll(arrayList3);
            wxRecyclerView.setAdapter(new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.finder.live.controller.GestureEffectAnchorSettingController$showSettingPanel$1$adapter$1
                @Override // c75.s
                public r getItemConvert(int type) {
                    return new h4();
                }
            }, arrayList2, false));
            wxRecyclerView.setLayoutManager(new GridLayoutManager(context, Math.max(Integer.min(arrayList2.size(), 3), 1)));
            MMSwitchBtn mMSwitchBtn = (MMSwitchBtn) v1Var.f198618f.findViewById(R.id.ntc);
            mMSwitchBtn.setCheck(y62.u4.f431880n.c(u4Var.getStore().getLiveRoomData()));
            Iterator it5 = arrayList2.iterator();
            while (it5.hasNext()) {
                ((y62.j4) it5.next()).f430962e = mMSwitchBtn.f197967x;
            }
            if (mMSwitchBtn.f197967x && (n4Var = u4Var.f431881m) != null) {
                n4Var.b();
            }
            mMSwitchBtn.setSwitchListener(new y62.s4(u4Var, mMSwitchBtn, context, arrayList2, wxRecyclerView));
            v1Var.q();
        }
    }
}
