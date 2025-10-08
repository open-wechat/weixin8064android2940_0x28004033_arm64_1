package wq4;

/* loaded from: classes2.dex */
public class t11 extends com.tencent.mm.protobuf.e implements lo3 {
    public t11() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "finder_basereq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(3, "live_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(4, "object_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(5, "object_nonce_id", 1, false, null), com.tencent.mm.protobuf.j.c(6, "finder_username", 1, false, null), com.tencent.mm.protobuf.j.c(7, "live_cookies", 6, false, null), com.tencent.mm.protobuf.j.c(8, "indicator_type", 2, false, 0), com.tencent.mm.protobuf.j.c(9, "mic_vroom_id", 1, false, null), com.tencent.mm.protobuf.j.c(10, "battle_scene", 2, false, 0)});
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
