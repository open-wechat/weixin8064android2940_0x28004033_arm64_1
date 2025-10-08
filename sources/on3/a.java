package on3;

/* loaded from: classes10.dex */
public final class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f321111d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f321112e;

    public a(long j16, String str) {
        this.f321111d = j16;
        this.f321112e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f.f321122b.put(Long.valueOf(this.f321111d), this.f321112e);
    }
}
