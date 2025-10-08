package wq4;

/* loaded from: classes2.dex */
public class u21 extends com.tencent.mm.protobuf.e implements mo3 {
    public u21() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "song_infos", 8, true, dz5.class, null), com.tencent.mm.protobuf.j.c(3, "singing_song_name", 1, false, null)});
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
