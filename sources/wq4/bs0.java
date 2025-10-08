package wq4;

/* loaded from: classes2.dex */
public class bs0 extends com.tencent.mm.protobuf.e implements mo3 {
    public bs0() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.c(2, "feed_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.b(3, "not_interested_wording_list", 8, true, dl4.class, null), com.tencent.mm.protobuf.j.b(4, "satisfaction_quest_wording_list", 8, true, xh5.class, null)});
        this.__printBytes = true;
    }

    @Override // wq4.mo3
    public final kd getBaseResponse() {
        return (kd) getCustom(0);
    }

    @Override // wq4.mo3
    public mo3 setBaseResponse(kd kdVar) {
        set(0, kdVar);
        return this;
    }
}
