package qp2;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.yi1;
import wq4.zi1;

/* loaded from: classes2.dex */
public final class p extends j {

    /* renamed from: t, reason: collision with root package name */
    public final int f338761t;

    /* renamed from: u, reason: collision with root package name */
    public final di5.p f338762u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(int i16, di5.p callback) {
        super(null, 0 == true ? 1 : 0, 2, 0 == true ? 1 : 0);
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f338761t = i16;
        this.f338762u = callback;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderliveentranceverify";
        lVar.f66577d = 6826;
        yi1 yi1Var = new yi1();
        yi1Var.set(2, Integer.valueOf(i16));
        lVar.f66574a = yi1Var;
        lVar.f66575b = new zi1();
        k(lVar.a());
        this.f338752p = false;
    }

    @Override // qp2.j, com.tencent.mm.modelbase.i
    public ma5.g j() {
        m2.j("FinderLiveEntranceVerif", "FinderLiveEntranceVerify run dynamicStatus: " + this.f338761t, null);
        return super.j();
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        zi1 resp = (zi1) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        m2.j("FinderLiveEntranceVerif", "onCgiEnd errType: " + i16 + " errCode: " + i17 + " errMsg: " + str + " isValid: " + resp.getBoolean(1) + " request_interval_sec: " + resp.getInteger(2), null);
        Boolean boolValueOf = Boolean.valueOf(resp.getBoolean(1));
        Integer numValueOf = Integer.valueOf(resp.getInteger(2));
        Integer num = numValueOf.intValue() > 0 ? numValueOf : null;
        this.f338762u.invoke(boolValueOf, Integer.valueOf(num != null ? num.intValue() : 7200));
    }
}
