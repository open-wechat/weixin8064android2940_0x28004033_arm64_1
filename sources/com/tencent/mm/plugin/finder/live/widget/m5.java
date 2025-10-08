package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController;
import com.tencent.mm.ui.MMActivity;
import wq4.bk1;

/* loaded from: classes.dex */
public final class m5 extends zk2.r6 {

    /* renamed from: d, reason: collision with root package name */
    public final ViewGroup f112478d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.plugin.finder.live.plugin.i f112479e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f112480f;

    /* renamed from: g, reason: collision with root package name */
    public final View f112481g;

    /* renamed from: h, reason: collision with root package name */
    public final String f112482h;

    /* renamed from: i, reason: collision with root package name */
    public cc2.p8 f112483i;

    public m5(ViewGroup root, aj0.c statusMonitor, com.tencent.mm.plugin.finder.live.plugin.i basePlugin) {
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        kotlin.jvm.internal.o.g(basePlugin, "basePlugin");
        this.f112478d = root;
        this.f112479e = basePlugin;
        this.f112480f = true;
        this.f112481g = root.findViewById(R.id.jrm);
        this.f112482h = "anchorlive.bottom.tools";
        root.setOnClickListener(new k5(this));
        xc2.e eVar = xc2.e.f422337a;
        Object context = root.getContext();
        eVar.k(context instanceof androidx.lifecycle.y ? (androidx.lifecycle.y) context : null, "anchorlive.bottom.tools", new l5(this));
    }

    @Override // zk2.r6
    public View i() {
        return this.f112478d.findViewById(R.id.jrj);
    }

    @Override // zk2.r6
    public ImageView j() {
        View viewFindViewById = this.f112478d.findViewById(R.id.jrl);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return (ImageView) viewFindViewById;
    }

    public final void k(bk1 bk1Var) {
        cc2.e8 e8Var;
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa.j5((pp2.qa) mVarC, yc2.q1.f434298l1, ((yc2.h0) bv4.n0.c(yc2.h0.class)).Ia(yc2.p1.f434240f), null, null, null, null, false, 124, null);
        if (this.f112483i == null) {
            LiveRoomController liveRoomControllerT0 = this.f112479e.T0(y62.xu.class);
            Context context = this.f112478d.getContext();
            MMActivity mMActivity = context instanceof MMActivity ? (MMActivity) context : null;
            if (liveRoomControllerT0 != null && mMActivity != null) {
                this.f112483i = new cc2.p8((y62.xu) liveRoomControllerT0, mMActivity);
            }
            cc2.p8 p8Var = this.f112483i;
            if (p8Var != null) {
                dc2.a aVar = new dc2.a(p8Var, null);
                cc2.e8 e8Var2 = p8Var.f22525f;
                if (e8Var2 != null) {
                    cc2.p8 p8Var2 = e8Var2.f22221v;
                    p8Var2.f22529h = aVar;
                    e8Var2.b(new cc2.a7(p8Var2, 0));
                    e8Var2.b(new cc2.i2(p8Var2, 0));
                    e8Var2.b(new cc2.p2(p8Var2, 0));
                    e8Var2.b(new cc2.u0(p8Var2, 0));
                    e8Var2.b(new cc2.j2(p8Var2, 0));
                    e8Var2.c(new cc2.o(p8Var2, 0, p8Var2.Y, 12));
                    e8Var2.c(new cc2.o(p8Var2, 0, p8Var2.Z, 5));
                    e8Var2.c(new cc2.o(p8Var2, 0, p8Var2.f22516a0, 21));
                    e8Var2.c(new cc2.o(p8Var2, 0, p8Var2.f22518b0, 18));
                    e8Var2.c(new cc2.o(p8Var2, 0, p8Var2.f22520c0, 11));
                    e8Var2.c(new cc2.o(p8Var2, 0, p8Var2.f22522d0, 16));
                    e8Var2.c(new cc2.o(p8Var2, 0, p8Var2.f22524e0, 6));
                    e8Var2.c(new cc2.o(p8Var2, 0, p8Var2.f22526f0, 8));
                    e8Var2.c(new cc2.g2(p8Var2, 0));
                    e8Var2.c(new cc2.e1(p8Var2, 0));
                    e8Var2.c(new cc2.o0(p8Var2, 0));
                    e8Var2.c(new cc2.d4(p8Var2, 0));
                    e8Var2.c(new cc2.k0(p8Var2, 0));
                    e8Var2.c(new cc2.g4(p8Var2, 0));
                    e8Var2.c(new cc2.b0(p8Var2, 0));
                    e8Var2.c(new cc2.v3(p8Var2, 0));
                    e8Var2.c(new cc2.v2(p8Var2, 0));
                    e8Var2.c(new cc2.f1(p8Var2, 0));
                    e8Var2.c(new cc2.l2(p8Var2, 0));
                    e8Var2.c(new cc2.q1(p8Var2, 0));
                    e8Var2.c(new cc2.z(p8Var2, 0));
                    e8Var2.c(new cc2.t1(p8Var2, 0));
                    e8Var2.c(new cc2.n0(p8Var2, 0));
                    aVar.b();
                    aVar.n();
                }
            }
        }
        cc2.p8 p8Var3 = this.f112483i;
        if (p8Var3 != null) {
            p8Var3.f22531i = bk1Var;
        }
        if (p8Var3 != null && (e8Var = p8Var3.f22525f) != null) {
            e8Var.e();
        }
        xc2.e.b(xc2.e.f422337a, this.f112482h, false, false, 6, null);
    }
}
