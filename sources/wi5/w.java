package wi5;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import ti5.x1;

/* loaded from: classes14.dex */
public abstract class w extends v implements ti5.n {

    /* renamed from: f */
    public final ti5.m f392440f;

    /* renamed from: g */
    public final x1 f392441g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(ti5.m mVar, ui5.k kVar, sj5.g gVar, x1 x1Var) {
        super(kVar, gVar);
        if (mVar == null) {
            v(0);
            throw null;
        }
        if (kVar == null) {
            v(1);
            throw null;
        }
        if (gVar == null) {
            v(2);
            throw null;
        }
        if (x1Var == null) {
            v(3);
            throw null;
        }
        this.f392440f = mVar;
        this.f392441g = x1Var;
    }

    public static /* synthetic */ void v(int i16) {
        String str = (i16 == 4 || i16 == 5 || i16 == 6) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i16 == 4 || i16 == 5 || i16 == 6) ? 2 : 3];
        switch (i16) {
            case 1:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = TPReportKeys.PlayerStep.PLAYER_TRACK_NAME;
                break;
            case 3:
                objArr[0] = oa.b.SOURCE;
                break;
            case 4:
            case 5:
            case 6:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorNonRootImpl";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        if (i16 == 4) {
            objArr[1] = "getOriginal";
        } else if (i16 == 5) {
            objArr[1] = "getContainingDeclaration";
        } else if (i16 != 6) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorNonRootImpl";
        } else {
            objArr[1] = "getSource";
        }
        if (i16 != 4 && i16 != 5 && i16 != 6) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i16 != 4 && i16 != 5 && i16 != 6) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public ti5.m e() {
        ti5.m mVar = this.f392440f;
        if (mVar != null) {
            return mVar;
        }
        v(5);
        throw null;
    }

    public x1 getSource() {
        x1 x1Var = this.f392441g;
        if (x1Var != null) {
            return x1Var;
        }
        v(6);
        throw null;
    }

    @Override // wi5.v, ti5.m
    /* renamed from: i0 */
    public ti5.p a() {
        return this;
    }
}
