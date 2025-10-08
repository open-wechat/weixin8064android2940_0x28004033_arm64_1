package urgen.ur_C563;

import com.tencent.unit_rc.BaseObjectDef;
import com.tencent.unit_rc.LibraryLoader;
import kotlin.Metadata;
import u01.d0;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0012\u0010\u0013J\b\u0010\u0003\u001a\u00020\u0002H\u0007J\u000b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0087 J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0087 J\u001e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0006\u001a\u00020\u0005H\u0087 \u00a2\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000fH\u0087 \u00a8\u0006\u0014"}, d2 = {"Lurgen/ur_C563/UR_9607;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "UR_C", "UR_1332", "", "ptr", "params", "callback", "Loh5/f0;", "UR_6E69", "", "", "UR_8178", "(J)[[B", "", "pageId", "UR_2BB2", "<init>", "()V", "urgen_iam_common_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class UR_9607 {
    public static final UR_9607 INSTANCE = new UR_9607();

    static {
        LibraryLoader.INSTANCE.load("aff_biz");
    }

    private UR_9607() {
    }

    public static final native BaseObjectDef UR_1332();

    public static final native byte[] UR_2BB2(long ptr, String pageId);

    public static final native void UR_6E69(long j16, BaseObjectDef baseObjectDef, BaseObjectDef baseObjectDef2);

    public static final native byte[][] UR_8178(long ptr);

    public static final BaseObjectDef UR_C() {
        return new d0();
    }
}
