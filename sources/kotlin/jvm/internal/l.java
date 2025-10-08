package kotlin.jvm.internal;

/* loaded from: classes14.dex */
public abstract class l extends e implements k, ki5.g {
    private final int arity;
    private final int flags;

    public l(int i16) {
        this(i16, e.NO_RECEIVER, null, null, null, 0);
    }

    @Override // kotlin.jvm.internal.e
    public ki5.c computeReflected() {
        return i0.f292783a.a(this);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof l) {
            l lVar = (l) obj;
            return getName().equals(lVar.getName()) && getSignature().equals(lVar.getSignature()) && this.flags == lVar.flags && this.arity == lVar.arity && o.b(getBoundReceiver(), lVar.getBoundReceiver()) && o.b(getOwner(), lVar.getOwner());
        }
        if (obj instanceof ki5.g) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.k
    public int getArity() {
        return this.arity;
    }

    public int hashCode() {
        return (((getOwner() == null ? 0 : getOwner().hashCode() * 31) + getName().hashCode()) * 31) + getSignature().hashCode();
    }

    @Override // ki5.g
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // ki5.g
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // ki5.g
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // ki5.g
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // ki5.c
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        ki5.c cVarCompute = compute();
        if (cVarCompute != this) {
            return cVarCompute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }

    public l(int i16, Object obj) {
        this(i16, obj, null, null, null, 0);
    }

    @Override // kotlin.jvm.internal.e
    public ki5.g getReflected() {
        ki5.c cVarCompute = compute();
        if (cVarCompute != this) {
            return (ki5.g) cVarCompute;
        }
        throw new ci5.b();
    }

    public l(int i16, Object obj, Class cls, String str, String str2, int i17) {
        super(obj, cls, str, str2, (i17 & 1) == 1);
        this.arity = i16;
        this.flags = i17 >> 1;
    }
}
