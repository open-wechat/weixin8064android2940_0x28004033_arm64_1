package rb2;

import g32.i4;
import java.util.LinkedList;
import wq4.kd;
import wq4.oh5;
import wq4.xf1;
import wq4.yf1;

/* loaded from: classes2.dex */
public final class c0 extends y {

    /* renamed from: u, reason: collision with root package name */
    public final b0 f343941u;

    /* renamed from: v, reason: collision with root package name */
    public final String f343942v;

    public c0(long j16, long j17, String str, byte[] bArr, int i16, LinkedList linkedList, LinkedList linkedList2, LinkedList linkedList3, b0 b0Var) {
        super(null, 1, null);
        this.f343941u = b0Var;
        this.f343942v = "Finder.CgiFinderLiveBatchGetMicContact";
        xf1 xf1Var = new xf1();
        xf1Var.set(3, Long.valueOf(j16));
        xf1Var.set(1, i4.f235504a.a(4224));
        xf1Var.set(4, Long.valueOf(j17));
        xf1Var.set(5, str);
        xf1Var.set(2, com.tencent.mm.protobuf.g.b(bArr));
        xf1Var.set(7, np2.c.f(this.f338750n));
        xf1Var.set(11, Integer.valueOf(i16));
        xf1Var.set(8, linkedList);
        xf1Var.set(9, linkedList2);
        xf1Var.set(10, linkedList3);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = xf1Var;
        yf1 yf1Var = new yf1();
        yf1Var.set(0, new kd());
        kd kdVar = (kd) yf1Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = yf1Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderlivebatchgetmiccontact";
        lVar.f66577d = 4224;
        k(lVar.a());
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        yf1 resp = (yf1) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j(this.f343942v, "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread(), null);
        b0 b0Var = this.f343941u;
        if (b0Var != null) {
            ah0.v.V(new ja2.e0(((ja2.f0) b0Var).f278834a, resp));
        }
    }
}
