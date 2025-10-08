package vz4;

import com.tencent.mm.storage.i8;
import r53.i3;

/* loaded from: classes7.dex */
public final class w implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ i8 f387782d;

    public w(i8 i8Var) {
        this.f387782d = i8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        sn0.f0 f0Var = sn0.g0.U0;
        i8 i8Var = this.f387782d;
        i8 i8VarN = f0Var.n(i8Var.V0(), i8Var.getMsgId());
        if (i8VarN != null) {
            bv4.m mVarC = bv4.n0.c(hs.y.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            hs.y.sf((hs.y) mVarC, i8VarN, null, 2, false, 8, null);
        }
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ka().sb(i8Var.getMsgId(), i8VarN);
    }
}
