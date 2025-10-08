package urgen.ur_E2DE;

import com.tencent.unit_rc.BaseObjectDef;
import et1.b0;
import et1.c0;
import et1.i;
import gf5.a5;
import gf5.d5;
import gf5.d6;
import gf5.e6;
import gf5.i6;
import gf5.z4;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b \u0010!J\b\u0010\u0003\u001a\u00020\u0002H\u0007J\u0019\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0087 J\u0019\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\nH\u0087 J\u0019\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\nH\u0087 J\u0019\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\nH\u0087 J!\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\nH\u0087 J\u0019\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\nH\u0087 J&\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0087 \u00a2\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0007J\u0018\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\nH\u0007J\u0018\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\nH\u0007J\u0018\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\nH\u0007J \u0010\u001c\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\nH\u0007J\u0018\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\nH\u0007J%\u0010\u001e\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0007\u00a2\u0006\u0004\b\u001e\u0010\u001f\u00a8\u0006\""}, d2 = {"Lurgen/ur_E2DE/UR_5A77;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "UR_C", "", "ptr", "", "result", "Loh5/f0;", "UR_CF4D", "", "UR_9892", "UR_D10F", "UR_D64E", "", "type", "info", "UR_F4A0", "UR_8E85", "", "", "UR_427B", "(J[Ljava/lang/String;)V", "obj", "URB_CF4D", "URB_9892", "URB_D10F", "URB_D64E", "URB_F4A0", "URB_8E85", "URB_427B", "(Lcom/tencent/unit_rc/BaseObjectDef;[Ljava/lang/String;)V", "<init>", "()V", "urgen_iam_feat_ecs_core_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class UR_5A77 {
    public static final UR_5A77 INSTANCE = new UR_5A77();

    private UR_5A77() {
    }

    public static final void URB_427B(BaseObjectDef obj, String[] result) {
        o.g(obj, "obj");
        o.g(result, "result");
        ((b0) obj).Void_ListString(result);
    }

    public static final void URB_8E85(BaseObjectDef obj, byte[] result) {
        o.g(obj, "obj");
        o.g(result, "result");
        ((b0) obj).t0((i6) i.a(result, new i6()));
    }

    public static final void URB_9892(BaseObjectDef obj, byte[] result) {
        o.g(obj, "obj");
        o.g(result, "result");
        ((b0) obj).o1((z4) i.a(result, new z4()));
    }

    public static final void URB_CF4D(BaseObjectDef obj, boolean z16) {
        o.g(obj, "obj");
        ((b0) obj).a(z16);
    }

    public static final void URB_D10F(BaseObjectDef obj, byte[] result) {
        o.g(obj, "obj");
        o.g(result, "result");
        ((b0) obj).x0((a5) i.a(result, new a5()));
    }

    public static final void URB_D64E(BaseObjectDef obj, byte[] result) {
        o.g(obj, "obj");
        o.g(result, "result");
        ((b0) obj).J((d5) i.a(result, new d5()));
    }

    public static final void URB_F4A0(BaseObjectDef obj, int i16, byte[] info) {
        o.g(obj, "obj");
        o.g(info, "info");
        e6 e6VarA = e6.a(i16);
        d6 d6Var = (d6) i.a(info, new d6());
        o.d(e6VarA);
        ((b0) obj).S0(e6VarA, d6Var);
    }

    public static final native void UR_427B(long ptr, String[] result);

    public static final native void UR_8E85(long j16, byte[] bArr);

    public static final native void UR_9892(long j16, byte[] bArr);

    public static final BaseObjectDef UR_C() {
        return new c0();
    }

    public static final native void UR_CF4D(long j16, boolean z16);

    public static final native void UR_D10F(long j16, byte[] bArr);

    public static final native void UR_D64E(long j16, byte[] bArr);

    public static final native void UR_F4A0(long j16, int i16, byte[] bArr);
}
