package xe1;

/* loaded from: classes6.dex */
public final class e implements nf.d {
    public static final e INSTANCE = new e();

    private e() {
    }

    public static final e getInstance() {
        return INSTANCE;
    }

    @Override // nf.d
    public d createClientProxy() {
        return new d();
    }
}
