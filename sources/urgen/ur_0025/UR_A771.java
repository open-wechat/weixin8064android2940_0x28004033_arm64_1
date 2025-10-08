package urgen.ur_0025;

import b94.b4;
import com.tencent.unit_rc.BaseObjectDef;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0012\u0010\u0013J\b\u0010\u0003\u001a\u00020\u0002H\u0007J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0087 J\u001b\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0087 J\u0011\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 J\u001b\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002H\u0087 J\u0011\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 J\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 \u00a8\u0006\u0014"}, d2 = {"Lurgen/ur_0025/UR_A771;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "UR_C", "", "ptr", "", "listenItem", "tapeItem", "playTaskService", "Loh5/f0;", "UR_BA46", "UR_A16D", "UR_EF94", "callback", "UR_9AFC", "UR_2DDE", "UR_4F97", "<init>", "()V", "aff_biz_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class UR_A771 {
    public static final UR_A771 INSTANCE = new UR_A771();

    private UR_A771() {
    }

    public static final native void UR_2DDE(long j16);

    public static final native BaseObjectDef UR_4F97(long ptr);

    public static final native void UR_9AFC(long j16, BaseObjectDef baseObjectDef);

    public static final native byte[] UR_A16D(long ptr, BaseObjectDef playTaskService);

    public static final native void UR_BA46(long j16, byte[] bArr, byte[] bArr2, BaseObjectDef baseObjectDef);

    public static final BaseObjectDef UR_C() {
        return new b4();
    }

    public static final native byte[] UR_EF94(long ptr);
}
