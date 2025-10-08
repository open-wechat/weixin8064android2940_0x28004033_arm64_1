package wq4;

import com.tencent.mm.protocal.protobuf.FinderJumpInfo;

/* loaded from: classes2.dex */
public class ks0 extends com.tencent.mm.protobuf.e implements mo3 {
    public ks0() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.c(2, "liveDurationSeconds", 2, false, 0), com.tencent.mm.protobuf.j.c(3, "liveAudiencesNum", 2, false, 0), com.tencent.mm.protobuf.j.c(4, "liveBeLikedNum", 2, false, 0), com.tencent.mm.protobuf.j.c(5, "liveNewFansNum", 2, false, 0), com.tencent.mm.protobuf.j.b(8, "live_suggestion_jump", 8, true, FinderJumpInfo.class, null), com.tencent.mm.protobuf.j.b(11, "auto_gen_replay_option", 8, false, nf1.class, null)});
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
