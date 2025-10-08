package nf;

/* loaded from: classes6.dex */
public class b implements d {
    private static b sInstance;

    private b() {
    }

    public static b getInstance() {
        if (sInstance == null) {
            sInstance = new b();
        }
        return sInstance;
    }

    @Override // nf.d
    public c createClientProxy() {
        return new a();
    }
}
