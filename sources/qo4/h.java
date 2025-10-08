package qo4;

/* loaded from: classes9.dex */
public final class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f338510d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ wu0.g f338511e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f338512f;

    public h(String str, wu0.g gVar, long j16) {
        this.f338510d = str;
        this.f338511e = gVar;
        this.f338512f = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o oVar = o.f338546a;
        boolean zBooleanValue = ((Boolean) ((oh5.n) o.f338550e).getValue()).booleanValue();
        long j16 = this.f338512f;
        wu0.g gVar = this.f338511e;
        String str = this.f338510d;
        if (zBooleanValue) {
            vu0.a.b().j(str, null, gVar, new e(j16));
        } else {
            vu0.a.b().i(str, null, gVar, new g(j16));
        }
    }
}
