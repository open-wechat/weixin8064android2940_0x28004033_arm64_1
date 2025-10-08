package urgen.ur_0025;

import b94.y1;
import com.tencent.unit_rc.BaseObjectDef;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u000f\u0010\u0010J\b\u0010\u0003\u001a\u00020\u0002H\u0007J\u000b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0087 J3\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u0002H\u0087 \u00a8\u0006\u0011"}, d2 = {"Lurgen/ur_0025/UR_4862;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "UR_C", "UR_AFBA", "", "ptr", "", "tingItem", "", "forceUpdate", "needEncrypt", "callback", "Loh5/f0;", "UR_7FD9", "<init>", "()V", "aff_biz_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class UR_4862 {
    public static final UR_4862 INSTANCE = new UR_4862();

    private UR_4862() {
    }

    public static final native void UR_7FD9(long j16, byte[] bArr, boolean z16, boolean z17, BaseObjectDef baseObjectDef);

    public static final native BaseObjectDef UR_AFBA();

    public static final BaseObjectDef UR_C() {
        return new y1();
    }
}
