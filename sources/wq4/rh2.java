package wq4;

/* loaded from: classes2.dex */
public class rh2 extends com.tencent.mm.protobuf.e implements mo3 {
    public rh2() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.c(2, "realname_url", 1, false, null), com.tencent.mm.protobuf.j.c(3, "server_msg_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(4, "session_id", 1, false, null), com.tencent.mm.protobuf.j.c(5, "server_msg_version", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(6, "server_msg_id_str", 1, false, null), com.tencent.mm.protobuf.j.c(7, "status_flag", 2, false, 0)});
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
