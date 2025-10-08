package wq4;

/* loaded from: classes2.dex */
public class m31 extends com.tencent.mm.protobuf.e implements mo3 {
    public m31() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "baseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "native_drama_info", 8, false, tb2.class, null), com.tencent.mm.protobuf.j.b(3, "episode_range_list", 8, true, sb2.class, null), com.tencent.mm.protobuf.j.b(4, "current_episode_range", 8, false, zh4.class, null)});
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
