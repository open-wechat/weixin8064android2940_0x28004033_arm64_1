package com.tencent.mm.plugin.finder.ui;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes.dex */
public final class d0 {
    public d0(kotlin.jvm.internal.i iVar) {
    }

    public final void a(MMActivity context, di5.l callback) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(callback, "callback");
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) context, 1, true);
        i1Var.q(context.getResources().getString(R.string.mah), 17, 0);
        i1Var.f198461i = new z(context);
        i1Var.f198469q = new b0(context, callback);
        i1Var.f198453d = new c0(callback);
        i1Var.u();
    }
}
