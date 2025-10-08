package wq4;

/* loaded from: classes2.dex */
public class na1 extends com.tencent.mm.protobuf.e implements lo3 {
    public na1() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "finder_basereq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(3, "finder_username", 1, false, null), com.tencent.mm.protobuf.j.c(4, "op_code", 2, false, 0), com.tencent.mm.protobuf.j.b(5, "op_fan_club_info", 8, false, oj1.class, null), com.tencent.mm.protobuf.j.b(6, "op_custom_gift_info", 8, false, ba1.class, null)});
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
