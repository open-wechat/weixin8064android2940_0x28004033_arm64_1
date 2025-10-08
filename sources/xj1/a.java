package xj1;

import com.tencent.wechat.mm.biz.z3;
import gl.b1;
import ht4.e0;

/* loaded from: classes9.dex */
public final class a extends b1 {
    public static final e0 S = b1.initAutoDBInfo(a.class);

    @Override // gl.b1, ht4.f0
    public e0 getDBInfo() {
        e0 info = S;
        kotlin.jvm.internal.o.f(info, "info");
        return info;
    }

    public String toString() {
        return "";
    }

    public final z3 y0() {
        byte[] field_InteractiveInfo = this.field_InteractiveInfo;
        if (field_InteractiveInfo == null) {
            return null;
        }
        kotlin.jvm.internal.o.f(field_InteractiveInfo, "field_InteractiveInfo");
        if (field_InteractiveInfo.length == 0) {
            return null;
        }
        try {
            return new z3().parseFrom(this.field_InteractiveInfo);
        } catch (Exception unused) {
            return null;
        }
    }
}
