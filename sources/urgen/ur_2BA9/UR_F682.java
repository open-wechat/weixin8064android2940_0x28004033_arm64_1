package urgen.ur_2BA9;

import com.tencent.map.geolocation.sapp.TencentLocation;
import com.tencent.tmassistantsdk.openSDK.OpenSDKTool4Assistant;
import com.tencent.unit_rc.BaseObjectDef;
import do5.d;
import do5.e;
import do5.y;
import gf5.kb0;
import gf5.lb0;
import gf5.ob0;
import gf5.yc0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b)\u0010*J\b\u0010\u0003\u001a\u00020\u0002H\u0007J!\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0087 J\u0019\u0010\f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0006H\u0087 J&\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\rH\u0087 \u00a2\u0006\u0004\b\u000f\u0010\u0010J.\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\r2\u0006\u0010\u0012\u001a\u00020\u0011H\u0087 \u00a2\u0006\u0004\b\u0013\u0010\u0014J1\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0018H\u0087 J!\u0010\u001c\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u0015H\u0087 J\u0019\u0010\u001e\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u0006H\u0087 J \u0010 \u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0007J\u0018\u0010!\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0006H\u0007J%\u0010\"\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u00022\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\rH\u0007\u00a2\u0006\u0004\b\"\u0010#J-\u0010$\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u00022\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\r2\u0006\u0010\u0012\u001a\u00020\u0011H\u0007\u00a2\u0006\u0004\b$\u0010%J0\u0010&\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0018H\u0007J \u0010'\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u0015H\u0007J\u0018\u0010(\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u0006H\u0007\u00a8\u0006+"}, d2 = {"Lurgen/ur_2BA9/UR_F682;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "UR_C", "", "ptr", "", "oldItem", "newItem", "Loh5/f0;", "UR_88CA", "tapeItem", "UR_A25C", "", "items", "UR_9693", "(J[[B)V", "", TencentLocation.EXTRA_DIRECTION, "UR_F6C0", "(J[[BI)V", "", "reload", OpenSDKTool4Assistant.EXTRA_ERROR_CODE, "", "errorMessage", "UR_11CC", "loading", "UR_DCCE", "context", "UR_E03B", "obj", "URB_88CA", "URB_A25C", "URB_9693", "(Lcom/tencent/unit_rc/BaseObjectDef;[[B)V", "URB_F6C0", "(Lcom/tencent/unit_rc/BaseObjectDef;[[BI)V", "URB_11CC", "URB_DCCE", "URB_E03B", "<init>", "()V", "aff_biz_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class UR_F682 {
    public static final UR_F682 INSTANCE = new UR_F682();

    private UR_F682() {
    }

    public static final void URB_11CC(BaseObjectDef obj, int i16, boolean z16, int i17, String errorMessage) {
        o.g(obj, "obj");
        o.g(errorMessage, "errorMessage");
        lb0 lb0VarA = lb0.a(i16);
        o.d(lb0VarA);
        UR_11CC(((e) ((d) obj)).getCppPointer(), lb0VarA.f241956d, z16, i17, errorMessage);
    }

    public static final void URB_88CA(BaseObjectDef obj, byte[] oldItem, byte[] newItem) {
        o.g(obj, "obj");
        o.g(oldItem, "oldItem");
        o.g(newItem, "newItem");
        kb0 kb0Var = (kb0) y.d(oldItem, new kb0());
        kb0 kb0Var2 = (kb0) y.d(newItem, new kb0());
        byte[] byteArray = kb0Var.toByteArray();
        byte[] byteArray2 = kb0Var2.toByteArray();
        long cppPointer = ((e) ((d) obj)).getCppPointer();
        o.d(byteArray);
        o.d(byteArray2);
        UR_88CA(cppPointer, byteArray, byteArray2);
    }

    public static final void URB_9693(BaseObjectDef obj, byte[][] items) {
        o.g(obj, "obj");
        o.g(items, "items");
        int length = items.length;
        kb0[] kb0VarArr = new kb0[length];
        for (int i16 = 0; i16 < length; i16++) {
            kb0VarArr[i16] = new kb0();
        }
        y.c(items, kb0VarArr);
        UR_9693(((e) ((d) obj)).getCppPointer(), y.a(kb0VarArr));
    }

    public static final void URB_A25C(BaseObjectDef obj, byte[] tapeItem) {
        o.g(obj, "obj");
        o.g(tapeItem, "tapeItem");
        byte[] byteArray = ((yc0) y.d(tapeItem, new yc0())).toByteArray();
        long cppPointer = ((e) ((d) obj)).getCppPointer();
        o.d(byteArray);
        UR_A25C(cppPointer, byteArray);
    }

    public static final void URB_DCCE(BaseObjectDef obj, int i16, boolean z16) {
        o.g(obj, "obj");
        lb0 lb0VarA = lb0.a(i16);
        o.d(lb0VarA);
        UR_DCCE(((e) ((d) obj)).getCppPointer(), lb0VarA.f241956d, z16);
    }

    public static final void URB_E03B(BaseObjectDef obj, byte[] context) {
        o.g(obj, "obj");
        o.g(context, "context");
        byte[] byteArray = ((ob0) y.d(context, new ob0())).toByteArray();
        long cppPointer = ((e) ((d) obj)).getCppPointer();
        o.d(byteArray);
        UR_E03B(cppPointer, byteArray);
    }

    public static final void URB_F6C0(BaseObjectDef obj, byte[][] items, int direction) {
        o.g(obj, "obj");
        o.g(items, "items");
        int length = items.length;
        kb0[] kb0VarArr = new kb0[length];
        for (int i16 = 0; i16 < length; i16++) {
            kb0VarArr[i16] = new kb0();
        }
        y.c(items, kb0VarArr);
        lb0 lb0VarA = lb0.a(direction);
        o.d(lb0VarA);
        UR_F6C0(((e) ((d) obj)).getCppPointer(), y.a(kb0VarArr), lb0VarA.f241956d);
    }

    public static final native void UR_11CC(long j16, int i16, boolean z16, int i17, String str);

    public static final native void UR_88CA(long j16, byte[] bArr, byte[] bArr2);

    public static final native void UR_9693(long ptr, byte[][] items);

    public static final native void UR_A25C(long j16, byte[] bArr);

    public static final BaseObjectDef UR_C() {
        return new e();
    }

    public static final native void UR_DCCE(long j16, int i16, boolean z16);

    public static final native void UR_E03B(long j16, byte[] bArr);

    public static final native void UR_F6C0(long ptr, byte[][] items, int direction);
}
