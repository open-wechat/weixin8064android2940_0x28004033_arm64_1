package com.tencent.mm.plugin.fts.logic;

/* loaded from: classes9.dex */
public class s1 extends fs2.c {

    /* renamed from: n, reason: collision with root package name */
    public final long f129417n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ e2 f129418o;

    public s1(e2 e2Var, long j16) {
        this.f129418o = e2Var;
        this.f129417n = j16;
    }

    @Override // fs2.c
    public String getName() {
        return "DeleteMessageTask";
    }

    @Override // fs2.c
    public boolean i() {
        this.f129418o.f129296h.A(es2.d.f223654a, this.f129417n);
        return true;
    }

    @Override // fs2.c
    public String j() {
        return String.format("{MsgId: %d}", Long.valueOf(this.f129417n));
    }
}
