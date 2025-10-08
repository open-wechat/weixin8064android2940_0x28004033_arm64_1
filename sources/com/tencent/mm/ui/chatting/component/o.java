package com.tencent.mm.ui.chatting.component;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.tencent.mm.R;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.HashMap;

@ym.c(exportInterface = hx4.d.class)
/* loaded from: classes7.dex */
public final class o extends a implements hx4.d, nm4.j {

    /* renamed from: e */
    public long f187862e = System.currentTimeMillis();

    /* renamed from: f */
    public final HashMap f187863f;

    /* renamed from: g */
    public boolean f187864g;

    /* renamed from: h */
    public View f187865h;

    /* renamed from: i */
    public boolean f187866i;

    /* renamed from: m */
    public final View.OnLayoutChangeListener f187867m;

    /* renamed from: n */
    public final oh5.g f187868n;

    public o() {
        new Handler(Looper.getMainLooper());
        this.f187863f = new HashMap();
        this.f187867m = new k(this);
        this.f187868n = oh5.h.a(l.f187693d);
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void C() {
        if (i0()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsgWxGameDynamicCardComponent", "onChattingEnterAnimEnd", null);
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, com.tencent.mm.ui.chatting.component.dd
    public void F() {
        super.F();
        if (i0()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsgWxGameDynamicCardComponent", "onComponentUnInstall, this:" + hashCode(), null);
            ((nm4.r) ((nm4.i) bv4.n0.c(nm4.i.class))).sa();
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void G() {
        if (i0()) {
            this.f187864g = false;
            this.f187866i = false;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsgWxGameDynamicCardComponent", "onChattingExitAnimEnd", null);
            ((nm4.r) ((nm4.i) bv4.n0.c(nm4.i.class))).Ca();
            ((nm4.r) ((nm4.i) bv4.n0.c(nm4.i.class))).sa();
            View view = this.f187865h;
            if (view != null) {
                view.removeOnLayoutChangeListener(this.f187867m);
            }
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, com.tencent.mm.ui.chatting.component.dd
    public void I(nx4.c cVar) {
        super.I(cVar);
        if (i0()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsgWxGameDynamicCardComponent", "onComponentInstall, this:" + hashCode(), null);
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void a() {
        if (i0()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsgWxGameDynamicCardComponent", "onChattingInit", null);
        }
    }

    @Override // ym.d
    public void f0(View view, int i16, int i17, int i18, int i19) {
        if (!i0() || System.currentTimeMillis() - this.f187862e < ((Number) ((oh5.n) this.f187868n).getValue()).longValue()) {
            return;
        }
        View view2 = this.f187865h;
        int height = view2 != null ? view2.getHeight() : -1;
        View view3 = this.f187865h;
        int i26 = view3 != null ? ah0.v.r(view3)[1] : -1;
        double dC = is4.a.c(this.f186947d.g(), height);
        double d16 = i26;
        qk0.c cVarGa = ((nm4.r) ((nm4.i) bv4.n0.c(nm4.i.class))).ga();
        bv4.m mVarC = bv4.n0.c(ok0.t.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pk0.c0 c0VarMa = ((uk0.m) ((ok0.t) mVarC)).ma(cVarGa, null);
        if (c0VarMa != null) {
            qk0.d dVar = c0VarMa.f327862x.f337748b;
            if (dVar == null) {
                com.tencent.mm.sdk.platformtools.m2.e(c0VarMa.f327863y, "removeFrameSetView rootConfig nil", null);
            } else {
                zs4.b.g(new pk0.z(c0VarMa, dVar, d16, dC));
            }
        }
        this.f187862e = System.currentTimeMillis();
    }

    @Override // ym.d
    public void g0(View view, int i16) {
        if (i0()) {
            if (i16 == 1 || i16 == 2) {
                this.f187866i = true;
            }
        }
    }

    public final boolean i0() {
        return this.f186947d.v().equals("gh_25d9ac85a4bc");
    }

    public void j0() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsgWxGameDynamicCardComponent", "markAllView update isForeGround:" + this.f187864g, null);
        k0();
        if (this.f187864g) {
            this.f186947d.h().a(hy4.m.ACTION_UPDATE, false, new Bundle());
        }
    }

    public final void k0() {
        Collection<com.tencent.mm.ui.chatting.viewitems.g0> collectionValues = this.f187863f.values();
        kotlin.jvm.internal.o.f(collectionValues, "<get-values>(...)");
        for (com.tencent.mm.ui.chatting.viewitems.g0 g0Var : collectionValues) {
            kotlin.jvm.internal.o.d(g0Var);
            l0(g0Var, true);
        }
    }

    public final void l0(com.tencent.mm.ui.chatting.viewitems.g0 holder, boolean z16) {
        kotlin.jvm.internal.o.g(holder, "holder");
        com.tencent.mm.storage.i8 currentMsgInfo = holder.getCurrentMsgInfo(this.f186947d);
        if (currentMsgInfo == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsgWxGameDynamicCardComponent", "holder msg is null", null);
            return;
        }
        com.tencent.mm.storage.d8 d8Var = currentMsgInfo.W1;
        kotlin.jvm.internal.o.e(d8Var, "null cannot be cast to non-null type com.tencent.mm.ui.chatting.viewitems.ChattingItemAppMsgWxGameDynamicCard.MsgExtInfoAppMsgWxGameDynamicCard");
        com.tencent.mm.ui.chatting.viewitems.zg zgVar = (com.tencent.mm.ui.chatting.viewitems.zg) d8Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsgWxGameDynamicCardComponent", "johnjh markViewUpdate msgid: " + currentMsgInfo.getMsgId() + ", msg extinfo oldrefresh:" + zgVar.f193194d + ", newrefresh:" + z16, null);
        zgVar.f193194d = z16;
        currentMsgInfo.W1 = zgVar;
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void w() {
        if (i0()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsgWxGameDynamicCardComponent", "onChattingResume, component:" + hashCode(), null);
            this.f187864g = true;
            ((nm4.r) ((nm4.i) bv4.n0.c(nm4.i.class))).getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MagicWxGameDynamicCardServiceFeatureService", "onEnterChattingRoom", null);
            nm4.r rVar = (nm4.r) ((nm4.i) bv4.n0.c(nm4.i.class));
            rVar.getClass();
            rVar.f312792h = new WeakReference(this);
            View viewC = this.f186947d.c(R.id.bp0);
            this.f187865h = viewC;
            if (viewC != null) {
                viewC.addOnLayoutChangeListener(this.f187867m);
            }
            k0();
            if (!((nm4.r) ((nm4.i) bv4.n0.c(nm4.i.class))).f312793i) {
                ((nm4.r) ((nm4.i) bv4.n0.c(nm4.i.class))).fa();
            }
            this.f186947d.h().a(hy4.m.ACTION_UPDATE, false, new Bundle());
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void x() {
        if (i0()) {
            this.f187864g = false;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsgWxGameDynamicCardComponent", "onChattingPause", null);
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void y() {
        if (i0()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsgWxGameDynamicCardComponent", "onChattingEnterAnimStart, component:" + hashCode(), null);
            ((nm4.r) ((nm4.i) bv4.n0.c(nm4.i.class))).getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MagicWxGameDynamicCardServiceFeatureService", "onEnterChattingRoom", null);
            nm4.r rVar = (nm4.r) ((nm4.i) bv4.n0.c(nm4.i.class));
            rVar.getClass();
            rVar.f312792h = new WeakReference(this);
            ((nm4.r) ((nm4.i) bv4.n0.c(nm4.i.class))).fa();
            this.f186947d.h().a(hy4.m.ACTION_UPDATE, false, new Bundle());
        }
    }
}
