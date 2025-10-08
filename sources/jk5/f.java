package jk5;

/* loaded from: classes14.dex */
public class f extends p {

    /* renamed from: h */
    public final /* synthetic */ di5.l f280806h;

    /* renamed from: i */
    public final /* synthetic */ di5.l f280807i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(u uVar, u uVar2, di5.a aVar, di5.l lVar, di5.l lVar2) {
        super(uVar2, aVar);
        this.f280806h = lVar;
        this.f280807i = lVar2;
    }

    public static /* synthetic */ void a(int i16) {
        String str = i16 != 2 ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[i16 != 2 ? 2 : 3];
        if (i16 != 2) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$5";
        } else {
            objArr[0] = "value";
        }
        if (i16 != 2) {
            objArr[1] = "recursionDetected";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$5";
        }
        if (i16 == 2) {
            objArr[2] = "doPostCompute";
        }
        String str2 = String.format(str, objArr);
        if (i16 == 2) {
            throw new IllegalArgumentException(str2);
        }
    }

    @Override // jk5.m
    public t e(boolean z16) {
        di5.l lVar = this.f280806h;
        if (lVar != null) {
            return new t(lVar.invoke(Boolean.valueOf(z16)), false);
        }
        t tVarE = super.e(z16);
        if (tVarE != null) {
            return tVarE;
        }
        a(0);
        throw null;
    }
}
