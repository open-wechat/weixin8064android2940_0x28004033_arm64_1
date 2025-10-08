package oh3;

import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import java.util.Map;
import wq4.zk0;

/* loaded from: classes7.dex */
public class l2 implements d30.a0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelimage.e0 f319763d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i8 f319764e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f319765f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ m2 f319766g;

    public l2(m2 m2Var, com.tencent.mm.modelimage.e0 e0Var, i8 i8Var, long j16) {
        this.f319766g = m2Var;
        this.f319763d = e0Var;
        this.f319764e = i8Var;
        this.f319765f = j16;
    }

    @Override // d30.a0
    public void f(long j16, long j17, String str, int i16, int i17, Object obj, int i18, int i19, String str2, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMsgSendService", "download image succed: %s, errType: %s, errCode:%s", Boolean.valueOf(i18 == 0 && i19 == 0), Integer.valueOf(i18), Integer.valueOf(i19));
        boolean z16 = obj instanceof zk0;
        m2 m2Var = this.f319766g;
        if (z16) {
            zk0 zk0Var = (zk0) obj;
            ((c30.i) ((d30.d0) bv4.n0.c(d30.d0.class))).getClass();
            com.tencent.mm.modelimage.e0 e0Var = this.f319763d;
            zk0Var.V = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ba(this.f319764e, v55.t.f378974a.d(e0Var.j()), com.tencent.mm.modelimage.f0.b(e0Var), "", "");
            p53.t0 t0Var = (p53.t0) bv4.n0.c(p53.t0.class);
            i8 i8Var = this.f319764e;
            zk0Var.W = ((y40.b) t0Var).Pa(i8Var, i8Var.I0(), true);
            Map mapC = da.c(e0Var.f66897v, "msg", null);
            if (mapC != null) {
                zk0Var.e0((String) mapC.get(".msg.img.$cdnbigimgurl"));
                zk0Var.u0(x8.O((String) mapC.get(".msg.img.$length"), 0));
                zk0Var.d0((String) mapC.get(".msg.img.$aeskey"));
                m2Var.f319772d.field_dataProto.f410838f.set(m2Var.f319773e, zk0Var);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMsgSendService", "parse cdnInfo failed. [%s]", e0Var.f66897v);
            }
            m2Var.f319774f.put(Long.valueOf(zk0Var.M1), Boolean.TRUE);
        } else {
            m2Var.f319774f.put(Long.valueOf(this.f319765f), Boolean.TRUE);
        }
        m2Var.a(m2Var.f319774f, m2Var.f319776h, m2Var.f319772d);
    }

    @Override // d30.a0
    public void p(long j16, long j17, String str, int i16, int i17, Object obj) {
        m2 m2Var = this.f319766g;
        m2Var.f319774f.put(Long.valueOf(this.f319765f), Boolean.TRUE);
        m2Var.a(m2Var.f319774f, m2Var.f319776h, m2Var.f319772d);
    }

    @Override // d30.a0
    public void q(long j16, long j17, String str, int i16, int i17, Object obj, int i18, int i19, com.tencent.mm.modelbase.n1 n1Var) {
    }
}
