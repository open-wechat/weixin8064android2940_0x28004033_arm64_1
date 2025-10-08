package g9;

import android.os.SystemClock;
import com.google.android.exoplayer2.Format;
import java.util.Arrays;
import t8.p0;

/* loaded from: classes15.dex */
public abstract class e implements m {

    /* renamed from: a, reason: collision with root package name */
    public final p0 f236810a;

    /* renamed from: b, reason: collision with root package name */
    public final int f236811b;

    /* renamed from: c, reason: collision with root package name */
    public final int[] f236812c;

    /* renamed from: d, reason: collision with root package name */
    public final Format[] f236813d;

    /* renamed from: e, reason: collision with root package name */
    public final long[] f236814e;

    /* renamed from: f, reason: collision with root package name */
    public int f236815f;

    public e(p0 p0Var, int... iArr) {
        int i16 = 0;
        j9.a.d(iArr.length > 0);
        p0Var.getClass();
        this.f236810a = p0Var;
        int length = iArr.length;
        this.f236811b = length;
        this.f236813d = new Format[length];
        for (int i17 = 0; i17 < iArr.length; i17++) {
            this.f236813d[i17] = p0Var.f362205b[iArr[i17]];
        }
        Arrays.sort(this.f236813d, new d(null));
        this.f236812c = new int[this.f236811b];
        while (true) {
            int i18 = this.f236811b;
            if (i16 >= i18) {
                this.f236814e = new long[i18];
                return;
            } else {
                this.f236812c[i16] = p0Var.a(this.f236813d[i16]);
                i16++;
            }
        }
    }

    public final boolean d(int i16, long j16) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean zF = f(i16, jElapsedRealtime);
        int i17 = 0;
        while (i17 < this.f236811b && !zF) {
            zF = (i17 == i16 || f(i17, jElapsedRealtime)) ? false : true;
            i17++;
        }
        if (!zF) {
            return false;
        }
        long[] jArr = this.f236814e;
        jArr[i16] = Math.max(jArr[i16], jElapsedRealtime + j16);
        return true;
    }

    public final int e(int i16) {
        for (int i17 = 0; i17 < this.f236811b; i17++) {
            if (this.f236812c[i17] == i16) {
                return i17;
            }
        }
        return -1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        e eVar = (e) obj;
        return this.f236810a == eVar.f236810a && Arrays.equals(this.f236812c, eVar.f236812c);
    }

    public final boolean f(int i16, long j16) {
        return this.f236814e[i16] > j16;
    }

    public int hashCode() {
        if (this.f236815f == 0) {
            this.f236815f = (System.identityHashCode(this.f236810a) * 31) + Arrays.hashCode(this.f236812c);
        }
        return this.f236815f;
    }
}
