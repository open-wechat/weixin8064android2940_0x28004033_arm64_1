package com.tencent.mm.plugin.finder.feed;

import android.app.Dialog;
import android.content.Context;
import com.tencent.mm.R;
import wq4.k92;
import wq4.ns0;

/* loaded from: classes2.dex */
public final class a3 implements pp2.xa {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b7 f100369d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Runnable f100370e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ sf2.y0 f100371f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f100372g;

    public a3(b7 b7Var, Runnable runnable, sf2.y0 y0Var, boolean z16) {
        this.f100369d = b7Var;
        this.f100370e = runnable;
        this.f100371f = y0Var;
        this.f100372g = z16;
    }

    @Override // pp2.xa
    public void i5(Object obj, ns0 ret) {
        k92 req = (k92) obj;
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(ret, "ret");
        b7 b7Var = this.f100369d;
        tn2.n nVar = b7Var.f100482o;
        if (nVar != null) {
            nVar.s().removeCallbacks(this.f100370e);
        }
        int integer = ret.getInteger(1);
        Context context = b7Var.f100473d;
        sf2.y0 y0Var = this.f100371f;
        if (integer != 0) {
            b7Var.f100507z1 = null;
            y0Var.f355659d.D0().setBlacklist_flag(0);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.MenuItemCreateListener", "comment black list failed:" + ret.getInteger(1), null);
            int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
            b4Var.b(R.raw.icons_filled_info);
            b4Var.f198353c = context.getString(R.string.e7h);
            b4Var.c();
            return;
        }
        y0Var.f355659d.D0().setBlacklist_flag(1);
        if (!this.f100372g) {
            Dialog dialog = b7Var.f100505y1;
            if (dialog != null) {
                dialog.dismiss();
            }
            int i17 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var2 = new com.tencent.mm.ui.widget.dialog.b4(context);
            b4Var2.b(R.raw.icons_filled_check_mark);
            b4Var2.f198353c = context.getString(R.string.e7g);
            b4Var2.c();
        }
        b7.k(b7Var, y0Var, false);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.MenuItemCreateListener", "comment black list succ", null);
    }
}
