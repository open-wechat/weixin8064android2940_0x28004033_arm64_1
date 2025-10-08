package wq4;

/* loaded from: classes7.dex */
public class f62 extends com.tencent.mm.protobuf.e implements lo3 {
    public f62() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "finder_basereq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(3, "qrcode_url", 1, false, null), com.tencent.mm.protobuf.j.b(4, "select_chatroom_list", 8, true, wl5.class, null), com.tencent.mm.protobuf.j.b(5, "select_user_list", 8, true, am5.class, null)});
        this.__printBytes = true;
    }

    @Override // wq4.lo3
    public final jd getBaseRequest() {
        return (jd) getCustom(0);
    }

    @Override // wq4.lo3
    public lo3 setBaseRequest(jd jdVar) {
        set(0, jdVar);
        return this;
    }
}
