package lk0;

/* loaded from: classes8.dex */
public final class x implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f298576d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ byte[] f298577e;

    public x(a0 a0Var, byte[] bArr) {
        this.f298576d = a0Var;
        this.f298577e = bArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f298576d.g("onRemoveCover", this.f298577e, null);
    }
}
