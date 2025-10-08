package nx0;

import com.tencent.mm.storage.d3;
import gl.n8;

/* loaded from: classes7.dex */
public final class g0 extends n8 implements mx0.u {

    /* renamed from: r1, reason: collision with root package name */
    public static final ht4.e0 f315035r1 = n8.initAutoDBInfo(g0.class);

    /* renamed from: p1, reason: collision with root package name */
    public boolean f315036p1;

    /* renamed from: q1, reason: collision with root package name */
    public long f315037q1 = -1;

    public final d3 D0() {
        n0 n0Var = n0.f315064a;
        d3 d3Var = new d3();
        d3Var.U1(this.field_nickname);
        d3Var.c2(this.field_username);
        d3Var.f61774x2 = this.f315037q1;
        d3Var.V1(this.field_openImAppId);
        d3Var.L1(this.field_openImDescWordingId);
        d3Var.j3(this.field_source);
        d3Var.N2(this.field_checkTime);
        d3Var.C1 = this.field_customInfoDetail;
        d3Var.B1 = this.field_customInfoDetailVisible;
        d3Var.f248415u = true;
        d3Var.a2(this.field_ticket);
        d3Var.setType((int) this.field_type);
        return d3Var;
    }

    @Override // gl.n8, ht4.f0
    public ht4.e0 getDBInfo() {
        return f315035r1;
    }

    public String y0() {
        return "OpenIMKefuContact username:" + this.field_username + " nick:" + this.field_nickname + " contactId: " + this.f315037q1 + ", type: " + this.field_type + ", head:" + this.field_bigHeadImg + " smallHead: " + this.field_smallHeadImg + ", source: " + this.field_source + ", appId: " + this.field_openImAppId + ", wordingId: " + this.field_openImDescWordingId + ", customInfoDetail: " + this.field_customInfoDetailVisible + ", " + this.field_customInfoDetail + ", finderUsername: " + this.field_finderUsername + ", kfUrl: " + this.field_kfUrl + ", kfTYpe: " + this.field_kefuType;
    }
}
