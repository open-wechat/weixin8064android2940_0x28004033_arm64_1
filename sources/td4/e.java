package td4;

import java.util.concurrent.atomic.AtomicBoolean;
import od4.l0;

/* loaded from: classes13.dex */
public class e {

    /* renamed from: e, reason: collision with root package name */
    public static e f363753e;

    /* renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f363754a = new AtomicBoolean(false);

    /* renamed from: b, reason: collision with root package name */
    public lm0.c f363755b = null;

    /* renamed from: c, reason: collision with root package name */
    public l0 f363756c;

    /* renamed from: d, reason: collision with root package name */
    public d f363757d;

    public static e b() {
        if (f363753e == null) {
            f363753e = new e();
        }
        return f363753e;
    }

    public synchronized l0 a() {
        this.f363755b = lm0.b.b(false, 14L);
        this.f363756c = new l0(this.f363755b.f298746e);
        this.f363755b.close();
        this.f363755b = null;
        return this.f363756c;
    }
}
