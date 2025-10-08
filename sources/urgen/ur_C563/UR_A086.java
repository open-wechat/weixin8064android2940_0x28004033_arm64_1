package urgen.ur_C563;

import com.tencent.unit_rc.BaseObjectDef;
import com.tencent.unit_rc.LibraryLoader;
import kotlin.Metadata;
import u01.h;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u000e\u0010\u000fJ\b\u0010\u0003\u001a\u00020\u0002H\u0007J<\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\bH\u0087 \u00a2\u0006\u0004\b\f\u0010\r\u00a8\u0006\u0010"}, d2 = {"Lurgen/ur_C563/UR_A086;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "UR_C", "", "ptr", "", "action", "", "paramsKeys", "paramsValues", "Loh5/f0;", "UR_EA45", "(JLjava/lang/String;[Ljava/lang/String;[Ljava/lang/String;)V", "<init>", "()V", "urgen_iam_common_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class UR_A086 {
    public static final UR_A086 INSTANCE = new UR_A086();

    static {
        LibraryLoader.INSTANCE.load("aff_biz");
    }

    private UR_A086() {
    }

    public static final BaseObjectDef UR_C() {
        return new h();
    }

    public static final native void UR_EA45(long ptr, String action, String[] paramsKeys, String[] paramsValues);
}
