package wq4;

/* loaded from: classes2.dex */
public class hs2 extends com.tencent.mm.protobuf.e implements lo3 {
    public hs2() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "finder_basereq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(3, "unlock_type", 2, false, 0), com.tencent.mm.protobuf.j.c(4, "native_drama_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(5, "episode_object_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.b(6, "ad_gating", 8, false, gs2.class, null)});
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
