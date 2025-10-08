package com.tencent.mm.storage;

/* loaded from: classes7.dex */
public class b1 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f183244a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h1 f183245b;

    public b1(h1 h1Var, long j16) {
        this.f183245b = h1Var;
        this.f183244a = j16;
    }

    @Override // a65.a
    public Object call(Object obj) {
        System.currentTimeMillis();
        h1 h1Var = this.f183245b;
        long j16 = this.f183244a;
        if (h1Var.v1(j16) <= 0) {
            return null;
        }
        h1Var.f183422d.i("BizTimeLineInfo", "update BizTimeLineInfo set hasShow = 1 where orderFlag >= " + (j16 & (-4294967296L)) + " and hasShow < 1 ");
        System.currentTimeMillis();
        return null;
    }
}
