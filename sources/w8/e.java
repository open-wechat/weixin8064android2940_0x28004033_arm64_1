package w8;

import android.os.SystemClock;
import com.google.android.exoplayer2.Format;
import t8.p0;

/* loaded from: classes15.dex */
public final class e extends g9.e {

    /* renamed from: g, reason: collision with root package name */
    public int f389625g;

    public e(p0 p0Var, int[] iArr) {
        super(p0Var, iArr);
        int i16 = 0;
        Format format = p0Var.f362205b[0];
        while (true) {
            if (i16 >= this.f236811b) {
                i16 = -1;
                break;
            } else if (this.f236813d[i16] == format) {
                break;
            } else {
                i16++;
            }
        }
        this.f389625g = i16;
    }

    @Override // g9.m
    public void a(long j16) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (f(this.f389625g, jElapsedRealtime)) {
            for (int i16 = this.f236811b - 1; i16 >= 0; i16--) {
                if (!f(i16, jElapsedRealtime)) {
                    this.f389625g = i16;
                    return;
                }
            }
            throw new IllegalStateException();
        }
    }

    @Override // g9.m
    public Object b() {
        return null;
    }

    @Override // g9.m
    public int c() {
        return 0;
    }

    @Override // g9.m
    public int getSelectedIndex() {
        return this.f389625g;
    }
}
