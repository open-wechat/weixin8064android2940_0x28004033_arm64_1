package com.tencent.mm.plugin.finder.view;

import android.view.View;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.ui.MMFragmentActivity;

/* loaded from: classes2.dex */
public final class q4 {
    public q4(kotlin.jvm.internal.i iVar) {
    }

    public static s4 a(q4 q4Var, long j16, int i16, MMFragmentActivity context, int i17, int i18, boolean z16, int i19, Object obj) {
        if ((i19 & 32) != 0) {
            z16 = false;
        }
        q4Var.getClass();
        kotlin.jvm.internal.o.g(context, "context");
        s4 s4Var = new s4(i17, z16, null, 4, null);
        s4Var.f124986g = j16;
        s4Var.f124987h = i16;
        s4Var.f124981b = context;
        s4Var.f124980a = null;
        s4Var.f124985f = true;
        return s4Var;
    }

    public final s4 b(MMFragmentActivity context, View parent, int i16, boolean z16, int i17) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(parent, "parent");
        context.getWindow().setSoftInputMode(50);
        s4 s4Var = new s4(i16, z16, null, 4, null);
        s4Var.f124981b = context;
        if (((Number) a20.f118939a.m().p()).intValue() == 1) {
            s4Var.f124980a = null;
        } else {
            s4Var.f124980a = v4.a(FinderCommentDrawer.V, context, parent, null, z16, false, i17, 4, null);
        }
        return s4Var;
    }
}
