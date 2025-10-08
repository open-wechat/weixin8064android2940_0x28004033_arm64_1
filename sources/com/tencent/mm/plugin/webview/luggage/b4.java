package com.tencent.mm.plugin.webview.luggage;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.plugin.handoff.model.HandOffURL;
import com.tencent.mm.plugin.webview.luggage.jsapi.t5;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.SwipeBackLayout;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes6.dex */
public abstract class b4 extends zc.w {

    /* renamed from: k, reason: collision with root package name */
    public final com.tencent.mm.plugin.webview.modeltools.h f172117k;

    public b4(Activity activity) {
        LinkedList linkedList;
        super(activity);
        this.f443456a = nj4.n.class;
        zc.f fVar = this.f443460e;
        synchronized (t5.class) {
            t5.f172435a = new LinkedList();
            t5.b();
            linkedList = t5.f172435a;
        }
        fVar.getClass();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            fVar.f443394a.add((Class) it.next());
        }
        this.f172117k = new com.tencent.mm.plugin.webview.modeltools.h();
        ue.h hVar = ((zc.u) this.f443465j).f443449a.f443461f;
        hVar.f372524c.add(new a4(this, activity));
    }

    @Override // zc.w
    public void d() {
        e0 e0Var = (e0) b();
        e0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuggageMMWebPage", "onAddInContainer", null);
        String string = e0Var.f443453n.getString("float_ball_key");
        boolean zK0 = x8.K0(string);
        x3 x3Var = e0Var.E;
        x2 x2Var = e0Var.D;
        if (zK0) {
            x2Var.x(5, com.tencent.mm.sdk.platformtools.z2.a(String.format("web-%s", e0Var.s())));
            x3Var.y(5, com.tencent.mm.plugin.multitask.s0.d(((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).l(e0Var.s())));
        } else {
            x2Var.x(5, string);
            x3Var.y(5, string);
        }
        x2Var.e2("rawUrl", e0Var.s());
        x2Var.w2(e0Var.s());
        if (x8.K0(e0Var.t())) {
            x2Var.b2(e0Var.s());
        }
        e0Var.Y = true;
        if (e0Var.X) {
            x2Var.E1();
            x3Var.z();
        }
        String strS = e0Var.s();
        if (strS == null) {
            strS = "";
        }
        String strS2 = e0Var.s();
        if (strS2 == null) {
            strS2 = "";
        }
        e0Var.F = new HandOffURL(strS, strS2, "");
        ((mx2.i) bv4.n0.c(mx2.i.class)).Ga(e0Var.F);
        e0Var.l();
        k();
    }

    public final void k() {
        SwipeBackLayout swipeBackLayout;
        Context context = this.f443457b;
        if (!(context instanceof MMActivity) || (swipeBackLayout = ((MMActivity) context).getSwipeBackLayout()) == null) {
            return;
        }
        if (((zc.u) this.f443465j).f443449a.f443459d.size() <= 1) {
            swipeBackLayout.setEnableGesture(true);
        } else {
            swipeBackLayout.setEnableGesture(false);
        }
    }
}
