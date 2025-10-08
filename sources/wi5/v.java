package wi5;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes14.dex */
public abstract class v extends ui5.b implements ti5.m {

    /* renamed from: e, reason: collision with root package name */
    public final sj5.g f392438e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(ui5.k kVar, sj5.g gVar) {
        super(kVar);
        if (kVar == null) {
            v(0);
            throw null;
        }
        if (gVar == null) {
            v(1);
            throw null;
        }
        this.f392438e = gVar;
    }

    public static String N(ti5.m mVar) {
        if (mVar == null) {
            v(4);
            throw null;
        }
        try {
            String str = vj5.s.f383642c.p(mVar) + "[" + mVar.getClass().getSimpleName() + "@" + Integer.toHexString(System.identityHashCode(mVar)) + "]";
            if (str != null) {
                return str;
            }
            v(5);
            throw null;
        } catch (Throwable unused) {
            String str2 = mVar.getClass().getSimpleName() + " " + mVar.getName();
            if (str2 != null) {
                return str2;
            }
            v(6);
            throw null;
        }
    }

    public static /* synthetic */ void v(int i16) {
        String str = (i16 == 2 || i16 == 3 || i16 == 5 || i16 == 6) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i16 == 2 || i16 == 3 || i16 == 5 || i16 == 6) ? 2 : 3];
        switch (i16) {
            case 1:
                objArr[0] = TPReportKeys.PlayerStep.PLAYER_TRACK_NAME;
                break;
            case 2:
            case 3:
            case 5:
            case 6:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorImpl";
                break;
            case 4:
                objArr[0] = "descriptor";
                break;
            default:
                objArr[0] = "annotations";
                break;
        }
        if (i16 == 2) {
            objArr[1] = "getName";
        } else if (i16 == 3) {
            objArr[1] = "getOriginal";
        } else if (i16 == 5 || i16 == 6) {
            objArr[1] = "toString";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorImpl";
        }
        if (i16 != 2 && i16 != 3) {
            if (i16 == 4) {
                objArr[2] = "toString";
            } else if (i16 != 5 && i16 != 6) {
                objArr[2] = "<init>";
            }
        }
        String str2 = String.format(str, objArr);
        if (i16 != 2 && i16 != 3 && i16 != 5 && i16 != 6) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public ti5.m a() {
        return this;
    }

    @Override // ti5.x0
    public sj5.g getName() {
        sj5.g gVar = this.f392438e;
        if (gVar != null) {
            return gVar;
        }
        v(2);
        throw null;
    }

    public String toString() {
        return N(this);
    }
}
