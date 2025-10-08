package wi5;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import kk5.d3;
import kk5.v2;
import ti5.x1;

/* loaded from: classes14.dex */
public abstract class g extends v implements ti5.r1 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(ui5.k kVar) {
        super(kVar, sj5.i.f356884d);
        if (kVar != null) {
        } else {
            v(0);
            throw null;
        }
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
            case 11:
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
            case 11:
                i17 = 2;
                break;
            default:
                i17 = 3;
                break;
        }
        Object[] objArr = new Object[i17];
        switch (i16) {
            case 2:
                objArr[0] = TPReportKeys.PlayerStep.PLAYER_TRACK_NAME;
                break;
            case 3:
                objArr[0] = "substitutor";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractReceiverParameterDescriptor";
                break;
            default:
                objArr[0] = "annotations";
                break;
        }
        switch (i16) {
            case 4:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 5:
                objArr[1] = "getTypeParameters";
                break;
            case 6:
                objArr[1] = "getType";
                break;
            case 7:
                objArr[1] = "getValueParameters";
                break;
            case 8:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 9:
                objArr[1] = "getVisibility";
                break;
            case 10:
                objArr[1] = "getOriginal";
                break;
            case 11:
                objArr[1] = "getSource";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractReceiverParameterDescriptor";
                break;
        }
        switch (i16) {
            case 3:
                objArr[2] = "substitute";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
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
            case 11:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // ti5.m
    public Object D(ti5.o oVar, Object obj) {
        return oVar.f(this, obj);
    }

    @Override // ti5.b
    public List V() {
        List listEmptyList = Collections.emptyList();
        if (listEmptyList != null) {
            return listEmptyList;
        }
        v(7);
        throw null;
    }

    @Override // ti5.b
    public ti5.r1 Y() {
        return null;
    }

    @Override // wi5.v, ti5.m
    public ti5.b a() {
        return this;
    }

    @Override // ti5.b
    public ti5.r1 a0() {
        return null;
    }

    @Override // ti5.b
    public kk5.o0 getReturnType() {
        return getType();
    }

    @Override // ti5.p
    public x1 getSource() {
        return x1.f364928a;
    }

    @Override // ti5.k2
    public kk5.o0 getType() {
        kk5.o0 type = getValue().getType();
        if (type != null) {
            return type;
        }
        v(6);
        throw null;
    }

    @Override // ti5.b
    public List getTypeParameters() {
        List listEmptyList = Collections.emptyList();
        if (listEmptyList != null) {
            return listEmptyList;
        }
        v(5);
        throw null;
    }

    @Override // ti5.q, ti5.r0
    public ti5.g0 getVisibility() {
        ti5.g0 g0Var = ti5.f0.f364870f;
        if (g0Var != null) {
            return g0Var;
        }
        v(9);
        throw null;
    }

    @Override // ti5.b
    public boolean h0() {
        return false;
    }

    @Override // ti5.b
    public Collection i() {
        Set setEmptySet = Collections.emptySet();
        if (setEmptySet != null) {
            return setEmptySet;
        }
        v(8);
        throw null;
    }

    @Override // ti5.a2
    /* renamed from: i0, reason: merged with bridge method [inline-methods] */
    public ti5.r1 d(v2 v2Var) {
        if (v2Var == null) {
            v(3);
            throw null;
        }
        if (v2Var.h()) {
            return this;
        }
        kk5.o0 o0VarK = e() instanceof ti5.g ? v2Var.k(getType(), d3.f291136h) : v2Var.k(getType(), d3.f291134f);
        if (o0VarK == null) {
            return null;
        }
        return o0VarK == getType() ? this : new i1(e(), new ek5.i(o0VarK), getAnnotations());
    }

    @Override // wi5.v, ti5.m
    public ti5.m a() {
        return this;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(ui5.k kVar, sj5.g gVar) {
        super(kVar, gVar);
        if (kVar == null) {
            v(1);
            throw null;
        }
        if (gVar != null) {
        } else {
            v(2);
            throw null;
        }
    }
}
