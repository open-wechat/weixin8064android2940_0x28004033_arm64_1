package jk5;

/* loaded from: classes14.dex */
public abstract class n extends m {

    /* renamed from: g, reason: collision with root package name */
    public volatile a0 f280814g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(u uVar, di5.a aVar) {
        super(uVar, aVar);
        if (uVar == null) {
            a(0);
            throw null;
        }
        if (aVar == null) {
            a(1);
            throw null;
        }
        this.f280814g = null;
    }

    public static /* synthetic */ void a(int i16) {
        Object[] objArr = new Object[3];
        if (i16 != 1) {
            objArr[0] = "storageManager";
        } else {
            objArr[0] = "computable";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValueWithPostCompute";
        objArr[2] = "<init>";
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    @Override // jk5.m
    public final void d(Object obj) {
        this.f280814g = new a0(obj);
        try {
            f fVar = (f) this;
            if (obj != null) {
                fVar.f280807i.invoke(obj);
            } else {
                f.a(2);
                throw null;
            }
        } finally {
            this.f280814g = null;
        }
    }

    @Override // jk5.m, di5.a
    public Object invoke() {
        a0 a0Var = this.f280814g;
        if (a0Var != null) {
            if (a0Var.f280802b == Thread.currentThread()) {
                if (a0Var.f280802b == Thread.currentThread()) {
                    return a0Var.f280801a;
                }
                throw new IllegalStateException("No value in this thread (hasValue should be checked before)");
            }
        }
        return super.invoke();
    }
}
