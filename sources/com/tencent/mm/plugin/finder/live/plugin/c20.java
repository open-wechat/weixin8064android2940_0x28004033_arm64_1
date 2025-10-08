package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import wq4.it3;

/* loaded from: classes.dex */
public final class c20 {
    public c20(kotlin.jvm.internal.i iVar) {
    }

    public final void a(Context context, qd2.b0 data) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(data, "data");
        int i16 = data.f335570w;
        if (i16 == 15) {
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            FinderJumpInfo info = data.f335569v;
            it3 it3Var = new it3();
            it3Var.set(4, Float.valueOf(0.65f));
            kotlin.jvm.internal.o.g(info, "info");
            y42.t2 t2Var = y42.t2.f429717a;
            y42.l0 l0Var = new y42.l0(info);
            l0Var.f429611c = it3Var;
            y42.t2.g(t2Var, context, l0Var, 0, null, 8, null);
            return;
        }
        if (i16 == 18) {
            ah0.v.V(new b20(context, data));
            return;
        }
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        FinderJumpInfo info2 = data.f335569v;
        kotlin.jvm.internal.o.g(info2, "info");
        y42.t2 t2Var2 = y42.t2.f429717a;
        y42.l0 l0Var2 = new y42.l0(info2);
        l0Var2.f429624n = 0;
        y42.t2.g(t2Var2, context, l0Var2, 0, null, 8, null);
    }
}
