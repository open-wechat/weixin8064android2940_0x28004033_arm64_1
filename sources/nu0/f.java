package nu0;

import java.io.Serializable;
import nt0.kc;

/* loaded from: classes14.dex */
public class f implements Serializable {

    /* renamed from: d */
    public int f314709d = 0;

    /* renamed from: e */
    public long f314710e = 0;

    /* renamed from: f */
    public long f314711f = 0;

    /* renamed from: g */
    public long f314712g = 0;

    /* renamed from: h */
    public int f314713h = 0;

    /* renamed from: i */
    public boolean f314714i = true;

    /* renamed from: m */
    public boolean f314715m = false;

    public f a(int i16, long j16, long j17, int i17) {
        long j18 = j17 - j16;
        if (this.f314713h == i17 && j18 <= g.b() + 20000) {
            this.f314709d = i16;
            if (this.f314711f <= 0) {
                this.f314711f = j16;
                this.f314710e = kc.a();
            }
            this.f314712g = j17;
            this.f314713h = i17;
            return null;
        }
        f fVar = new f();
        fVar.f314709d = i16;
        fVar.f314711f = j16;
        fVar.f314712g = j17;
        fVar.f314713h = i17;
        if (this.f314713h != i17) {
            fVar.f314715m = true;
        }
        if (j18 > g.b() + 20000) {
            fVar.f314714i = false;
        }
        return fVar;
    }

    public String toString() {
        return String.format("pid:%s,startServerTime:%s,startTime:%s,endTime:%s,normalExecute:%s,changedNetworkStatus:%s,networkStatus:%s", Integer.valueOf(this.f314709d), b.c(this.f314710e), b.c(this.f314711f), b.c(this.f314712g), Boolean.valueOf(this.f314714i), Boolean.valueOf(this.f314715m), Integer.valueOf(this.f314713h));
    }
}
