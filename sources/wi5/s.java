package wi5;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import ti5.x1;

/* loaded from: classes14.dex */
public abstract class s extends e {

    /* renamed from: h, reason: collision with root package name */
    public final ti5.m f392414h;

    /* renamed from: i, reason: collision with root package name */
    public final x1 f392415i;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f392416m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(jk5.c0 c0Var, ti5.m mVar, sj5.g gVar, x1 x1Var, boolean z16) {
        super(c0Var, gVar);
        if (c0Var == null) {
            i0(0);
            throw null;
        }
        if (mVar == null) {
            i0(1);
            throw null;
        }
        if (gVar == null) {
            i0(2);
            throw null;
        }
        if (x1Var == null) {
            i0(3);
            throw null;
        }
        this.f392414h = mVar;
        this.f392415i = x1Var;
        this.f392416m = z16;
    }

    public static /* synthetic */ void i0(int i16) {
        String str = (i16 == 4 || i16 == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i16 == 4 || i16 == 5) ? 2 : 3];
        if (i16 == 1) {
            objArr[0] = "containingDeclaration";
        } else if (i16 == 2) {
            objArr[0] = TPReportKeys.PlayerStep.PLAYER_TRACK_NAME;
        } else if (i16 == 3) {
            objArr[0] = oa.b.SOURCE;
        } else if (i16 == 4 || i16 == 5) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorBase";
        } else {
            objArr[0] = "storageManager";
        }
        if (i16 == 4) {
            objArr[1] = "getContainingDeclaration";
        } else if (i16 != 5) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorBase";
        } else {
            objArr[1] = "getSource";
        }
        if (i16 != 4 && i16 != 5) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i16 != 4 && i16 != 5) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // ti5.m
    public ti5.m e() {
        ti5.m mVar = this.f392414h;
        if (mVar != null) {
            return mVar;
        }
        i0(4);
        throw null;
    }

    @Override // ti5.p
    public x1 getSource() {
        x1 x1Var = this.f392415i;
        if (x1Var != null) {
            return x1Var;
        }
        i0(5);
        throw null;
    }

    public boolean isExternal() {
        return this.f392416m;
    }
}
