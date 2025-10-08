package urgen.ur_0025;

import b94.a5;
import b94.j0;
import b94.k0;
import b94.z3;
import com.tencent.tmassistantsdk.openSDK.OpenSDKTool4Assistant;
import com.tencent.unit_rc.BaseObjectDef;
import com.tencent.unit_rc.ByteBuffer;
import gf5.ad0;
import gf5.dc0;
import gf5.f00;
import gf5.h00;
import gf5.jb0;
import gf5.nc0;
import gf5.ub0;
import gf5.uc0;
import gf5.w00;
import gf5.x0;
import gf5.yc0;
import gf5.yz;
import gf5.zc0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b-\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\bL\u0010MJ\b\u0010\u0003\u001a\u00020\u0002H\u0007J\u0019\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0087 J\u001b\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u0006H\u0087 J\u0019\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\fH\u0087 J)\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0087 J1\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0011H\u0087 J)\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0006H\u0087 J\u0019\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006H\u0087 J\u001b\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0087 J\u0011\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 J\u0019\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u000fH\u0087 J\u0019\u0010 \u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004H\u0087 J&\u0010\"\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00110!H\u0087 \u00a2\u0006\u0004\b\"\u0010#J&\u0010$\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060!H\u0087 \u00a2\u0006\u0004\b$\u0010%J&\u0010&\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060!H\u0087 \u00a2\u0006\u0004\b&\u0010%J\u0019\u0010'\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006H\u0087 J\u0019\u0010(\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006H\u0087 J\u0019\u0010)\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006H\u0087 J\u001b\u0010*\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u0006H\u0087 J\u0019\u0010+\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0011H\u0087 J\u0019\u0010,\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006H\u0087 J\u001b\u0010-\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u0006H\u0087 J\u0019\u0010.\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006H\u0087 J\u0019\u0010/\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006H\u0087 J\u001b\u00100\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0087 J\u0018\u00102\u001a\u00020\u00062\u0006\u00101\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0007J\u001a\u00103\u001a\u00020\n2\u0006\u00101\u001a\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00010\u0006H\u0007J\u0018\u00104\u001a\u00020\n2\u0006\u00101\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\fH\u0007J(\u00105\u001a\u00020\n2\u0006\u00101\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0007J0\u00106\u001a\u00020\n2\u0006\u00101\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0011H\u0007J(\u00107\u001a\u00020\n2\u0006\u00101\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0006H\u0007J\u0018\u00108\u001a\u00020\n2\u0006\u00101\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0006H\u0007J\u001a\u00109\u001a\u00020\n2\u0006\u00101\u001a\u00020\u00022\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0007J\u0010\u0010:\u001a\u00020\n2\u0006\u00101\u001a\u00020\u0002H\u0007J\u0018\u0010;\u001a\u00020\n2\u0006\u00101\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u000fH\u0007J\u0018\u0010<\u001a\u00020\n2\u0006\u00101\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0004H\u0007J%\u0010=\u001a\u00020\n2\u0006\u00101\u001a\u00020\u00022\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00110!H\u0007\u00a2\u0006\u0004\b=\u0010>J%\u0010?\u001a\u00020\n2\u0006\u00101\u001a\u00020\u00022\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060!H\u0007\u00a2\u0006\u0004\b?\u0010@J%\u0010A\u001a\u00020\n2\u0006\u00101\u001a\u00020\u00022\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060!H\u0007\u00a2\u0006\u0004\bA\u0010@J\u0018\u0010B\u001a\u00020\n2\u0006\u00101\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0006H\u0007J\u0018\u0010C\u001a\u00020\n2\u0006\u00101\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0006H\u0007J\u0018\u0010D\u001a\u00020\n2\u0006\u00101\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0006H\u0007J\u001a\u0010E\u001a\u00020\n2\u0006\u00101\u001a\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00010\u0006H\u0007J\u0018\u0010F\u001a\u00020\n2\u0006\u00101\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0011H\u0007J\u0018\u0010G\u001a\u00020\n2\u0006\u00101\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0006H\u0007J\u001a\u0010H\u001a\u00020\n2\u0006\u00101\u001a\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00010\u0006H\u0007J\u0018\u0010I\u001a\u00020\n2\u0006\u00101\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0006H\u0007J\u0018\u0010J\u001a\u00020\n2\u0006\u00101\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0006H\u0007J\u001a\u0010K\u001a\u00020\n2\u0006\u00101\u001a\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0007\u00a8\u0006N"}, d2 = {"Lurgen/ur_0025/UR_5A77;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "UR_C", "", "ptr", "", "context", "UR_7963", "result", "Loh5/f0;", "UR_F6C6", "", "UR_CF4D", "succ", "", OpenSDKTool4Assistant.EXTRA_ERROR_CODE, "", OpenSDKTool4Assistant.EXTRA_ERROR_MSG, "UR_604E", "categoryId", "UR_F06E", "isSucceed", "playItem", "UR_31F6", "UR_4FFC", "Lcom/tencent/unit_rc/ByteBuffer;", "buffer", "UR_EF01", "UR_3AE4", "volume", "UR_4A42", "UR_CD67", "", "UR_427B", "(J[Ljava/lang/String;)V", "UR_58EE", "(J[[B)V", "UR_5740", "UR_D8DC", "UR_1C59", "UR_65FE", "UR_6FC3", "UR_2006", "UR_0158", "UR_48B2", "UR_9E85", "UR_EDC3", "UR_CCA0", "obj", "URB_7963", "URB_F6C6", "URB_CF4D", "URB_604E", "URB_F06E", "URB_31F6", "URB_4FFC", "URB_EF01", "URB_3AE4", "URB_4A42", "URB_CD67", "URB_427B", "(Lcom/tencent/unit_rc/BaseObjectDef;[Ljava/lang/String;)V", "URB_58EE", "(Lcom/tencent/unit_rc/BaseObjectDef;[[B)V", "URB_5740", "URB_D8DC", "URB_1C59", "URB_65FE", "URB_6FC3", "URB_2006", "URB_0158", "URB_48B2", "URB_9E85", "URB_EDC3", "URB_CCA0", "<init>", "()V", "aff_biz_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes15.dex */
public final class UR_5A77 {
    public static final UR_5A77 INSTANCE = new UR_5A77();

    private UR_5A77() {
    }

    public static final void URB_0158(BaseObjectDef obj, byte[] result) {
        o.g(obj, "obj");
        o.g(result, "result");
        ((j0) obj).C0((jb0) a5.d(result, new jb0()));
    }

    public static final void URB_1C59(BaseObjectDef obj, byte[] result) {
        o.g(obj, "obj");
        o.g(result, "result");
        ((j0) obj).N((f00) a5.d(result, new f00()));
    }

    public static final void URB_2006(BaseObjectDef obj, String result) {
        o.g(obj, "obj");
        o.g(result, "result");
        ((j0) obj).l(result);
    }

    public static final void URB_31F6(BaseObjectDef obj, boolean z16, String errorMsg, byte[] playItem) {
        o.g(obj, "obj");
        o.g(errorMsg, "errorMsg");
        o.g(playItem, "playItem");
        ((j0) obj).U0(z16, errorMsg, (dc0) a5.d(playItem, new dc0()));
    }

    public static final void URB_3AE4(BaseObjectDef obj) {
        o.g(obj, "obj");
        ((j0) obj).Void_Empty();
    }

    public static final void URB_427B(BaseObjectDef obj, String[] result) {
        o.g(obj, "obj");
        o.g(result, "result");
        ((j0) obj).Void_ListString(result);
    }

    public static final void URB_48B2(BaseObjectDef obj, byte[] bArr) {
        o.g(obj, "obj");
        ((j0) obj).p0(bArr != null ? (ub0) a5.b(bArr, new ub0()) : null);
    }

    public static final void URB_4A42(BaseObjectDef obj, int i16) {
        o.g(obj, "obj");
        ((j0) obj).f(i16);
    }

    public static final void URB_4FFC(BaseObjectDef obj, byte[] result) {
        o.g(obj, "obj");
        o.g(result, "result");
        ((j0) obj).d(result);
    }

    public static final void URB_5740(BaseObjectDef obj, byte[][] result) {
        o.g(obj, "obj");
        o.g(result, "result");
        int length = result.length;
        zc0[] zc0VarArr = new zc0[length];
        for (int i16 = 0; i16 < length; i16++) {
            zc0VarArr[i16] = new zc0();
        }
        a5.c(result, zc0VarArr);
        ((j0) obj).B(zc0VarArr);
    }

    public static final void URB_58EE(BaseObjectDef obj, byte[][] result) {
        o.g(obj, "obj");
        o.g(result, "result");
        int length = result.length;
        yc0[] yc0VarArr = new yc0[length];
        for (int i16 = 0; i16 < length; i16++) {
            yc0VarArr[i16] = new yc0();
        }
        a5.c(result, yc0VarArr);
        ((j0) obj).E(yc0VarArr);
    }

    public static final void URB_604E(BaseObjectDef obj, boolean z16, int i16, String errorMsg) {
        o.g(obj, "obj");
        o.g(errorMsg, "errorMsg");
        ((j0) obj).Y(z16, i16, errorMsg);
    }

    public static final void URB_65FE(BaseObjectDef obj, byte[] result) {
        o.g(obj, "obj");
        o.g(result, "result");
        ((j0) obj).H((h00) a5.d(result, new h00()));
    }

    public static final void URB_6FC3(BaseObjectDef obj, byte[] bArr) {
        o.g(obj, "obj");
        ((j0) obj).k1(bArr != null ? (w00) a5.b(bArr, new w00()) : null);
    }

    public static final byte[] URB_7963(BaseObjectDef obj, byte[] context) {
        o.g(obj, "obj");
        o.g(context, "context");
        byte[] byteArray = ((j0) obj).f0((uc0) a5.d(context, new uc0())).toByteArray();
        o.d(byteArray);
        return byteArray;
    }

    public static final void URB_9E85(BaseObjectDef obj, byte[] result) {
        o.g(obj, "obj");
        o.g(result, "result");
        ((j0) obj).i0((nc0) a5.d(result, new nc0()));
    }

    public static final void URB_CCA0(BaseObjectDef obj, BaseObjectDef baseObjectDef) {
        o.g(obj, "obj");
        ((j0) obj).E0((z3) baseObjectDef);
    }

    public static final void URB_CD67(BaseObjectDef obj, long j16) {
        o.g(obj, "obj");
        ((j0) obj).K(j16);
    }

    public static final void URB_CF4D(BaseObjectDef obj, boolean z16) {
        o.g(obj, "obj");
        ((j0) obj).a(z16);
    }

    public static final void URB_D8DC(BaseObjectDef obj, byte[] result) {
        o.g(obj, "obj");
        o.g(result, "result");
        ((j0) obj).z((yz) a5.d(result, new yz()));
    }

    public static final void URB_EDC3(BaseObjectDef obj, byte[] result) {
        o.g(obj, "obj");
        o.g(result, "result");
        ((j0) obj).C((ad0) a5.d(result, new ad0()));
    }

    public static final void URB_EF01(BaseObjectDef obj, ByteBuffer byteBuffer) {
        o.g(obj, "obj");
        ((j0) obj).P0(byteBuffer);
    }

    public static final void URB_F06E(BaseObjectDef obj, boolean z16, int i16, String errorMsg, String categoryId) {
        o.g(obj, "obj");
        o.g(errorMsg, "errorMsg");
        o.g(categoryId, "categoryId");
        ((j0) obj).I0(z16, i16, errorMsg, categoryId);
    }

    public static final void URB_F6C6(BaseObjectDef obj, byte[] bArr) {
        o.g(obj, "obj");
        ((j0) obj).s(bArr != null ? (x0) a5.b(bArr, new x0()) : null);
    }

    public static final native void UR_0158(long j16, byte[] bArr);

    public static final native void UR_1C59(long j16, byte[] bArr);

    public static final native void UR_2006(long j16, String str);

    public static final native void UR_31F6(long j16, boolean z16, String str, byte[] bArr);

    public static final native void UR_3AE4(long j16);

    public static final native void UR_427B(long ptr, String[] result);

    public static final native void UR_48B2(long j16, byte[] bArr);

    public static final native void UR_4A42(long j16, int i16);

    public static final native void UR_4FFC(long j16, byte[] bArr);

    public static final native void UR_5740(long ptr, byte[][] result);

    public static final native void UR_58EE(long ptr, byte[][] result);

    public static final native void UR_604E(long j16, boolean z16, int i16, String str);

    public static final native void UR_65FE(long j16, byte[] bArr);

    public static final native void UR_6FC3(long j16, byte[] bArr);

    public static final native byte[] UR_7963(long ptr, byte[] context);

    public static final native void UR_9E85(long j16, byte[] bArr);

    public static final BaseObjectDef UR_C() {
        return new k0();
    }

    public static final native void UR_CCA0(long j16, BaseObjectDef baseObjectDef);

    public static final native void UR_CD67(long j16, long j17);

    public static final native void UR_CF4D(long j16, boolean z16);

    public static final native void UR_D8DC(long j16, byte[] bArr);

    public static final native void UR_EDC3(long j16, byte[] bArr);

    public static final native void UR_EF01(long j16, ByteBuffer byteBuffer);

    public static final native void UR_F06E(long j16, boolean z16, int i16, String str, String str2);

    public static final native void UR_F6C6(long j16, byte[] bArr);
}
