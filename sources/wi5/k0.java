package wi5;

/* loaded from: classes14.dex */
public class k0 extends g {

    /* renamed from: f, reason: collision with root package name */
    public final ti5.g f392370f;

    /* renamed from: g, reason: collision with root package name */
    public final ek5.e f392371g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(ti5.g gVar) {
        super(ui5.i.f373303a);
        if (gVar == null) {
            v(0);
            throw null;
        }
        int i16 = ui5.k.Z0;
        this.f392370f = gVar;
        this.f392371g = new ek5.e(gVar, null);
    }

    public static /* synthetic */ void v(int i16) {
        String str = (i16 == 1 || i16 == 2) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i16 == 1 || i16 == 2) ? 2 : 3];
        if (i16 == 1 || i16 == 2) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazyClassReceiverParameterDescriptor";
        } else if (i16 != 3) {
            objArr[0] = "descriptor";
        } else {
            objArr[0] = "newOwner";
        }
        if (i16 == 1) {
            objArr[1] = "getValue";
        } else if (i16 != 2) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazyClassReceiverParameterDescriptor";
        } else {
            objArr[1] = "getContainingDeclaration";
        }
        if (i16 != 1 && i16 != 2) {
            if (i16 != 3) {
                objArr[2] = "<init>";
            } else {
                objArr[2] = "copy";
            }
        }
        String str2 = String.format(str, objArr);
        if (i16 != 1 && i16 != 2) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // ti5.m
    public ti5.m e() {
        ti5.g gVar = this.f392370f;
        if (gVar != null) {
            return gVar;
        }
        v(2);
        throw null;
    }

    @Override // ti5.r1
    public ek5.g getValue() {
        ek5.e eVar = this.f392371g;
        if (eVar != null) {
            return eVar;
        }
        v(1);
        throw null;
    }

    @Override // wi5.v
    public String toString() {
        return "class " + this.f392370f.getName() + "::this";
    }
}
