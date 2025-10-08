package urgen.ur_0025;

import b94.a5;
import com.tencent.unit_rc.BaseObjectDef;
import gf5.k20;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import s.e;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0012\n\u0002\b\n\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0013\u0010\u0014J \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007J-\u0010\r\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0007\u00a2\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007J \u0010\u0011\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000bH\u0007J\u0010\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0007\u00a8\u0006\u0015"}, d2 = {"Lurgen/ur_0025/UR_6BC8;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "obj", "", "categoryId", "", "count", "Loh5/f0;", "URB_432E", "", "", "msgList", "URB_8544", "(Lcom/tencent/unit_rc/BaseObjectDef;Ljava/lang/String;[[B)V", "URB_E60D", "msg", "URB_E53A", "URB_88AD", "<init>", "()V", "aff_biz_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class UR_6BC8 {
    public static final UR_6BC8 INSTANCE = new UR_6BC8();

    private UR_6BC8() {
    }

    public static final void URB_432E(BaseObjectDef obj, String categoryId, int i16) {
        o.g(obj, "obj");
        o.g(categoryId, "categoryId");
        e.a(obj);
        throw null;
    }

    public static final void URB_8544(BaseObjectDef obj, String categoryId, byte[][] msgList) {
        o.g(obj, "obj");
        o.g(categoryId, "categoryId");
        o.g(msgList, "msgList");
        int length = msgList.length;
        k20[] k20VarArr = new k20[length];
        for (int i16 = 0; i16 < length; i16++) {
            k20VarArr[i16] = new k20();
        }
        a5.c(msgList, k20VarArr);
        e.a(obj);
        throw null;
    }

    public static final void URB_88AD(BaseObjectDef obj) {
        o.g(obj, "obj");
        e.a(obj);
        throw null;
    }

    public static final void URB_E53A(BaseObjectDef obj, String categoryId, byte[] msg) {
        o.g(obj, "obj");
        o.g(categoryId, "categoryId");
        o.g(msg, "msg");
        e.a(obj);
        throw null;
    }

    public static final void URB_E60D(BaseObjectDef obj, String categoryId) {
        o.g(obj, "obj");
        o.g(categoryId, "categoryId");
        e.a(obj);
        throw null;
    }
}
