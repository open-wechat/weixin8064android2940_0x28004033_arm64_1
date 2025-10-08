package urgen.ur_C563;

import com.tencent.unit_rc.LibraryLoader;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0087 J\u0011\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0087 J\u0019\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0087 \u00a8\u0006\u000e"}, d2 = {"Lurgen/ur_C563/UR_1EDC;", "", "", "info", "Loh5/f0;", "UR_D246", "", "pageId", "UR_C2D8", "", "state", "UR_7179", "<init>", "()V", "urgen_iam_common_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class UR_1EDC {
    public static final UR_1EDC INSTANCE = new UR_1EDC();

    static {
        LibraryLoader.INSTANCE.load("aff_biz");
    }

    private UR_1EDC() {
    }

    public static final native void UR_7179(String str, int i16);

    public static final native void UR_C2D8(String str);

    public static final native void UR_D246(byte[] bArr);
}
