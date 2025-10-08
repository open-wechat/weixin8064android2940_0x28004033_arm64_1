package wq4;

import com.tencent.mm.protocal.protobuf.FinderMedia;

/* loaded from: classes7.dex */
public class yu0 extends com.tencent.mm.protobuf.e implements mo3 {
    public yu0() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.c(2, "game_live_prepare_buff", 1, false, null), com.tencent.mm.protobuf.j.c(3, "no_need_redirect", 2, false, 0), com.tencent.mm.protobuf.j.b(4, "warn_page", 8, false, fv0.class, null), com.tencent.mm.protobuf.j.c(5, "not_pass_openid_to_game", 7, false, Boolean.FALSE), com.tencent.mm.protobuf.j.b(6, "promotion_entrance", 8, false, ux1.class, null), com.tencent.mm.protobuf.j.b(7, "cover_img", 8, false, FinderMedia.class, null)});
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
