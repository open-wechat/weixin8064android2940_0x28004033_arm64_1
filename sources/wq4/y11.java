package wq4;

/* loaded from: classes7.dex */
public class y11 extends com.tencent.mm.protobuf.e implements mo3 {
    /* JADX WARN: Illegal instructions before constructor call */
    public y11() {
        Boolean bool = Boolean.FALSE;
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "items", 8, true, ip1.class, null), com.tencent.mm.protobuf.j.c(3, "tips", 1, false, null), com.tencent.mm.protobuf.j.c(4, "is_cocert_activate", 7, false, bool), com.tencent.mm.protobuf.j.b(5, "announcement", 8, false, j7.class, null), com.tencent.mm.protobuf.j.c(6, "use_studio_new_style", 7, false, bool)});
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
