package ek5;

import kk5.o0;

/* loaded from: classes14.dex */
public abstract class a implements g {

    /* renamed from: a, reason: collision with root package name */
    public final o0 f221956a;

    public a(o0 o0Var, g gVar) {
        if (o0Var != null) {
            this.f221956a = o0Var;
        } else {
            b(0);
            throw null;
        }
    }

    public static /* synthetic */ void b(int i16) {
        String str = (i16 == 1 || i16 == 2) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i16 == 1 || i16 == 2) ? 2 : 3];
        if (i16 == 1 || i16 == 2) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/AbstractReceiverValue";
        } else {
            objArr[0] = "receiverType";
        }
        if (i16 == 1) {
            objArr[1] = "getType";
        } else if (i16 != 2) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/AbstractReceiverValue";
        } else {
            objArr[1] = "getOriginal";
        }
        if (i16 != 1 && i16 != 2) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i16 != 1 && i16 != 2) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // ek5.g
    public o0 getType() {
        o0 o0Var = this.f221956a;
        if (o0Var != null) {
            return o0Var;
        }
        b(1);
        throw null;
    }
}
