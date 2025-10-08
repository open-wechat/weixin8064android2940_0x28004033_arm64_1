package com.tencent.mm.plugin.game.ui.message;

import android.database.Cursor;
import com.tencent.mm.plugin.game.p1;
import vt2.s1;

/* loaded from: classes9.dex */
public class p0 implements i1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t0 f133168a;

    public p0(t0 t0Var) {
        this.f133168a = t0Var;
    }

    @Override // com.tencent.mm.plugin.game.ui.message.i1
    public void a() {
        s sVar;
        t0 t0Var = this.f133168a;
        r0 r0Var = t0Var.W1;
        if (r0Var == null) {
            return;
        }
        r0Var.f133176h = ((p1) ((s1) bv4.n0.c(s1.class))).ga().X1(1);
        Cursor cursorV1 = ((p1) ((s1) bv4.n0.c(s1.class))).ga().v1(1);
        t0Var.W1.v(cursorV1);
        if ((cursorV1 == null || cursorV1.getCount() == 0) && (sVar = t0Var.Z1) != null) {
            sVar.a();
        }
    }
}
