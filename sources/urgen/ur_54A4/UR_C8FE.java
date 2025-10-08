package urgen.ur_54A4;

import com.tencent.unit_rc.BaseObjectDef;
import gf5.po;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import n53.f0;
import n53.l1;
import n53.m1;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\r\u0010\u000eJ\b\u0010\u0003\u001a\u00020\u0002H\u0007J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0087 J$\u0010\f\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0007\u00a8\u0006\u000f"}, d2 = {"Lurgen/ur_54A4/UR_C8FE;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "UR_C", "", "ptr", "", "oldReddotInfo", "newReddotInfo", "Loh5/f0;", "UR_0A45", "obj", "URB_0A45", "<init>", "()V", "aff_biz_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class UR_C8FE {
    public static final UR_C8FE INSTANCE = new UR_C8FE();

    private UR_C8FE() {
    }

    public static final void URB_0A45(BaseObjectDef obj, byte[] bArr, byte[] bArr2) {
        o.g(obj, "obj");
        ((l1) obj).O0(bArr != null ? (po) f0.b(bArr, new po()) : null, bArr2 != null ? (po) f0.b(bArr2, new po()) : null);
    }

    public static final native void UR_0A45(long j16, byte[] bArr, byte[] bArr2);

    public static final BaseObjectDef UR_C() {
        return new m1();
    }
}
