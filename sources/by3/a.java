package by3;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.sdk.platformtools.m2;
import pw3.x0;
import wq4.qw5;
import wq4.rw5;

/* loaded from: classes4.dex */
public final class a extends e {
    public a(long j16) {
        l lVar = new l();
        qw5 qw5Var = new qw5();
        qw5Var.f408564d = j16;
        lVar.f66574a = qw5Var;
        lVar.f66575b = new rw5();
        lVar.f66576c = "/cgi-bin/micromsg-bin/mmsnsobjectdetail";
        lVar.f66577d = 210;
        lVar.f66578e = 101;
        lVar.f66579f = 1000000101;
        k(lVar.a());
        m2.j("MicroMsg.GetSnsObjectDetailCgi", "req snsId " + x0.t0(j16), null);
    }
}
