package wi5;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import ti5.x1;

/* loaded from: classes14.dex */
public abstract class u1 extends t1 {

    /* renamed from: i, reason: collision with root package name */
    public final boolean f392435i;

    /* renamed from: m, reason: collision with root package name */
    public jk5.y f392436m;

    /* renamed from: n, reason: collision with root package name */
    public di5.a f392437n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(ti5.m mVar, ui5.k kVar, sj5.g gVar, kk5.o0 o0Var, boolean z16, x1 x1Var) {
        super(mVar, kVar, gVar, o0Var, x1Var);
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
        this.f392435i = z16;
    }

    public static /* synthetic */ void v(int i16) {
        Object[] objArr = new Object[3];
        if (i16 == 1) {
            objArr[0] = "annotations";
        } else if (i16 == 2) {
            objArr[0] = TPReportKeys.PlayerStep.PLAYER_TRACK_NAME;
        } else if (i16 == 3) {
            objArr[0] = oa.b.SOURCE;
        } else if (i16 == 4 || i16 == 5) {
            objArr[0] = "compileTimeInitializerFactory";
        } else {
            objArr[0] = "containingDeclaration";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorWithInitializerImpl";
        if (i16 == 4) {
            objArr[2] = "setCompileTimeInitializerFactory";
        } else if (i16 != 5) {
            objArr[2] = "<init>";
        } else {
            objArr[2] = "setCompileTimeInitializer";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    @Override // ti5.m2
    public yj5.g n0() {
        jk5.y yVar = this.f392436m;
        if (yVar != null) {
            return (yj5.g) yVar.invoke();
        }
        return null;
    }

    public void s0(jk5.y yVar, di5.a aVar) {
        if (aVar == null) {
            v(5);
            throw null;
        }
        this.f392437n = aVar;
        if (yVar == null) {
            yVar = (jk5.y) aVar.invoke();
        }
        this.f392436m = yVar;
    }

    @Override // ti5.m2
    public boolean x() {
        return this.f392435i;
    }
}
