package q71;

import android.os.SystemClock;
import h9.m0;
import h9.n;
import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes15.dex */
public final class a implements h9.e, m0 {

    /* renamed from: b */
    public int f333540b;

    /* renamed from: c */
    public long f333541c;

    /* renamed from: d */
    public long f333542d;

    /* renamed from: e */
    public long f333543e;

    /* renamed from: f */
    public long f333544f;

    /* renamed from: a */
    public final d f333539a = new d(2000);

    /* renamed from: g */
    public long f333545g = -1;

    @Override // h9.m0
    public synchronized void a(Object source, int i16) {
        o.g(source, "source");
        this.f333542d += i16;
    }

    @Override // h9.m0
    public synchronized void b(Object source) {
        o.g(source, "source");
        j9.a.d(this.f333540b > 0);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int i16 = (int) (jElapsedRealtime - this.f333541c);
        this.f333543e += i16;
        long j16 = this.f333544f;
        long j17 = this.f333542d;
        this.f333544f = j16 + j17;
        if (i16 > 0) {
            this.f333539a.a((int) Math.sqrt(j17), (8000 * j17) / r6);
            if (this.f333543e >= 2000 || this.f333544f >= 524288) {
                ArrayList arrayList = this.f333539a.f333551b;
                int size = arrayList.size();
                float f16 = 0.0f;
                for (int i17 = 0; i17 < size; i17++) {
                    f16 += (((c) arrayList.get(i17)).f333548b / r12.f333555f) * ((c) arrayList.get(i17)).f333549c;
                }
                if (f16 == 0.0f) {
                    f16 = arrayList.isEmpty() ? -1.0f : ((c) arrayList.get(arrayList.size() - 1)).f333549c;
                }
                this.f333545g = (Float.isNaN(f16) || f16 < 0.0f) ? -1L : (long) f16;
            }
        }
        int i18 = this.f333540b - 1;
        this.f333540b = i18;
        if (i18 > 0) {
            this.f333541c = jElapsedRealtime;
        }
        this.f333542d = 0L;
    }

    @Override // h9.e
    public synchronized long c() {
        return this.f333545g;
    }

    @Override // h9.m0
    public synchronized void d(Object source, n dataSpec) {
        o.g(source, "source");
        o.g(dataSpec, "dataSpec");
        if (this.f333540b == 0) {
            this.f333541c = SystemClock.elapsedRealtime();
        }
        this.f333540b++;
    }
}
