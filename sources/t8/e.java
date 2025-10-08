package t8;

import com.google.android.exoplayer2.Format;
import java.io.IOException;

/* loaded from: classes15.dex */
public class e implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ h9.n f362116d;

    /* renamed from: e */
    public final /* synthetic */ int f362117e;

    /* renamed from: f */
    public final /* synthetic */ int f362118f;

    /* renamed from: g */
    public final /* synthetic */ Format f362119g;

    /* renamed from: h */
    public final /* synthetic */ int f362120h;

    /* renamed from: i */
    public final /* synthetic */ Object f362121i;

    /* renamed from: m */
    public final /* synthetic */ long f362122m;

    /* renamed from: n */
    public final /* synthetic */ long f362123n;

    /* renamed from: o */
    public final /* synthetic */ long f362124o;

    /* renamed from: p */
    public final /* synthetic */ long f362125p;

    /* renamed from: q */
    public final /* synthetic */ long f362126q;

    /* renamed from: r */
    public final /* synthetic */ IOException f362127r;

    /* renamed from: s */
    public final /* synthetic */ boolean f362128s;

    /* renamed from: t */
    public final /* synthetic */ h f362129t;

    public e(h hVar, h9.n nVar, int i16, int i17, Format format, int i18, Object obj, long j16, long j17, long j18, long j19, long j26, IOException iOException, boolean z16) {
        this.f362129t = hVar;
        this.f362116d = nVar;
        this.f362117e = i16;
        this.f362118f = i17;
        this.f362119g = format;
        this.f362120h = i18;
        this.f362121i = obj;
        this.f362122m = j16;
        this.f362123n = j17;
        this.f362124o = j18;
        this.f362125p = j19;
        this.f362126q = j26;
        this.f362127r = iOException;
        this.f362128s = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        h hVar = this.f362129t;
        hVar.f362144b.n(this.f362116d, this.f362117e, this.f362118f, this.f362119g, this.f362120h, this.f362121i, h.a(hVar, this.f362122m), h.a(hVar, this.f362123n), this.f362124o, this.f362125p, this.f362126q, this.f362127r, this.f362128s);
    }
}
