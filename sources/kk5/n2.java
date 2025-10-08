package kk5;

/* loaded from: classes14.dex */
public class n2 extends m2 {

    /* renamed from: a, reason: collision with root package name */
    public final d3 f291191a;

    /* renamed from: b, reason: collision with root package name */
    public final o0 f291192b;

    public n2(d3 d3Var, o0 o0Var) {
        if (d3Var == null) {
            d(0);
            throw null;
        }
        if (o0Var == null) {
            d(1);
            throw null;
        }
        this.f291191a = d3Var;
        this.f291192b = o0Var;
    }

    public static /* synthetic */ void d(int i16) {
        String str = (i16 == 4 || i16 == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i16 == 4 || i16 == 5) ? 2 : 3];
        switch (i16) {
            case 1:
            case 2:
            case 3:
                objArr[0] = "type";
                break;
            case 4:
            case 5:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl";
                break;
            case 6:
                objArr[0] = "kotlinTypeRefiner";
                break;
            default:
                objArr[0] = "projection";
                break;
        }
        if (i16 == 4) {
            objArr[1] = "getProjectionKind";
        } else if (i16 != 5) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl";
        } else {
            objArr[1] = "getType";
        }
        if (i16 == 3) {
            objArr[2] = "replaceType";
        } else if (i16 != 4 && i16 != 5) {
            if (i16 != 6) {
                objArr[2] = "<init>";
            } else {
                objArr[2] = "refine";
            }
        }
        String str2 = String.format(str, objArr);
        if (i16 != 4 && i16 != 5) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // kk5.l2
    public boolean a() {
        return false;
    }

    @Override // kk5.l2
    public d3 b() {
        d3 d3Var = this.f291191a;
        if (d3Var != null) {
            return d3Var;
        }
        d(4);
        throw null;
    }

    @Override // kk5.l2
    public l2 c(lk5.l lVar) {
        if (lVar != null) {
            return new n2(this.f291191a, lVar.a(this.f291192b));
        }
        d(6);
        throw null;
    }

    @Override // kk5.l2
    public o0 getType() {
        o0 o0Var = this.f291192b;
        if (o0Var != null) {
            return o0Var;
        }
        d(5);
        throw null;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public n2(o0 o0Var) {
        this(d3.f291134f, o0Var);
        if (o0Var != null) {
        } else {
            d(2);
            throw null;
        }
    }
}
