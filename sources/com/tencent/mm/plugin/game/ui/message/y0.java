package com.tencent.mm.plugin.game.ui.message;

import android.content.Context;
import android.database.Cursor;
import com.tencent.mm.plugin.game.p1;
import vt2.s1;

/* loaded from: classes9.dex */
public class y0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Context f133208d;

    /* renamed from: e */
    public final /* synthetic */ c1 f133209e;

    public y0(c1 c1Var, Context context) {
        this.f133209e = c1Var;
        this.f133208d = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        int iX1 = ((p1) ((s1) bv4.n0.c(s1.class))).ga().X1(2);
        Cursor cursorV1 = ((p1) ((s1) bv4.n0.c(s1.class))).ga().v1(2);
        ((rd5.t0) rd5.t0.f344539d).B(new x0(this, cursorV1, iX1));
    }
}
