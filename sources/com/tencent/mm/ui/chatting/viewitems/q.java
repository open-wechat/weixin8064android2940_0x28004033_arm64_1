package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import java.util.Map;
import wq4.jp1;
import wq4.s12;

/* loaded from: classes9.dex */
public final class q implements oq1.b {

    /* renamed from: a */
    public final /* synthetic */ s12 f192122a;

    /* renamed from: b */
    public final /* synthetic */ View f192123b;

    /* renamed from: c */
    public final /* synthetic */ long f192124c;

    public q(s12 s12Var, View view, long j16) {
        this.f192122a = s12Var;
        this.f192123b = view;
        this.f192124c = j16;
    }

    @Override // oq1.b
    public final void a(long j16, String str, Map map) {
        long j17;
        s12 s12Var = this.f192122a;
        if (s12Var.getInteger(13) == 1) {
            ((n40.n) ((o40.j) bv4.n0.c(o40.j.class))).getClass();
            yc2.s1 s1Var = yc2.s1.f434493e;
            j17 = 1;
        } else {
            ((n40.n) ((o40.j) bv4.n0.c(o40.j.class))).getClass();
            yc2.s1 s1Var2 = yc2.s1.f434493e;
            j17 = 2;
        }
        ux1.i iVar = ux1.o.f376758a;
        kotlin.jvm.internal.o.d(str);
        kotlin.jvm.internal.o.d(map);
        int i16 = (int) j17;
        if (iVar.c(j16, str, map, i16)) {
            return;
        }
        x xVar = z.f193157a;
        if (xVar.j(s12Var.getString(1), (jp1) s12Var.getCustom(24), this.f192123b, this.f192124c) || xVar.k(s12Var, (jp1) s12Var.getCustom(24))) {
            return;
        }
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ld(j16, str, iVar.h(map, i16), 26236, false);
    }
}
