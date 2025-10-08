package com.tencent.mm.plugin.finder.activity.uic;

import com.tencent.mm.plugin.finder.feed.q2;
import wq4.sw0;

/* loaded from: classes2.dex */
public final class t1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ u1 f96461d;

    public t1(u1 u1Var) {
        this.f96461d = u1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String string;
        u1 u1Var = this.f96461d;
        q2 q2Var = u1Var.f96466r;
        if (q2Var == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        sw0 sw0Var = u1Var.f96038i;
        if (sw0Var == null || (string = sw0Var.getString(5)) == null) {
            string = "";
        }
        q2Var.j(string);
    }
}
