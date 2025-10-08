package wi5;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.Collections;
import java.util.List;
import kk5.q2;
import kk5.v2;

/* loaded from: classes14.dex */
public abstract class e extends s0 {

    /* renamed from: d, reason: collision with root package name */
    public final sj5.g f392285d;

    /* renamed from: e, reason: collision with root package name */
    public final jk5.x f392286e;

    /* renamed from: f, reason: collision with root package name */
    public final jk5.x f392287f;

    /* renamed from: g, reason: collision with root package name */
    public final jk5.x f392288g;

    public e(jk5.c0 c0Var, sj5.g gVar) {
        if (c0Var == null) {
            i0(0);
            throw null;
        }
        if (gVar == null) {
            i0(1);
            throw null;
        }
        this.f392285d = gVar;
        jk5.u uVar = (jk5.u) c0Var;
        this.f392286e = uVar.b(new b(this));
        this.f392287f = uVar.b(new c(this));
        this.f392288g = uVar.b(new d(this));
    }

    public static /* synthetic */ void i0(int i16) {
        String str = (i16 == 2 || i16 == 3 || i16 == 4 || i16 == 5 || i16 == 6 || i16 == 9 || i16 == 12 || i16 == 14 || i16 == 16 || i16 == 17 || i16 == 19 || i16 == 20) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i16 == 2 || i16 == 3 || i16 == 4 || i16 == 5 || i16 == 6 || i16 == 9 || i16 == 12 || i16 == 14 || i16 == 16 || i16 == 17 || i16 == 19 || i16 == 20) ? 2 : 3];
        switch (i16) {
            case 1:
                objArr[0] = TPReportKeys.PlayerStep.PLAYER_TRACK_NAME;
                break;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            case 17:
            case 19:
            case 20:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractClassDescriptor";
                break;
            case 7:
            case 13:
                objArr[0] = "typeArguments";
                break;
            case 8:
            case 11:
                objArr[0] = "kotlinTypeRefiner";
                break;
            case 10:
            case 15:
                objArr[0] = "typeSubstitution";
                break;
            case 18:
                objArr[0] = "substitutor";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        if (i16 == 2) {
            objArr[1] = "getName";
        } else if (i16 == 3) {
            objArr[1] = "getOriginal";
        } else if (i16 == 4) {
            objArr[1] = "getUnsubstitutedInnerClassesScope";
        } else if (i16 == 5) {
            objArr[1] = "getThisAsReceiverParameter";
        } else if (i16 == 6) {
            objArr[1] = "getContextReceivers";
        } else if (i16 == 9 || i16 == 12 || i16 == 14 || i16 == 16) {
            objArr[1] = "getMemberScope";
        } else if (i16 == 17) {
            objArr[1] = "getUnsubstitutedMemberScope";
        } else if (i16 == 19) {
            objArr[1] = "substitute";
        } else if (i16 != 20) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractClassDescriptor";
        } else {
            objArr[1] = "getDefaultType";
        }
        switch (i16) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            case 17:
            case 19:
            case 20:
                break;
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
                objArr[2] = "getMemberScope";
                break;
            case 18:
                objArr[2] = "substitute";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i16 != 2 && i16 != 3 && i16 != 4 && i16 != 5 && i16 != 6 && i16 != 9 && i16 != 12 && i16 != 14 && i16 != 16 && i16 != 17 && i16 != 19 && i16 != 20) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // ti5.g
    public dk5.s A() {
        dk5.s sVar = (dk5.s) ((jk5.o) this.f392287f).invoke();
        if (sVar != null) {
            return sVar;
        }
        i0(4);
        throw null;
    }

    @Override // ti5.g
    public dk5.s B() {
        ak5.f.i(wj5.i.d(this));
        dk5.s sVarN = N(lk5.k.f298619a);
        if (sVarN != null) {
            return sVarN;
        }
        i0(17);
        throw null;
    }

    @Override // ti5.m
    public Object D(ti5.o oVar, Object obj) {
        return oVar.e(this, obj);
    }

    @Override // ti5.g
    public dk5.s H(q2 q2Var) {
        if (q2Var == null) {
            i0(15);
            throw null;
        }
        ak5.f.i(wj5.i.d(this));
        dk5.s sVarV = v(q2Var, lk5.k.f298619a);
        if (sVarV != null) {
            return sVarV;
        }
        i0(16);
        throw null;
    }

    @Override // ti5.g
    public ti5.r1 O() {
        ti5.r1 r1Var = (ti5.r1) ((jk5.o) this.f392288g).invoke();
        if (r1Var != null) {
            return r1Var;
        }
        i0(5);
        throw null;
    }

    @Override // wi5.s0, ti5.g, ti5.m
    public ti5.g a() {
        return this;
    }

    @Override // ti5.g
    public List e0() {
        List listEmptyList = Collections.emptyList();
        if (listEmptyList != null) {
            return listEmptyList;
        }
        i0(6);
        throw null;
    }

    @Override // ti5.x0
    public sj5.g getName() {
        sj5.g gVar = this.f392285d;
        if (gVar != null) {
            return gVar;
        }
        i0(2);
        throw null;
    }

    @Override // ti5.g, ti5.j
    public kk5.z0 k() {
        kk5.z0 z0Var = (kk5.z0) ((jk5.o) this.f392286e).invoke();
        if (z0Var != null) {
            return z0Var;
        }
        i0(20);
        throw null;
    }

    @Override // ti5.a2
    /* renamed from: s0, reason: merged with bridge method [inline-methods] */
    public ti5.g d(v2 v2Var) {
        if (v2Var != null) {
            return v2Var.h() ? this : new r0(this, v2Var);
        }
        i0(18);
        throw null;
    }

    @Override // wi5.s0
    public dk5.s v(q2 q2Var, lk5.l lVar) {
        if (q2Var == null) {
            i0(10);
            throw null;
        }
        if (lVar == null) {
            i0(11);
            throw null;
        }
        if (!q2Var.e()) {
            return new dk5.c0(N(lVar), v2.e(q2Var));
        }
        dk5.s sVarN = N(lVar);
        if (sVarN != null) {
            return sVarN;
        }
        i0(12);
        throw null;
    }

    @Override // wi5.s0, ti5.g, ti5.m
    public ti5.j a() {
        return this;
    }

    @Override // wi5.s0, ti5.m
    public ti5.m a() {
        return this;
    }
}
