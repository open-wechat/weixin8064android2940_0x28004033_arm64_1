package com.tencent.mm.plugin.game.ui.message;

import android.database.Cursor;
import com.tencent.mm.plugin.game.p1;
import java.util.LinkedList;
import vt2.s1;

/* loaded from: classes9.dex */
public class w implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InteractiveMsgMRecycleView f133198d;

    public w(InteractiveMsgMRecycleView interactiveMsgMRecycleView) {
        this.f133198d = interactiveMsgMRecycleView;
    }

    @Override // java.lang.Runnable
    public void run() {
        f0 f0Var = this.f133198d.f133053a2;
        f0Var.getClass();
        f0Var.f133100d = ((p1) ((s1) bv4.n0.c(s1.class))).ga().X1(1);
        Cursor cursorG1 = ((p1) ((s1) bv4.n0.c(s1.class))).ga().G1(1, 0, Math.max(this.f133198d.f133053a2.getItemCount() + this.f133198d.f133053a2.f133100d, 15));
        f0 f0Var2 = this.f133198d.f133053a2;
        f0Var2.getClass();
        if (cursorG1 != null) {
            LinkedList linkedList = new LinkedList();
            if (cursorG1.moveToFirst()) {
                do {
                    com.tencent.mm.plugin.game.model.e1 e1Var = new com.tencent.mm.plugin.game.model.e1();
                    e1Var.convertFrom(cursorG1);
                    linkedList.add(e1Var);
                } while (cursorG1.moveToNext());
            }
            ((rd5.t0) rd5.t0.f344539d).B(new d0(f0Var2, linkedList));
        }
        if (cursorG1 == null || cursorG1.getCount() == 0) {
            this.f133198d.getClass();
        } else {
            cursorG1.close();
        }
    }
}
