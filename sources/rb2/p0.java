package rb2;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.a3;
import g32.i4;
import java.util.LinkedList;
import wq4.kd;
import wq4.ll1;
import wq4.ml1;
import wq4.oh5;

/* loaded from: classes.dex */
public final class p0 extends qp2.j {

    /* renamed from: t, reason: collision with root package name */
    public final String f344023t;

    /* renamed from: u, reason: collision with root package name */
    public final ll1 f344024u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(String anchorUsername, byte[] bArr, long j16, long j17, LinkedList reqList) {
        super(0 == true ? 1 : 0, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        kotlin.jvm.internal.o.g(anchorUsername, "anchorUsername");
        kotlin.jvm.internal.o.g(reqList, "reqList");
        this.f344023t = "Finder.CgiFinderLiveGetExtraInfo";
        ll1 ll1Var = new ll1();
        this.f344024u = ll1Var;
        ll1Var.set(1, i4.f235504a.a(8259));
        ll1Var.set(2, anchorUsername);
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        String strE = np2.c.e(context);
        String str = strE.length() > 0 ? strE : null;
        if (str != null) {
            ll1Var.set(3, str);
        }
        ll1Var.set(4, com.tencent.mm.protobuf.g.b(bArr));
        ll1Var.set(5, Long.valueOf(j17));
        ll1Var.set(6, Long.valueOf(j16));
        ll1Var.set(7, reqList);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = ll1Var;
        ml1 ml1Var = new ml1();
        ml1Var.set(0, new kd());
        kd kdVar = (kd) ml1Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = ml1Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderlivegetextrainfo";
        lVar.f66577d = 8259;
        k(lVar.a());
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        ml1 resp = (ml1) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j(this.f344023t, "[onCgiBack] scene:" + this.f344024u.getLong(6) + ",errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread(), null);
    }
}
