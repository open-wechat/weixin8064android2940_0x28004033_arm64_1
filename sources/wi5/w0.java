package wi5;

/* loaded from: classes14.dex */
public final class w0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x0 f392442d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(x0 x0Var) {
        super(1);
        this.f392442d = x0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        sj5.c fqName = (sj5.c) obj;
        kotlin.jvm.internal.o.g(fqName, "fqName");
        x0 x0Var = this.f392442d;
        ((b1) x0Var.f392446i).getClass();
        jk5.c0 storageManager = x0Var.f392443f;
        kotlin.jvm.internal.o.g(storageManager, "storageManager");
        return new o0(x0Var, fqName, storageManager);
    }
}
