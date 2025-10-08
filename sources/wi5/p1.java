package wi5;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.List;
import kk5.d3;
import ti5.b2;
import ti5.c2;
import ti5.e2;
import ti5.x1;

/* loaded from: classes14.dex */
public class p1 extends q {

    /* renamed from: q */
    public final List f392397q;

    /* renamed from: r */
    public boolean f392398r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(ti5.m mVar, ui5.k kVar, boolean z16, d3 d3Var, sj5.g gVar, int i16, x1 x1Var, di5.l lVar, c2 c2Var, jk5.c0 c0Var) {
        super(c0Var, mVar, kVar, gVar, d3Var, z16, i16, x1Var, c2Var);
        if (mVar == null) {
            v(19);
            throw null;
        }
        if (kVar == null) {
            v(20);
            throw null;
        }
        if (d3Var == null) {
            v(21);
            throw null;
        }
        if (gVar == null) {
            v(22);
            throw null;
        }
        if (x1Var == null) {
            v(23);
            throw null;
        }
        if (c2Var == null) {
            v(24);
            throw null;
        }
        if (c0Var == null) {
            v(25);
            throw null;
        }
        this.f392397q = new ArrayList(1);
        this.f392398r = false;
    }

    public static /* synthetic */ void v(int i16) {
        String str = (i16 == 5 || i16 == 28) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i16 == 5 || i16 == 28) ? 2 : 3];
        switch (i16) {
            case 1:
            case 7:
            case 13:
            case 20:
                objArr[0] = "annotations";
                break;
            case 2:
            case 8:
            case 14:
            case 21:
                objArr[0] = "variance";
                break;
            case 3:
            case 9:
            case 15:
            case 22:
                objArr[0] = TPReportKeys.PlayerStep.PLAYER_TRACK_NAME;
                break;
            case 4:
            case 11:
            case 18:
            case 25:
                objArr[0] = "storageManager";
                break;
            case 5:
            case 28:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeParameterDescriptorImpl";
                break;
            case 6:
            case 12:
            case 19:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 10:
            case 16:
            case 23:
                objArr[0] = oa.b.SOURCE;
                break;
            case 17:
                objArr[0] = "supertypeLoopsResolver";
                break;
            case 24:
                objArr[0] = "supertypeLoopsChecker";
                break;
            case 26:
                objArr[0] = "bound";
                break;
            case 27:
                objArr[0] = "type";
                break;
        }
        if (i16 == 5) {
            objArr[1] = "createWithDefaultBound";
        } else if (i16 != 28) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeParameterDescriptorImpl";
        } else {
            objArr[1] = "resolveUpperBounds";
        }
        switch (i16) {
            case 5:
            case 28:
                break;
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
                objArr[2] = "createForFurtherModification";
                break;
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
                objArr[2] = "<init>";
                break;
            case 26:
                objArr[2] = "addUpperBound";
                break;
            case 27:
                objArr[2] = "reportSupertypeLoopError";
                break;
            default:
                objArr[2] = "createWithDefaultBound";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i16 != 5 && i16 != 28) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static p1 w0(ti5.m mVar, ui5.k kVar, boolean z16, d3 d3Var, sj5.g gVar, int i16, x1 x1Var, jk5.c0 c0Var) {
        if (mVar == null) {
            v(6);
            throw null;
        }
        if (kVar == null) {
            v(7);
            throw null;
        }
        if (d3Var == null) {
            v(8);
            throw null;
        }
        if (gVar == null) {
            v(9);
            throw null;
        }
        if (x1Var == null) {
            v(10);
            throw null;
        }
        if (c0Var == null) {
            v(11);
            throw null;
        }
        b2 b2Var = b2.f364852a;
        if (mVar == null) {
            v(12);
            throw null;
        }
        if (kVar == null) {
            v(13);
            throw null;
        }
        if (d3Var == null) {
            v(14);
            throw null;
        }
        if (gVar == null) {
            v(15);
            throw null;
        }
        if (x1Var == null) {
            v(16);
            throw null;
        }
        if (c0Var != null) {
            return new p1(mVar, kVar, z16, d3Var, gVar, i16, x1Var, null, b2Var, c0Var);
        }
        v(18);
        throw null;
    }

    public static e2 x0(ti5.m mVar, ui5.k kVar, boolean z16, d3 d3Var, sj5.g gVar, int i16, jk5.c0 c0Var) {
        if (mVar == null) {
            v(0);
            throw null;
        }
        if (kVar == null) {
            v(1);
            throw null;
        }
        if (d3Var == null) {
            v(2);
            throw null;
        }
        if (gVar == null) {
            v(3);
            throw null;
        }
        if (c0Var == null) {
            v(4);
            throw null;
        }
        p1 p1VarW0 = w0(mVar, kVar, z16, d3Var, gVar, i16, x1.f364928a, c0Var);
        kk5.z0 z0VarN = ak5.f.e(mVar).n();
        if (z0VarN == null) {
            v(26);
            throw null;
        }
        p1VarW0.v0();
        if (!kk5.s0.a(z0VarN)) {
            ((ArrayList) p1VarW0.f392397q).add(z0VarN);
        }
        p1VarW0.v0();
        p1VarW0.f392398r = true;
        return p1VarW0;
    }

    @Override // wi5.q
    public List u0() {
        if (!this.f392398r) {
            throw new IllegalStateException("Type parameter descriptor is not initialized: " + y0());
        }
        List list = this.f392397q;
        if (list != null) {
            return list;
        }
        v(28);
        throw null;
    }

    public final void v0() {
        if (this.f392398r) {
            throw new IllegalStateException("Type parameter descriptor is already initialized: " + y0());
        }
    }

    public final String y0() {
        return getName() + " declared in " + wj5.i.g(e());
    }
}
