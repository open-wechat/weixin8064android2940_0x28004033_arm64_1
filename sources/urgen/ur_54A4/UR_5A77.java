package urgen.ur_54A4;

import com.tencent.unit_rc.BaseObjectDef;
import gf5.ew;
import gf5.l30;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import n53.f0;
import n53.k;
import n53.l;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u000e\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u001e\u0010\u001fJ\b\u0010\u0003\u001a\u00020\u0002H\u0007J\u0019\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0087 J\u0019\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\nH\u0087 J\u0019\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\fH\u0087 J!\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0087 J&\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\n0\u0012H\u0087 \u00a2\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\nH\u0087 J\u0018\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0007J\u0018\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\nH\u0007J\u0018\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\fH\u0007J \u0010\u001a\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0007J%\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\n0\u0012H\u0007\u00a2\u0006\u0004\b\u001b\u0010\u001cJ\u0018\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\nH\u0007\u00a8\u0006 "}, d2 = {"Lurgen/ur_54A4/UR_5A77;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "UR_C", "", "ptr", "", "result", "Loh5/f0;", "UR_CF4D", "", "UR_4FFC", "", "UR_4A42", "errCode", "", "errMsg", "UR_61C6", "", "UR_1684", "(J[[B)V", "UR_DA03", "obj", "URB_CF4D", "URB_4FFC", "URB_4A42", "URB_61C6", "URB_1684", "(Lcom/tencent/unit_rc/BaseObjectDef;[[B)V", "URB_DA03", "<init>", "()V", "aff_biz_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class UR_5A77 {
    public static final UR_5A77 INSTANCE = new UR_5A77();

    private UR_5A77() {
    }

    public static final void URB_1684(BaseObjectDef obj, byte[][] result) {
        o.g(obj, "obj");
        o.g(result, "result");
        int length = result.length;
        l30[] l30VarArr = new l30[length];
        for (int i16 = 0; i16 < length; i16++) {
            l30VarArr[i16] = new l30();
        }
        for (int i17 = 0; i17 < length; i17++) {
            f0.b(result[i17], l30VarArr[i17]);
        }
        ((k) obj).v(l30VarArr);
    }

    public static final void URB_4A42(BaseObjectDef obj, int i16) {
        o.g(obj, "obj");
        ((k) obj).f(i16);
    }

    public static final void URB_4FFC(BaseObjectDef obj, byte[] result) {
        o.g(obj, "obj");
        o.g(result, "result");
        ((k) obj).d(result);
    }

    public static final void URB_61C6(BaseObjectDef obj, int i16, String errMsg) {
        o.g(obj, "obj");
        o.g(errMsg, "errMsg");
        ((k) obj).D(i16, errMsg);
    }

    public static final void URB_CF4D(BaseObjectDef obj, boolean z16) {
        o.g(obj, "obj");
        ((k) obj).a(z16);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.tencent.mm.protobuf.f] */
    public static final void URB_DA03(BaseObjectDef obj, byte[] result) {
        o.g(obj, "obj");
        o.g(result, "result");
        ew ewVar = new ew();
        ?? B = f0.b(result, ewVar);
        if (B != 0) {
            ewVar = B;
        }
        ((k) obj).k0(ewVar);
    }

    public static final native void UR_1684(long ptr, byte[][] result);

    public static final native void UR_4A42(long j16, int i16);

    public static final native void UR_4FFC(long j16, byte[] bArr);

    public static final native void UR_61C6(long j16, int i16, String str);

    public static final BaseObjectDef UR_C() {
        return new l();
    }

    public static final native void UR_CF4D(long j16, boolean z16);

    public static final native void UR_DA03(long j16, byte[] bArr);
}
