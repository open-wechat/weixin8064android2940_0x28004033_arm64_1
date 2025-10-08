package bu0;

/* loaded from: classes7.dex */
public class w2 extends com.tencent.matrix.lifecycle.h {
    public w2(x2 x2Var) {
    }

    @Override // com.tencent.matrix.lifecycle.h
    public void onEnterForeground() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SubCoreBiz", "onEnterForeground", null);
        sv.h hVar = (sv.h) ((xj.i) bv4.n0.c(xj.i.class));
        hVar.getClass();
        com.tencent.wechat.iam.biz.o.f203015b.c(new sv.c(hVar));
        v0 v0Var = v0.f17957a;
        v0.f17958b.d(s0.f17936a);
    }

    @Override // com.tencent.matrix.lifecycle.h
    public void onExitForeground() {
    }
}
