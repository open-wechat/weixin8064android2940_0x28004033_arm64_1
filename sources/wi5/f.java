package wi5;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import kk5.d3;
import ti5.c2;
import ti5.x1;

/* loaded from: classes14.dex */
public abstract class f extends q {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(jk5.c0 c0Var, ti5.m mVar, ui5.k kVar, sj5.g gVar, d3 d3Var, boolean z16, int i16, x1 x1Var, c2 c2Var) {
        super(c0Var, mVar, kVar, gVar, d3Var, z16, i16, x1Var, c2Var);
        if (c0Var == null) {
            v(0);
            throw null;
        }
        if (mVar == null) {
            v(1);
            throw null;
        }
        if (kVar == null) {
            v(2);
            throw null;
        }
        if (gVar == null) {
            v(3);
            throw null;
        }
        if (d3Var == null) {
            v(4);
            throw null;
        }
        if (x1Var == null) {
            v(5);
            throw null;
        }
        if (c2Var != null) {
        } else {
            v(6);
            throw null;
        }
    }

    public static /* synthetic */ void v(int i16) {
        Object[] objArr = new Object[3];
        switch (i16) {
            case 1:
                objArr[0] = "containingDeclaration";
                break;
            case 2:
                objArr[0] = "annotations";
                break;
            case 3:
                objArr[0] = TPReportKeys.PlayerStep.PLAYER_TRACK_NAME;
                break;
            case 4:
                objArr[0] = "variance";
                break;
            case 5:
                objArr[0] = oa.b.SOURCE;
                break;
            case 6:
                objArr[0] = "supertypeLoopChecker";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractLazyTypeParameterDescriptor";
        objArr[2] = "<init>";
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    @Override // wi5.v
    public String toString() {
        Object[] objArr = new Object[3];
        String str = "";
        objArr[0] = this.f392400i ? "reified " : "";
        if (r() != d3.f291134f) {
            str = r() + " ";
        }
        objArr[1] = str;
        objArr[2] = getName();
        return String.format("%s%s%s", objArr);
    }
}
