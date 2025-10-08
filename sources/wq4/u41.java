package wq4;

/* loaded from: classes2.dex */
public class u41 extends com.tencent.mm.protobuf.e implements lo3 {
    public u41() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "baseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "finder_basereq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(3, "object_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(4, "subtitle_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(5, "start_timestamp", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(6, "last_buffer", 6, false, null), com.tencent.mm.protobuf.j.b(7, "language_req", 8, true, gp2.class, null)});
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
