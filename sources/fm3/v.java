package fm3;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tav.core.AssetExtension;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.r3;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import tl3.f0;
import vn.v1;

/* loaded from: classes9.dex */
public final class v {
    public int A;
    public int B;
    public boolean C;
    public String D;
    public boolean E;

    /* renamed from: a, reason: collision with root package name */
    public r64.a f231851a;

    /* renamed from: b, reason: collision with root package name */
    public cm3.i f231852b;

    /* renamed from: c, reason: collision with root package name */
    public k f231853c;

    /* renamed from: d, reason: collision with root package name */
    public r64.a f231854d;

    /* renamed from: e, reason: collision with root package name */
    public cm3.c f231855e;

    /* renamed from: f, reason: collision with root package name */
    public long f231856f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f231857g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f231858h;

    /* renamed from: k, reason: collision with root package name */
    public q2 f231861k;

    /* renamed from: m, reason: collision with root package name */
    public q2 f231863m;

    /* renamed from: n, reason: collision with root package name */
    public final x0 f231864n;

    /* renamed from: o, reason: collision with root package name */
    public q2 f231865o;

    /* renamed from: p, reason: collision with root package name */
    public final x0 f231866p;

    /* renamed from: q, reason: collision with root package name */
    public sa4.b f231867q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f231868r;

    /* renamed from: s, reason: collision with root package name */
    public long f231869s;

    /* renamed from: t, reason: collision with root package name */
    public long f231870t;

    /* renamed from: u, reason: collision with root package name */
    public long f231871u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f231872v;

    /* renamed from: w, reason: collision with root package name */
    public String f231873w;

    /* renamed from: x, reason: collision with root package name */
    public long f231874x;

    /* renamed from: y, reason: collision with root package name */
    public cm3.g f231875y;

    /* renamed from: z, reason: collision with root package name */
    public String f231876z;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f231859i = oh5.h.a(p.f231829d);

    /* renamed from: j, reason: collision with root package name */
    public float f231860j = -1.0f;

    /* renamed from: l, reason: collision with root package name */
    public final x0 f231862l = y0.b();

    static {
        cm3.e[] eVarArr = cm3.e.f25268d;
    }

    public v() {
        Object objA = r3.a(null, 1, null);
        o0 o0Var = p1.f293216c;
        this.f231864n = y0.a(((b3) objA).plus(o0Var));
        this.f231866p = y0.a(((b3) r3.a(null, 1, null)).plus(o0Var));
        this.f231872v = true;
        this.f231873w = "";
        this.f231875y = cm3.g.f25271f;
        this.f231876z = "";
        this.D = "";
        cm3.e[] eVarArr = cm3.e.f25268d;
    }

    public static final long a(v vVar) {
        return ((Number) ((oh5.n) vVar.f231859i).getValue()).longValue();
    }

    public final void b() {
        q2 q2Var = this.f231865o;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        this.f231865o = null;
        if (this.f231853c != null) {
            if (!f0.i()) {
                f(false);
            }
            try {
                k kVar = this.f231853c;
                if (kVar != null) {
                    kVar.k();
                }
                k kVar2 = this.f231853c;
                if (kVar2 != null) {
                    kVar2.h();
                }
                this.f231853c = null;
                this.f231854d = null;
                this.f231851a = null;
                this.f231855e = null;
                m2.j("MicroMsg.RingtoneServiceHelper", "Player destroyed", null);
            } catch (Exception unused) {
            } catch (Throwable th6) {
                this.f231853c = null;
                throw th6;
            }
            this.f231853c = null;
        }
    }

    public final void c() {
        m2.j("MicroMsg.RingtoneServiceHelper", AssetExtension.SCENE_PLAY, null);
        try {
            cm3.c cVar = this.f231855e;
            if ((cVar != null ? cVar.f25262a : null) == cm3.d.f25265d) {
                e(true);
            }
            k kVar = this.f231853c;
            if (kVar != null) {
                kVar.i(this.f231858h);
            }
            k kVar2 = this.f231853c;
            if (kVar2 != null) {
                kVar2.f();
            }
        } catch (Exception unused) {
            b();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x01a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(cm3.b r13) {
        /*
            Method dump skipped, instructions count: 784
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fm3.v.d(cm3.b):void");
    }

    public final void e(boolean z16) {
        q2 q2Var = this.f231863m;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        this.f231863m = null;
        this.f231863m = kotlinx.coroutines.l.d(this.f231864n, null, null, new q(z16, null), 3, null);
    }

    public final void f(boolean z16) {
        int i16;
        int i17;
        if (f0.i()) {
            return;
        }
        int i18 = z16 ? 0 : eo.h.c(21) ? 3 : 2;
        if (z16 && (i17 = v1.f384935c.f384700J) > -1) {
            i18 = i17;
        } else if (!z16 && (i16 = v1.f384935c.I) > -1) {
            i18 = i16;
        }
        nf1.e eVar = nf1.f.f310832h;
        if (i18 != eVar.b().e()) {
            m2.j("MicroMsg.RingtoneServiceHelper", "set AudioManager mode: %s", Integer.valueOf(i18));
            mf1.h.x(eVar.b(), i18, null, 2, null);
        }
    }
}
