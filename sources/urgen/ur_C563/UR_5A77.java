package urgen.ur_C563;

import com.tencent.unit_rc.BaseObjectDef;
import com.tencent.unit_rc.LibraryLoader;
import gf5.b0;
import gf5.g;
import gf5.h0;
import gf5.k;
import gf5.n;
import gf5.vu;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import u01.l;
import u01.m;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b'\u0010(J\b\u0010\u0003\u001a\u00020\u0002H\u0007J\u001b\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0087 J\u001b\u0010\n\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0087 J\u001b\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0087 J\u001b\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0087 J\u001b\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0087 J\u001b\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0087 J\u0019\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u000fH\u0087 J\u0019\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0087 J\u0011\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 J\u0019\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0087 J&\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0014H\u0087 \u00a2\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0017H\u0087 J\u001a\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007J\u001a\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007J\u001a\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007J\u001a\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007J\u001a\u0010\u001e\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007J\u001a\u0010\u001f\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007J\u0018\u0010 \u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u000fH\u0007J\u0018\u0010!\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0007J\u0010\u0010\"\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u0002H\u0007J\u0018\u0010#\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0007J%\u0010$\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0014H\u0007\u00a2\u0006\u0004\b$\u0010%J\u0018\u0010&\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0017H\u0007\u00a8\u0006)"}, d2 = {"Lurgen/ur_C563/UR_5A77;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "UR_C", "", "ptr", "", "result", "Loh5/f0;", "UR_A970", "UR_4AC5", "UR_5EBF", "UR_2307", "UR_D761", "UR_DF71", "", "UR_CF4D", "UR_4FFC", "UR_3AE4", "UR_7710", "", "UR_9743", "(J[[B)V", "", "UR_2006", "obj", "URB_A970", "URB_4AC5", "URB_5EBF", "URB_2307", "URB_D761", "URB_DF71", "URB_CF4D", "URB_4FFC", "URB_3AE4", "URB_7710", "URB_9743", "(Lcom/tencent/unit_rc/BaseObjectDef;[[B)V", "URB_2006", "<init>", "()V", "urgen_iam_common_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class UR_5A77 {
    public static final UR_5A77 INSTANCE = new UR_5A77();

    static {
        LibraryLoader.INSTANCE.load("aff_biz");
    }

    private UR_5A77() {
    }

    public static final void URB_2006(BaseObjectDef obj, String result) {
        o.g(obj, "obj");
        o.g(result, "result");
        ((m) obj).l(result);
    }

    public static final void URB_2307(BaseObjectDef obj, byte[] bArr) {
        o.g(obj, "obj");
        ((m) obj).X0(bArr != null ? (n) l.a(bArr, new n()) : null);
    }

    public static final void URB_3AE4(BaseObjectDef obj) {
        o.g(obj, "obj");
        ((m) obj).Void_Empty();
    }

    public static final void URB_4AC5(BaseObjectDef obj, byte[] bArr) {
        o.g(obj, "obj");
        ((m) obj).U(bArr != null ? (k) l.a(bArr, new k()) : null);
    }

    public static final void URB_4FFC(BaseObjectDef obj, byte[] result) {
        o.g(obj, "obj");
        o.g(result, "result");
        ((m) obj).d(result);
    }

    public static final void URB_5EBF(BaseObjectDef obj, byte[] bArr) {
        o.g(obj, "obj");
        ((m) obj).b0(bArr != null ? (gf5.m) l.a(bArr, new gf5.m()) : null);
    }

    public static final void URB_7710(BaseObjectDef obj, byte[] result) {
        o.g(obj, "obj");
        o.g(result, "result");
        ((m) obj).b1((vu) l.b(result, new vu()));
    }

    public static final void URB_9743(BaseObjectDef obj, byte[][] result) {
        o.g(obj, "obj");
        o.g(result, "result");
        int length = result.length;
        h0[] h0VarArr = new h0[length];
        for (int i16 = 0; i16 < length; i16++) {
            h0VarArr[i16] = new h0();
        }
        for (int i17 = 0; i17 < length; i17++) {
            l.a(result[i17], h0VarArr[i17]);
        }
        ((m) obj).e0(h0VarArr);
    }

    public static final void URB_A970(BaseObjectDef obj, byte[] bArr) {
        o.g(obj, "obj");
        ((m) obj).N0(bArr != null ? (g) l.a(bArr, new g()) : null);
    }

    public static final void URB_CF4D(BaseObjectDef obj, boolean z16) {
        o.g(obj, "obj");
        ((m) obj).a(z16);
    }

    public static final void URB_D761(BaseObjectDef obj, byte[] bArr) {
        o.g(obj, "obj");
        ((m) obj).X(bArr != null ? (b0) l.a(bArr, new b0()) : null);
    }

    public static final void URB_DF71(BaseObjectDef obj, byte[] bArr) {
        o.g(obj, "obj");
        ((m) obj).e1(bArr != null ? (h0) l.a(bArr, new h0()) : null);
    }

    public static final native void UR_2006(long j16, String str);

    public static final native void UR_2307(long j16, byte[] bArr);

    public static final native void UR_3AE4(long j16);

    public static final native void UR_4AC5(long j16, byte[] bArr);

    public static final native void UR_4FFC(long j16, byte[] bArr);

    public static final native void UR_5EBF(long j16, byte[] bArr);

    public static final native void UR_7710(long j16, byte[] bArr);

    public static final native void UR_9743(long ptr, byte[][] result);

    public static final native void UR_A970(long j16, byte[] bArr);

    public static final BaseObjectDef UR_C() {
        return new u01.n();
    }

    public static final native void UR_CF4D(long j16, boolean z16);

    public static final native void UR_D761(long j16, byte[] bArr);

    public static final native void UR_DF71(long j16, byte[] bArr);
}
