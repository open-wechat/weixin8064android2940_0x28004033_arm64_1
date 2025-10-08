package com.tencent.mm.booter;

/* loaded from: classes10.dex */
public class z1 implements dv0.h0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a2 f60698d;

    public z1(a2 a2Var) {
        this.f60698d = a2Var;
    }

    @Override // dv0.h0
    public void onFinished() {
        ((j) this.f60698d).b();
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NotifySyncMgr", "onGYNetEnd: %d [%d,%d,%s]", Integer.valueOf(hashCode()), Integer.valueOf(i16), Integer.valueOf(i17), str);
        if (i16 == 0 && i17 == 0) {
            return;
        }
        th(null);
    }

    @Override // dv0.h0
    public void th(String str) {
        ((j) this.f60698d).a(null);
    }
}
