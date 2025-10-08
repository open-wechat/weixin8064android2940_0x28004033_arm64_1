package urgen.ur_C563;

import com.tencent.unit_rc.BaseObjectDef;
import com.tencent.unit_rc.LibraryLoader;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0087 J\u0011\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0087 J\t\u0010\u000b\u001a\u00020\bH\u0087 \u00a8\u0006\u000e"}, d2 = {"Lurgen/ur_C563/UR_FD5D;", "", "", "request", "Lcom/tencent/unit_rc/BaseObjectDef;", "callback", "Loh5/f0;", "UR_8E47", "", "proxy", "UR_5191", "UR_4D93", "<init>", "()V", "urgen_iam_common_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class UR_FD5D {
    public static final UR_FD5D INSTANCE = new UR_FD5D();

    static {
        LibraryLoader.INSTANCE.load("aff_biz");
    }

    private UR_FD5D() {
    }

    public static final native boolean UR_4D93();

    public static final native void UR_5191(boolean z16);

    public static final native void UR_8E47(byte[] bArr, BaseObjectDef baseObjectDef);
}
