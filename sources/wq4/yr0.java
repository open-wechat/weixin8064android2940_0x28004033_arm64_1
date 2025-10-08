package wq4;

/* loaded from: classes2.dex */
public class yr0 extends com.tencent.mm.protobuf.e implements lo3 {
    public yr0() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.c(2, "lastbuffer", 6, false, null), com.tencent.mm.protobuf.j.c(3, "ids", 3, true, new Long(0L)), com.tencent.mm.protobuf.j.b(4, "finder_basereq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(5, "read_items", 3, true, new Long(0L)), com.tencent.mm.protobuf.j.c(6, "unread_items", 3, true, new Long(0L)), com.tencent.mm.protobuf.j.c(7, "last_check_context", 6, false, null), com.tencent.mm.protobuf.j.b(8, "live_report_base_info", 8, false, a02.class, null), com.tencent.mm.protobuf.j.c(9, "check_type", 2, false, 0), com.tencent.mm.protobuf.j.b(10, "status", 8, false, is0.class, null)});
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
