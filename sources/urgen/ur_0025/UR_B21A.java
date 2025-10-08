package urgen.ur_0025;

import b94.d2;
import com.tencent.tmassistantsdk.storage.table.ClientInfoTable;
import com.tencent.unit_rc.BaseObjectDef;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0018\u0010\u0019J\b\u0010\u0003\u001a\u00020\u0002H\u0007J#\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0087 J\u0013\u0010\r\u001a\u0004\u0018\u00010\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0087 J!\u0010\u0011\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0087 J!\u0010\u0013\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0087 J\u0019\u0010\u0015\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0087 J\u0019\u0010\u0017\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0004H\u0087 \u00a8\u0006\u001a"}, d2 = {"Lurgen/ur_0025/UR_B21A;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "UR_C", "", "listenId", "", "fromScene", "task", "Loh5/f0;", "UR_0FCB", "", "ptr", "UR_EDB6", "", "item", "info", "UR_5072", "snapshot", "UR_013B", "", "UR_A5A0", ClientInfoTable.Columns.CLIENTID, "UR_4C57", "<init>", "()V", "aff_biz_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class UR_B21A {
    public static final UR_B21A INSTANCE = new UR_B21A();

    private UR_B21A() {
    }

    public static final native void UR_013B(long j16, byte[] bArr, byte[] bArr2);

    public static final native void UR_0FCB(String str, int i16, BaseObjectDef baseObjectDef);

    public static final native boolean UR_4C57(long ptr, String clientId);

    public static final native void UR_5072(long j16, byte[] bArr, byte[] bArr2);

    public static final native boolean UR_A5A0(long ptr, byte[] item);

    public static final BaseObjectDef UR_C() {
        return new d2();
    }

    public static final native BaseObjectDef UR_EDB6(long ptr);
}
