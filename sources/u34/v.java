package u34;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes15.dex */
public class v {
    public long A;
    public int B;
    public long C;
    public long D;
    public boolean E;
    public boolean F;

    /* renamed from: a */
    public int f369671a;

    /* renamed from: b */
    public long f369672b;

    /* renamed from: c */
    public long f369673c;

    /* renamed from: e */
    public int f369675e;

    /* renamed from: f */
    public long f369676f;

    /* renamed from: g */
    public int f369677g;

    /* renamed from: h */
    public int f369678h;

    /* renamed from: i */
    public int f369679i;

    /* renamed from: j */
    public int f369680j;

    /* renamed from: k */
    public int f369681k;

    /* renamed from: m */
    public int f369683m;

    /* renamed from: n */
    public int f369684n;

    /* renamed from: o */
    public int f369685o;

    /* renamed from: p */
    public int f369686p;

    /* renamed from: q */
    public int f369687q;

    /* renamed from: r */
    public int f369688r;

    /* renamed from: s */
    public int f369689s;

    /* renamed from: t */
    public int f369690t;

    /* renamed from: u */
    public int f369691u;

    /* renamed from: v */
    public String f369692v;

    /* renamed from: w */
    public int f369693w;

    /* renamed from: x */
    public long f369694x;

    /* renamed from: y */
    public int f369695y;

    /* renamed from: z */
    public int f369696z;

    /* renamed from: d */
    public int f369674d = 0;

    /* renamed from: l */
    public int f369682l = 0;

    public void a() {
        long j16 = this.D;
        if (j16 == 0) {
            return;
        }
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = (SystemClock.elapsedRealtime() - j16) / 1000;
        if (jElapsedRealtime < 2) {
            this.f369683m++;
        } else if (jElapsedRealtime < 6) {
            this.f369684n++;
        } else if (jElapsedRealtime < 11) {
            this.f369685o++;
        } else if (jElapsedRealtime < 21) {
            this.f369686p++;
        } else if (jElapsedRealtime < 31) {
            this.f369687q++;
        } else if (jElapsedRealtime < 41) {
            this.f369688r++;
        } else if (jElapsedRealtime < 51) {
            this.f369689s++;
        } else if (jElapsedRealtime < 61) {
            this.f369690t++;
        } else {
            this.f369691u++;
        }
        this.D = 0L;
    }

    public String toString() {
        return "" + this.f369671a + "," + this.f369672b + "," + this.f369673c + "," + this.f369674d + "," + this.f369675e + "," + this.f369676f + "," + this.f369677g + "," + this.f369678h + ",0,0," + this.f369679i + "," + this.f369680j + "," + this.f369681k + "," + this.f369682l + "," + this.f369683m + "," + this.f369684n + "," + this.f369685o + "," + this.f369686p + "," + this.f369687q + "," + this.f369688r + "," + this.f369689s + "," + this.f369690t + "," + this.f369691u + "," + this.f369692v + "," + this.f369693w + "," + this.f369694x + "," + this.f369695y + "," + this.f369696z;
    }
}
