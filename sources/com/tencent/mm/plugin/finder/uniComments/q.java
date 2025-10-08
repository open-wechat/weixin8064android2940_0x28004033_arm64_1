package com.tencent.mm.plugin.finder.uniComments;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import com.tencent.mm.R;
import tw4.u7;

/* loaded from: classes2.dex */
public final class q implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o0 f122585d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ fm2.d f122586e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f122587f;

    public q(o0 o0Var, fm2.d dVar, Context context) {
        this.f122585d = o0Var;
        this.f122586e = dVar;
        this.f122587f = context;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        oh5.f0 f0Var;
        o0 o0Var = this.f122585d;
        Dialog dialog = o0Var.F;
        if (dialog != null) {
            dialog.show();
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        Context context = this.f122587f;
        if (f0Var == null) {
            o0Var.F = tw4.e1.P(context, context.getString(R.string.f46545yv), context.getString(R.string.f46576zq), true, false, k.f122502d);
        }
        fm2.d dVar = this.f122586e;
        p pVar = new p(o0Var, dVar, context);
        m mVar = new m(o0Var, dVar, pVar, new n(o0Var, context));
        fm2.a aVar = dVar.f231773d;
        int i17 = aVar.field_state;
        boolean z16 = true;
        if (((i17 == 1 || i17 == -1) ? false : true) || aVar.field_localCommentId == 0) {
            mVar.invoke();
            return;
        }
        am2.c cVar = am2.c.f4440c;
        cVar.getClass();
        am2.d dVar2 = new am2.d(aVar, aVar.M);
        pj0.o oVar = cVar.f4441a;
        oVar.getClass();
        ah0.v.V(new pj0.l(oVar, dVar2));
        if (oVar.e(new am2.d(aVar, aVar.M))) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusActionManager", "removeWhenNotDoingNetScene " + aVar + " is running", null);
            z16 = false;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusActionManager", "removeWhenNotDoingNetScene " + aVar, null);
            defpackage.t.f360018f.a().G0(aVar.field_localCommentId);
        }
        if (z16) {
            pVar.invoke();
            return;
        }
        Dialog dialog2 = o0Var.F;
        if (dialog2 != null) {
            dialog2.dismiss();
        }
        u7.makeText(context, R.string.eyg, 0).show();
    }
}
