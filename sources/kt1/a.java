package kt1;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.protobuf.f;
import com.tencent.mm.protobuf.g;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.dm5;
import wq4.em5;

/* loaded from: classes2.dex */
public final class a extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public final o f294011d;

    /* renamed from: e, reason: collision with root package name */
    public u0 f294012e;

    /* renamed from: f, reason: collision with root package name */
    public Long f294013f;

    /* renamed from: g, reason: collision with root package name */
    public g f294014g;

    public a(g discountCouponParams) {
        kotlin.jvm.internal.o.g(discountCouponParams, "discountCouponParams");
        l lVar = new l();
        lVar.f66574a = new dm5();
        lVar.f66575b = new em5();
        lVar.f66576c = "/cgi-bin/mmpay-bin/mktsendaward";
        lVar.f66577d = 2812;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        lVar.f66588o = 2;
        o oVarA = lVar.a();
        this.f294011d = oVarA;
        f fVar = oVarA.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.SendAwardRequest");
        ((dm5) fVar).f397438d = discountCouponParams;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s dispatcher, u0 callback) {
        kotlin.jvm.internal.o.g(dispatcher, "dispatcher");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f294012e = callback;
        return dispatch(dispatcher, this.f294011d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 2812;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneAcceptCoupon", "onGYNetEnd errType: %s, errCode: %s, errMsg: %s.", Integer.valueOf(i17), Integer.valueOf(i18), str);
        f fVar = this.f294011d.f66621b.f66604a;
        em5 em5Var = fVar instanceof em5 ? (em5) fVar : null;
        this.f294013f = em5Var != null ? Long.valueOf(em5Var.f398316d) : null;
        this.f294014g = em5Var != null ? em5Var.f398317e : null;
        u0 u0Var = this.f294012e;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        } else {
            kotlin.jvm.internal.o.o("callback");
            throw null;
        }
    }
}
