package kotlin.jvm.internal;

/* loaded from: classes14.dex */
public abstract class b0 extends e implements ki5.v {

    /* renamed from: d */
    public final boolean f292770d;

    public b0(Object obj, Class cls, String str, String str2, int i16) {
        super(obj, cls, str, str2, (i16 & 1) == 1);
        this.f292770d = (i16 & 2) == 2;
    }

    @Override // kotlin.jvm.internal.e
    public ki5.c compute() {
        return this.f292770d ? this : super.compute();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b0) {
            b0 b0Var = (b0) obj;
            return getOwner().equals(b0Var.getOwner()) && getName().equals(b0Var.getName()) && getSignature().equals(b0Var.getSignature()) && o.b(getBoundReceiver(), b0Var.getBoundReceiver());
        }
        if (obj instanceof ki5.v) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.e
    /* renamed from: f */
    public ki5.v getReflected() {
        if (this.f292770d) {
            throw new UnsupportedOperationException("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
        }
        ki5.c cVarCompute = compute();
        if (cVarCompute != this) {
            return (ki5.v) cVarCompute;
        }
        throw new ci5.b();
    }

    public int hashCode() {
        return (((getOwner().hashCode() * 31) + getName().hashCode()) * 31) + getSignature().hashCode();
    }

    public String toString() {
        ki5.c cVarCompute = compute();
        if (cVarCompute != this) {
            return cVarCompute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }

    public b0() {
        super(e.NO_RECEIVER, null, null, null, false);
        this.f292770d = false;
    }
}
