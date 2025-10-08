package urgen.ur_54A4;

import com.tencent.unit_rc.BaseObjectDef;
import di5.l;
import di5.p;
import gf5.ew;
import gf5.po;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import n53.a;
import n53.b;
import n53.f0;
import n53.k;
import n53.n;
import n53.q;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0012\u0010\u0013J\b\u0010\u0003\u001a\u00020\u0002H\u0007J\u0011\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 J5\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H\u0087 J\u0010\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0002H\u0007J4\u0010\u0011\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H\u0007\u00a8\u0006\u0014"}, d2 = {"Lurgen/ur_54A4/UR_9932;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "UR_C", "", "ptr", "", "UR_0A4A", "", "redDotInfo", "cacheResult", "onSuccess", "onFail", "Loh5/f0;", "UR_B3AC", "obj", "URB_0A4A", "URB_B3AC", "<init>", "()V", "aff_biz_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class UR_9932 {
    public static final UR_9932 INSTANCE = new UR_9932();

    private UR_9932() {
    }

    public static final String URB_0A4A(BaseObjectDef obj) {
        o.g(obj, "obj");
        return ((a) obj).h1();
    }

    public static final void URB_B3AC(BaseObjectDef obj, byte[] bArr, byte[] bArr2, BaseObjectDef onSuccess, BaseObjectDef onFail) {
        l oVar;
        p nVar;
        o.g(obj, "obj");
        o.g(onSuccess, "onSuccess");
        o.g(onFail, "onFail");
        po poVar = bArr != null ? (po) f0.b(bArr, new po()) : null;
        ew ewVar = bArr2 != null ? (ew) f0.b(bArr2, new ew()) : null;
        n53.p pVar = q.f308980h;
        k kVar = (k) onSuccess;
        if (!(kVar instanceof q) || (oVar = ((q) kVar).f308984g) == null) {
            oVar = new n53.o(kVar);
        }
        k kVar2 = (k) onFail;
        if (!(kVar2 instanceof q) || (nVar = ((q) kVar2).f308983f) == null) {
            nVar = new n(kVar2);
        }
        ((a) obj).r(poVar, ewVar, oVar, nVar);
    }

    public static final native String UR_0A4A(long ptr);

    public static final native void UR_B3AC(long j16, byte[] bArr, byte[] bArr2, BaseObjectDef baseObjectDef, BaseObjectDef baseObjectDef2);

    public static final BaseObjectDef UR_C() {
        return new b();
    }
}
