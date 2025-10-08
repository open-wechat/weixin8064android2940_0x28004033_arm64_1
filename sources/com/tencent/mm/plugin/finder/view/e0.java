package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import com.tencent.mm.R;
import wq4.k92;
import wq4.ns0;

/* loaded from: classes2.dex */
public final class e0 implements pp2.xa {

    /* renamed from: d */
    public final /* synthetic */ h0 f124095d;

    public e0(h0 h0Var) {
        this.f124095d = h0Var;
    }

    @Override // pp2.xa
    public void i5(Object obj, ns0 ret) {
        k92 req = (k92) obj;
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(ret, "ret");
        int integer = ret.getInteger(1);
        h0 h0Var = this.f124095d;
        if (integer == 0) {
            h0Var.f124288f.f355659d.D0().setBlacklist_flag(0);
            com.tencent.mm.sdk.platformtools.m2.j("CommentMenuItemSelectListener", "comment black list succ", null);
            int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            Context context = h0Var.f124286d;
            com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
            b4Var.b(R.raw.icons_filled_check_mark);
            b4Var.f198353c = context.getString(R.string.f1s);
            b4Var.c();
            return;
        }
        h0Var.f124288f.f355659d.D0().setBlacklist_flag(1);
        com.tencent.mm.sdk.platformtools.m2.j("CommentMenuItemSelectListener", "comment black list failed:" + ret.getInteger(1), null);
        int i17 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
        Context context2 = h0Var.f124286d;
        com.tencent.mm.ui.widget.dialog.b4 b4Var2 = new com.tencent.mm.ui.widget.dialog.b4(context2);
        b4Var2.b(R.raw.icons_filled_check_mark);
        b4Var2.f198353c = context2.getString(R.string.f1t);
        b4Var2.c();
    }
}
