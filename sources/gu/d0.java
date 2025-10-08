package gu;

/* loaded from: classes12.dex */
public final class d0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f255891d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f255892e;

    public d0(long j16, String str) {
        this.f255891d = j16;
        this.f255892e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f255891d != f0.f255905d) {
            return;
        }
        f0.f255906e = true;
        f0.f255902a.b(this.f255892e);
    }
}
