package com.tencent.mm.plugin.fts.logic;

/* loaded from: classes9.dex */
public class p2 extends fs2.c {

    /* renamed from: n */
    public final long f129387n;

    /* renamed from: o */
    public final /* synthetic */ x2 f129388o;

    public p2(x2 x2Var, long j16) {
        this.f129388o = x2Var;
        this.f129387n = j16;
    }

    @Override // fs2.c
    public String getName() {
        return "DeleteServiceNotifyMsgTask";
    }

    @Override // fs2.c
    public boolean i() {
        this.f129388o.f129498h.A(es2.d.f223658e, this.f129387n);
        return true;
    }

    @Override // fs2.c
    public String j() {
        return String.format("{MsgId: %d}", Long.valueOf(this.f129387n));
    }
}
