package com.tencent.mm.plugin.game.ui.message;

import android.content.Context;
import android.database.Cursor;
import com.tencent.mm.plugin.game.p1;
import vt2.s1;

/* loaded from: classes9.dex */
public class y implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Context f133206d;

    /* renamed from: e */
    public final /* synthetic */ InteractiveMsgMRecycleView f133207e;

    public y(InteractiveMsgMRecycleView interactiveMsgMRecycleView, Context context) {
        this.f133207e = interactiveMsgMRecycleView;
        this.f133206d = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        int iX1 = ((p1) ((s1) bv4.n0.c(s1.class))).ga().X1(1);
        Cursor cursorG1 = ((p1) ((s1) bv4.n0.c(s1.class))).ga().G1(1, 0, 15);
        ((rd5.t0) rd5.t0.f344539d).B(new x(this, cursorG1, iX1));
    }
}
