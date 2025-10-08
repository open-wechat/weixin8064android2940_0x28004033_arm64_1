package wq4;

/* loaded from: classes2.dex */
public class yv1 extends com.tencent.mm.protobuf.e implements lo3 {
    public yv1() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "baseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "finder_basereq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(3, "anchor_finderusername", 1, false, null), com.tencent.mm.protobuf.j.c(4, "op_type", 2, false, 0), com.tencent.mm.protobuf.j.c(5, "type", 2, false, 0), com.tencent.mm.protobuf.j.b(6, "item", 8, false, u05.class, null), com.tencent.mm.protobuf.j.c(7, oa.b.ITEM_ID, 2, false, 0), com.tencent.mm.protobuf.j.c(8, "object_id", 3, false, new Long(0L))});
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
