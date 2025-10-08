package wq4;

/* loaded from: classes2.dex */
public class s21 extends com.tencent.mm.protobuf.e implements mo3 {
    public s21() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "gift_list", 8, true, jo1.class, null), com.tencent.mm.protobuf.j.c(3, "last_buffer", 6, false, null), com.tencent.mm.protobuf.j.c(4, "combo_batch_size", 2, false, 0), com.tencent.mm.protobuf.j.c(5, "combo_batch_timeout_ms", 2, false, 0), com.tencent.mm.protobuf.j.b(6, "reward_level_info", 8, false, xo1.class, null), com.tencent.mm.protobuf.j.b(7, "gift_group_list", 8, true, qo1.class, null), com.tencent.mm.protobuf.j.b(9, "package_resource", 8, false, zr4.class, null), com.tencent.mm.protobuf.j.b(10, "fan_club_panel_info", 8, false, tk0.class, null), com.tencent.mm.protobuf.j.b(11, "switch_skin_gift_config", 8, false, q56.class, null)});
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
