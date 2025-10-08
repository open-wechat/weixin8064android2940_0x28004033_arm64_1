package rn5;

import java.util.concurrent.TimeUnit;

/* loaded from: classes14.dex */
public class o implements tn5.a {

    /* renamed from: d, reason: collision with root package name */
    public long f347594d;

    /* renamed from: e, reason: collision with root package name */
    public long f347595e;

    /* renamed from: f, reason: collision with root package name */
    public long f347596f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ tn5.a f347597g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ co5.e f347598h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f347599i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ p f347600m;

    public o(p pVar, long j16, long j17, tn5.a aVar, co5.e eVar, long j18) {
        this.f347600m = pVar;
        this.f347597g = aVar;
        this.f347598h = eVar;
        this.f347599i = j18;
        this.f347595e = j16;
        this.f347596f = j17;
    }

    @Override // tn5.a
    public void call() {
        long j16;
        this.f347597g.call();
        co5.e eVar = this.f347598h;
        if (eVar.b()) {
            return;
        }
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        p pVar = this.f347600m;
        long nanos = timeUnit.toNanos(pVar.a());
        long j17 = q.f347601d;
        long j18 = nanos + j17;
        long j19 = this.f347595e;
        long j26 = this.f347599i;
        if (j18 < j19 || nanos >= j19 + j26 + j17) {
            j16 = nanos + j26;
            long j27 = this.f347594d + 1;
            this.f347594d = j27;
            this.f347596f = j16 - (j26 * j27);
        } else {
            long j28 = this.f347596f;
            long j29 = this.f347594d + 1;
            this.f347594d = j29;
            j16 = j28 + (j29 * j26);
        }
        this.f347595e = nanos;
        eVar.a(pVar.e(this, j16 - nanos, TimeUnit.NANOSECONDS));
    }
}
