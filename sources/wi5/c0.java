package wi5;

import java.util.Set;

/* loaded from: classes14.dex */
public class c0 extends wj5.o {

    /* renamed from: a */
    public final /* synthetic */ Set f392270a;

    public c0(d0 d0Var, Set set) {
        this.f392270a = set;
    }

    public static /* synthetic */ void d(int i16) {
        Object[] objArr = new Object[3];
        if (i16 == 1) {
            objArr[0] = "fromSuper";
        } else if (i16 != 2) {
            objArr[0] = "fakeOverride";
        } else {
            objArr[0] = "fromCurrent";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor$EnumEntryScope$4";
        if (i16 == 1 || i16 == 2) {
            objArr[2] = "conflict";
        } else {
            objArr[2] = "addFakeOverride";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    @Override // wj5.p
    public void a(ti5.d dVar) {
        if (dVar == null) {
            d(0);
            throw null;
        }
        wj5.x.r(dVar, null);
        this.f392270a.add(dVar);
    }

    @Override // wj5.o
    public void c(ti5.d dVar, ti5.d dVar2) {
        if (dVar == null) {
            d(1);
            throw null;
        }
        if (dVar2 != null) {
            return;
        }
        d(2);
        throw null;
    }
}
