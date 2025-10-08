package jq3;

import com.google.android.gms.gcm.Task;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import nt0.n8;
import rg0.j1;
import wq4.yf5;

/* loaded from: classes15.dex */
public class f implements u0 {

    /* renamed from: p, reason: collision with root package name */
    public wk.w f282235p;

    /* renamed from: t, reason: collision with root package name */
    public int f282239t;

    /* renamed from: v, reason: collision with root package name */
    public long f282241v;

    /* renamed from: w, reason: collision with root package name */
    public int f282242w;

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f282226d = new byte[Task.EXTRAS_LIMIT_BYTES];

    /* renamed from: e, reason: collision with root package name */
    public int f282227e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f282228f = 0;

    /* renamed from: g, reason: collision with root package name */
    public long f282229g = 0;

    /* renamed from: h, reason: collision with root package name */
    public int f282230h = 0;

    /* renamed from: i, reason: collision with root package name */
    public boolean f282231i = false;

    /* renamed from: m, reason: collision with root package name */
    public j f282232m = null;

    /* renamed from: n, reason: collision with root package name */
    public final Object f282233n = new Object();

    /* renamed from: o, reason: collision with root package name */
    public s f282234o = null;

    /* renamed from: q, reason: collision with root package name */
    public boolean f282236q = false;

    /* renamed from: r, reason: collision with root package name */
    public boolean f282237r = false;

    /* renamed from: s, reason: collision with root package name */
    public int f282238s = 0;

    /* renamed from: u, reason: collision with root package name */
    public boolean f282240u = false;

    /* renamed from: x, reason: collision with root package name */
    public boolean f282243x = false;

    /* renamed from: y, reason: collision with root package name */
    public final wk.v f282244y = new c(this);

    public static void a(f fVar, yf5 yf5Var, long j16, boolean z16) {
        synchronized (fVar) {
            if (fVar.f282243x) {
                m2.s("MicroMsg.MusicFingerPrintRecorder", "hy: already call backed to UI", null);
            } else {
                fVar.f282234o.a(yf5Var, j16, z16);
                fVar.f282243x = true;
            }
        }
    }

    public final void b() {
        wk.w wVar = this.f282235p;
        if (wVar != null) {
            wVar.l();
            this.f282235p = null;
        }
        x3.h(new d(this, false, false));
    }

    public boolean c() {
        n8.e().s(367, this);
        n8.e().s(408, this);
        synchronized (this.f282226d) {
            this.f282227e = 0;
        }
        wk.w wVar = this.f282235p;
        if (wVar == null) {
            return true;
        }
        wVar.l();
        this.f282235p = null;
        return true;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (n1Var.getType() == 367 || n1Var.getType() == 408) {
            this.f282236q = false;
            j jVar = (j) n1Var;
            if (jVar.f282265d) {
                c();
                this.f282232m = jVar;
                this.f282231i = true;
                x3.h(new d(this, false, false));
                return;
            }
            if (this.f282227e != 0 || !this.f282237r) {
                j1.e().j(new e(this));
                return;
            }
            this.f282232m = null;
            this.f282231i = true;
            if (i16 == 0 && i17 == 0) {
                x3.h(new d(this, false, false));
            } else {
                x3.h(new d(this, false, true));
            }
            n8.e().s(367, this);
            n8.e().s(408, this);
        }
    }
}
