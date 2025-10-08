package com.tencent.mm.plugin.appbrand.page;

import android.content.Context;
import android.os.SystemClock;
import com.tencent.mm.ui.component.UIComponentActivity;
import wq4.n85;

/* loaded from: classes6.dex */
public final class je implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ke f81695d;

    /* renamed from: e */
    public final /* synthetic */ Context f81696e;

    public je(ke keVar, Context context) {
        this.f81695d = keVar;
        this.f81696e = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ke keVar = this.f81695d;
        com.tencent.mm.sdk.platformtools.m2.j(keVar.f81720a, "onDismiss#reportOnActionSheetHideIfNeed", null);
        keVar.getClass();
        Context context = this.f81696e;
        boolean z16 = context instanceof UIComponentActivity;
        String str = keVar.f81720a;
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.s(str, "getRecentForwardReportInfo, context: " + context, null);
        }
        n85 n85Var = (n85) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).da(context, 14, n85.class);
        if (n85Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s(str, "tryReport, recentForwardReportInfo is null", null);
        } else {
            n85Var.f405505i = 9;
            int i16 = keVar.f81722c;
            if (2 == i16 || 3 == i16) {
                n85Var.f405506m = String.valueOf(49);
                n85Var.f405507n = "33";
            }
            n85Var.f405510q = keVar.f81721b;
            n85Var.f405500d = keVar.f81722c;
            n85Var.f405508o = (int) (SystemClock.elapsedRealtime() - n85Var.f405511r);
            rp4.a.f347724a.a(context);
        }
        keVar.f81721b = "";
        keVar.f81722c = 1;
    }
}
