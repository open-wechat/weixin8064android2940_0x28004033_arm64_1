package com.tencent.mm.plugin.finder.uniComments;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class t2 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q3 f122636d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ fm2.i f122637e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f122638f;

    public t2(q3 q3Var, fm2.i iVar, Context context) {
        this.f122636d = q3Var;
        this.f122637e = iVar;
        this.f122638f = context;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        oh5.f0 f0Var;
        q3 q3Var = this.f122636d;
        Dialog dialog = q3Var.D;
        if (dialog != null) {
            dialog.show();
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        Context context = this.f122638f;
        if (f0Var == null) {
            q3Var.D = tw4.e1.P(context, context.getString(R.string.f46545yv), context.getString(R.string.f46576zq), true, false, n2.f122543d);
        }
        fm2.i iVar = this.f122637e;
        p2 p2Var = new p2(q3Var, iVar, new s2(q3Var, iVar, context), new q2(q3Var, context));
        fm2.c cVar = iVar.f231789d;
        int i17 = cVar.field_state;
        if (((i17 == 1 || i17 == -1) ? false : true) || cVar.field_localCommentId == 0) {
            p2Var.invoke();
        }
    }
}
