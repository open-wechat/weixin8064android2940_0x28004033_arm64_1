package urgen.ur_0025;

import b94.a5;
import b94.z0;
import com.tencent.unit_rc.BaseObjectDef;
import gf5.pb0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\n\u0010\u000bJ\"\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007\u00a8\u0006\f"}, d2 = {"Lurgen/ur_0025/UR_C9FC;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "obj", "", "listenId", "", "lyricItem", "Loh5/f0;", "URB_0B3A", "<init>", "()V", "aff_biz_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class UR_C9FC {
    public static final UR_C9FC INSTANCE = new UR_C9FC();

    private UR_C9FC() {
    }

    public static final void URB_0B3A(BaseObjectDef obj, String listenId, byte[] bArr) {
        o.g(obj, "obj");
        o.g(listenId, "listenId");
        ((z0) obj).H0(listenId, bArr != null ? (pb0) a5.b(bArr, new pb0()) : null);
    }
}
