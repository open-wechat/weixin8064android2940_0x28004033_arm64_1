package wq4;

/* loaded from: classes7.dex */
public class sm1 extends com.tencent.mm.protobuf.e implements mo3 {
    public sm1() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "music_list", 8, true, su1.class, null), com.tencent.mm.protobuf.j.c(3, "last_buffer", 6, false, null), com.tencent.mm.protobuf.j.c(4, "continue_flag", 2, false, 0), com.tencent.mm.protobuf.j.c(5, "not_show_recommend_tab", 7, false, Boolean.FALSE)});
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
