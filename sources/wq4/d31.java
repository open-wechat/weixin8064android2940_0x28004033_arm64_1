package wq4;

/* loaded from: classes2.dex */
public class d31 extends com.tencent.mm.protobuf.e implements lo3 {
    public d31() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.c(2, "last_displayid", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(3, "finder_username", 1, false, null), com.tencent.mm.protobuf.j.c(4, "last_buffer", 6, false, null), com.tencent.mm.protobuf.j.b(5, "finder_basereq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(6, "displayOption", 2, false, 0)});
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
