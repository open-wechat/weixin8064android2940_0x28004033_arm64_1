package com.tencent.mm.ui.chatting.adapter;

import aw0.b3;
import aw0.t2;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import gb0.i1;
import hb0.p0;
import hb0.v0;
import rd5.t0;

/* loaded from: classes3.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p0 f186762d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k f186763e;

    public f(p0 p0Var, k kVar) {
        this.f186762d = p0Var;
        this.f186763e = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        v0 v0Var = (v0) n0.c(v0.class);
        String str = this.f186762d.f260401a;
        ((i1) v0Var).getClass();
        t2 t2VarG = b3.g(str);
        if (t2VarG != null) {
            sn0.f0 f0Var = sn0.g0.U0;
            i8 i8VarN = f0Var.n(t2VarG.f9981r, t2VarG.f9977n);
            if (!x8.K0(i8VarN != null ? i8VarN.I0() : null) || f0Var.i()) {
                Integer numValueOf = i8VarN != null ? Integer.valueOf(i8VarN.getType()) : null;
                m2.j("MicroMsg.ChattingDataAdapterV3", "updateStatus, check revoke status msg type %d", numValueOf);
                if (numValueOf != null && 43 == numValueOf.intValue()) {
                    return;
                }
                if ((numValueOf != null && 62 == numValueOf.intValue()) || t2VarG.f9972i != 199) {
                    return;
                }
                boolean z16 = false;
                if (i8VarN != null && i8VarN.P0() == t2VarG.f9965c) {
                    z16 = true;
                }
                if (z16 || !b3.s()) {
                    return;
                }
                m2.j("MicroMsg.ChattingDataAdapterV3", "had uploaded after msg revoke, do revoke again", null);
                if (i8VarN != null) {
                    i8VarN.v1(t2VarG.f9965c);
                }
                if (i8VarN != null) {
                    i8VarN.setType(43);
                }
                ((t0) t0.f344539d).B(new e(this.f186763e, i8VarN));
            }
        }
    }
}
