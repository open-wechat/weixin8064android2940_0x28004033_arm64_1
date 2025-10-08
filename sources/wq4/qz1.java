package wq4;

/* loaded from: classes7.dex */
public class qz1 extends com.tencent.mm.protobuf.e implements lo3 {
    public qz1() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "finder_basereq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.b(3, "client_status", 8, false, lh1.class, null), com.tencent.mm.protobuf.j.b(4, "enter_info", 8, false, rb5.class, null), com.tencent.mm.protobuf.j.b(5, "exit_info", 8, false, tb5.class, null), com.tencent.mm.protobuf.j.b(6, "block_info", 8, false, qb5.class, null)});
        this.__printBytes = true;
    }

    @Override // wq4.lo3
    public final jd getBaseRequest() {
        return (jd) getCustom(0);
    }

    @Override // wq4.lo3
    public lo3 setBaseRequest(jd jdVar) {
        set(0, jdVar);
        return this;
    }
}
