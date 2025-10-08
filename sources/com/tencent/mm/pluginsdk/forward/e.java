package com.tencent.mm.pluginsdk.forward;

import android.content.Context;
import android.os.SystemClock;
import bv4.n0;
import com.tencent.mm.ui.widget.dialog.a1;
import wq4.n85;

/* loaded from: classes6.dex */
public final class e implements a1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f178487a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m f178488b;

    public e(Context context, m mVar) {
        this.f178487a = context;
        this.f178488b = mVar;
    }

    public final void a() {
        n85 n85Var = (n85) ((y80.e) ((z80.e) n0.c(z80.e.class))).da(this.f178487a, 14, n85.class);
        if (n85Var != null) {
            n85Var.f405509p = this.f178488b.f178515p;
            n85Var.f405511r = SystemClock.elapsedRealtime();
            n85Var.f405502f = null;
            n85Var.f405501e = 0;
            n85Var.f405503g = 0;
            n85Var.f405504h = 0;
            n85Var.f405510q = null;
            n85Var.f405508o = 0;
            n85Var.f405500d = 0;
        }
    }
}
