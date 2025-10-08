package com.tencent.mm.plugin.game.ui.message;

import android.database.Cursor;
import com.tencent.mm.plugin.game.p1;
import vt2.s1;

/* loaded from: classes9.dex */
public class w0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1 f133199d;

    public w0(c1 c1Var) {
        this.f133199d = c1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        b1 b1Var = this.f133199d.W1;
        b1Var.getClass();
        b1Var.f133084h = ((p1) ((s1) bv4.n0.c(s1.class))).ga().X1(2);
        Cursor cursorV1 = ((p1) ((s1) bv4.n0.c(s1.class))).ga().v1(2);
        ((rd5.t0) rd5.t0.f344539d).B(new v0(this, cursorV1));
    }
}
