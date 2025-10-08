package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.content.DialogInterface;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;

/* loaded from: classes.dex */
public final class w10 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ Context f108788d;

    /* renamed from: e */
    public final /* synthetic */ qd2.b0 f108789e;

    public w10(Context context, qd2.b0 b0Var) {
        this.f108788d = context;
        this.f108789e = b0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        FinderJumpInfo info = this.f108789e.f335569v;
        Context context = this.f108788d;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(info, "info");
        y42.t2 t2Var = y42.t2.f429717a;
        y42.l0 l0Var = new y42.l0(info);
        l0Var.f429624n = 0;
        y42.t2.g(t2Var, context, l0Var, 0, null, 8, null);
    }
}
