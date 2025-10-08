package wq4;

/* loaded from: classes7.dex */
public class wl1 extends com.tencent.mm.protobuf.e implements mo3 {
    public wl1() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "game_team_info", 8, false, ok1.class, null), com.tencent.mm.protobuf.j.b(3, "play_together_info", 8, false, hk1.class, null), com.tencent.mm.protobuf.j.c(4, "not_pass_openid_to_game", 7, false, Boolean.FALSE)});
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
