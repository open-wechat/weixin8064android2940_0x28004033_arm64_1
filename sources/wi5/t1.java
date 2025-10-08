package wi5;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.Collections;
import java.util.List;
import ti5.m2;
import ti5.x1;

/* loaded from: classes14.dex */
public abstract class t1 extends w implements m2 {

    /* renamed from: h */
    public kk5.o0 f392429h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(ti5.m mVar, ui5.k kVar, sj5.g gVar, kk5.o0 o0Var, x1 x1Var) {
        super(mVar, kVar, gVar, x1Var);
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
        this.f392429h = o0Var;
    }

    public static /* synthetic */ void v(int i16) {
        String str;
        int i17;
        switch (i16) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i16) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                i17 = 2;
                break;
            default:
                i17 = 3;
                break;
        }
        Object[] objArr = new Object[i17];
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
            case 7:
            case 8:
            case 9:
            case 10:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorImpl";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i16) {
            case 4:
                objArr[1] = "getType";
                break;
            case 5:
                objArr[1] = "getOriginal";
                break;
            case 6:
                objArr[1] = "getValueParameters";
                break;
            case 7:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 8:
                objArr[1] = "getTypeParameters";
                break;
            case 9:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 10:
                objArr[1] = "getReturnType";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorImpl";
                break;
        }
        switch (i16) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i16) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // ti5.b
    public List V() {
        List listEmptyList = Collections.emptyList();
        if (listEmptyList != null) {
            return listEmptyList;
        }
        v(6);
        throw null;
    }

    public ti5.r1 Y() {
        return null;
    }

    public ti5.r1 a0() {
        return null;
    }

    public kk5.o0 getReturnType() {
        kk5.o0 type = getType();
        if (type != null) {
            return type;
        }
        v(10);
        throw null;
    }

    @Override // ti5.k2
    public kk5.o0 getType() {
        kk5.o0 o0Var = this.f392429h;
        if (o0Var != null) {
            return o0Var;
        }
        v(4);
        throw null;
    }

    public List getTypeParameters() {
        List listEmptyList = Collections.emptyList();
        if (listEmptyList != null) {
            return listEmptyList;
        }
        v(8);
        throw null;
    }

    public boolean h0() {
        return false;
    }
}
