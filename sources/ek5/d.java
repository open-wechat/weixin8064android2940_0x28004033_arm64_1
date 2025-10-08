package ek5;

import kk5.o0;

/* loaded from: classes14.dex */
public class d extends a {

    /* renamed from: b, reason: collision with root package name */
    public final ti5.b f221961b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(ti5.b bVar, o0 o0Var, g gVar) {
        super(o0Var, gVar);
        if (bVar == null) {
            b(0);
            throw null;
        }
        if (o0Var == null) {
            b(1);
            throw null;
        }
        this.f221961b = bVar;
    }

    public static /* synthetic */ void b(int i16) {
        String str = i16 != 2 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i16 != 2 ? 3 : 2];
        if (i16 == 1) {
            objArr[0] = "receiverType";
        } else if (i16 == 2) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/ExtensionReceiver";
        } else if (i16 != 3) {
            objArr[0] = "callableDescriptor";
        } else {
            objArr[0] = "newType";
        }
        if (i16 != 2) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/ExtensionReceiver";
        } else {
            objArr[1] = "getDeclarationDescriptor";
        }
        if (i16 != 2) {
            if (i16 != 3) {
                objArr[2] = "<init>";
            } else {
                objArr[2] = "replaceType";
            }
        }
        String str2 = String.format(str, objArr);
        if (i16 == 2) {
            throw new IllegalStateException(str2);
        }
    }

    public String toString() {
        return getType() + ": Ext {" + this.f221961b + "}";
    }
}
