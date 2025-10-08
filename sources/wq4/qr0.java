package wq4;

/* loaded from: classes7.dex */
public class qr0 extends com.tencent.mm.protobuf.e implements lo3 {
    public qr0() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "finder_basereq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.b(3, "metadata", 8, false, ki4.class, null), com.tencent.mm.protobuf.j.c(4, "cmd", 1, false, null), com.tencent.mm.protobuf.j.c(5, "task_id", 1, false, null), com.tencent.mm.protobuf.j.c(6, "context_buff", 6, false, null)});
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
