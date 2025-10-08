package wq4;

/* loaded from: classes2.dex */
public class bw5 extends com.tencent.mm.protobuf.e implements mo3 {
    public bw5() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.c(2, "next_query_interval", 2, false, 0), com.tencent.mm.protobuf.j.c(3, "max_retry_times", 2, false, 0), com.tencent.mm.protobuf.j.c(4, "task_id", 1, false, null)});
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
