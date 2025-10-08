package wq4;

/* loaded from: classes2.dex */
public class uj2 extends com.tencent.mm.protobuf.e implements mo3 {
    public uj2() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "container_list", 8, true, p22.class, null), com.tencent.mm.protobuf.j.c(3, "preload_interval_sec", 2, false, 0), com.tencent.mm.protobuf.j.c(4, "jump_navlive_buffer", 6, false, null)});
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
