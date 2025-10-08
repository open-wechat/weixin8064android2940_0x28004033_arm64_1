package wq4;

/* loaded from: classes2.dex */
public class ml2 extends com.tencent.mm.protobuf.e implements lo3 {
    public ml2() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "finder_basereq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(3, "last_buff", 6, false, null), com.tencent.mm.protobuf.j.c(4, "query", 1, false, null), com.tencent.mm.protobuf.j.c(5, "request_id", 1, false, null), com.tencent.mm.protobuf.j.c(6, "finder_nickname", 1, false, null), com.tencent.mm.protobuf.j.c(7, "event_name", 1, false, null)});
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
