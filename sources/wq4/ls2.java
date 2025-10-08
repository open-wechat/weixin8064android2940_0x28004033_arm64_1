package wq4;

/* loaded from: classes2.dex */
public class ls2 extends com.tencent.mm.protobuf.e implements mo3 {
    public ls2() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.c(2, "block_song_names", 1, true, null), com.tencent.mm.protobuf.j.b(3, "song_infos", 8, true, dz5.class, null)});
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
