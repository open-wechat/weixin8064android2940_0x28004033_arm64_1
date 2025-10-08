package com.tencent.mm.ui.chatting.component;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public final class n implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ String f187799d;

    /* renamed from: e */
    public final /* synthetic */ kotlin.jvm.internal.h0 f187800e;

    /* renamed from: f */
    public final /* synthetic */ o f187801f;

    public n(int i16, String str, kotlin.jvm.internal.h0 h0Var, o oVar) {
        this.f187799d = str;
        this.f187800e = h0Var;
        this.f187801f = oVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 1) {
            StringBuilder sb6 = new StringBuilder("framesetname:");
            String frameSetName = this.f187799d;
            sb6.append(frameSetName);
            sb6.append(", msg id:");
            kotlin.jvm.internal.h0 h0Var = this.f187800e;
            com.tencent.mm.storage.i8 i8Var = (com.tencent.mm.storage.i8) h0Var.f292782d;
            sb6.append(i8Var != null ? Long.valueOf(i8Var.getMsgId()) : null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsgWxGameDynamicCardComponent", sb6.toString(), null);
            Object obj = h0Var.f292782d;
            o oVar = this.f187801f;
            if (obj != null) {
                nt0.g9.f(((com.tencent.mm.storage.i8) obj).getMsgId(), ((com.tencent.mm.storage.i8) h0Var.f292782d).V0());
                oVar.f187863f.remove(frameSetName);
                nm4.r rVar = (nm4.r) ((nm4.i) bv4.n0.c(nm4.i.class));
                rVar.getClass();
                kotlin.jvm.internal.o.g(frameSetName, "frameSetName");
                qk0.c cVarGa = rVar.ga();
                bv4.m mVarC = bv4.n0.c(ok0.t.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                ok0.t.l6((ok0.t) mVarC, cVarGa, null, frameSetName, 2, null);
            }
            if (oVar.f186947d.z()) {
                oVar.f186947d.H(true);
            }
        }
    }
}
