package wq4;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;

/* loaded from: classes2.dex */
public class yk1 extends com.tencent.mm.protobuf.e implements mo3 {
    public yk1() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.c(2, ConstantsKinda.INTENT_LITEAPP_APPID, 1, false, null), com.tencent.mm.protobuf.j.b(3, "screen_cast_info", 8, false, z02.class, null), com.tencent.mm.protobuf.j.b(4, "error_page", 8, false, aj1.class, null), com.tencent.mm.protobuf.j.c(5, "auth_code", 1, false, null)});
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
