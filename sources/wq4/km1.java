package wq4;

/* loaded from: classes2.dex */
public class km1 extends com.tencent.mm.protobuf.e implements mo3 {
    public km1() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "product_liteapp", 8, false, yw3.class, null), com.tencent.mm.protobuf.j.c(3, "lottery_attend_type_list", 2, true, 0), com.tencent.mm.protobuf.j.b(4, "prize_data", 8, false, v05.class, null), com.tencent.mm.protobuf.j.b(5, "winner_cnt_limit_infos", 8, true, c34.class, null)});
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
