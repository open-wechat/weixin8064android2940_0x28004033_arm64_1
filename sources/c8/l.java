package c8;

import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import t8.q0;

/* loaded from: classes15.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final t8.c0 f20554a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f20555b;

    /* renamed from: c, reason: collision with root package name */
    public final int f20556c;

    /* renamed from: d, reason: collision with root package name */
    public final t8.l0[] f20557d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean[] f20558e;

    /* renamed from: f, reason: collision with root package name */
    public final long f20559f;

    /* renamed from: g, reason: collision with root package name */
    public v f20560g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f20561h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f20562i;

    /* renamed from: j, reason: collision with root package name */
    public l f20563j;

    /* renamed from: k, reason: collision with root package name */
    public g9.p f20564k;

    /* renamed from: l, reason: collision with root package name */
    public final b0[] f20565l;

    /* renamed from: m, reason: collision with root package name */
    public final c0[] f20566m;

    /* renamed from: n, reason: collision with root package name */
    public final g9.o f20567n;

    /* renamed from: o, reason: collision with root package name */
    public final u f20568o;

    /* renamed from: p, reason: collision with root package name */
    public final t8.f0 f20569p;

    /* renamed from: q, reason: collision with root package name */
    public g9.p f20570q;

    public l(b0[] b0VarArr, c0[] c0VarArr, long j16, g9.o oVar, u uVar, t8.f0 f0Var, Object obj, int i16, v vVar) {
        this.f20565l = b0VarArr;
        this.f20566m = c0VarArr;
        this.f20559f = j16;
        this.f20567n = oVar;
        this.f20568o = uVar;
        this.f20569p = f0Var;
        obj.getClass();
        this.f20555b = obj;
        this.f20556c = i16;
        this.f20560g = vVar;
        this.f20557d = new t8.l0[b0VarArr.length];
        this.f20558e = new boolean[b0VarArr.length];
        t8.c0 c0VarB = f0Var.b(vVar.f20608a, ((c) uVar).f20488a);
        long j17 = vVar.f20610c;
        if (j17 != Long.MIN_VALUE) {
            t8.l lVar = new t8.l(c0VarB, true);
            lVar.f362188f = 0L;
            lVar.f362189g = j17;
            c0VarB = lVar;
        }
        this.f20554a = c0VarB;
    }

    public long a() {
        int i16 = this.f20556c;
        long j16 = this.f20559f;
        return i16 == 0 ? j16 : j16 - this.f20560g.f20609b;
    }

    public void b() {
        try {
            long j16 = this.f20560g.f20610c;
            t8.c0 c0Var = this.f20554a;
            t8.f0 f0Var = this.f20569p;
            if (j16 != Long.MIN_VALUE) {
                f0Var.d(((t8.l) c0Var).f362186d);
            } else {
                f0Var.d(c0Var);
            }
        } catch (RuntimeException unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x0227 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x022c A[LOOP:8: B:46:0x011c->B:85:0x022c, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean c() {
        /*
            Method dump skipped, instructions count: 1684
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: c8.l.c():boolean");
    }

    public long d(long j16, boolean z16, boolean[] zArr) {
        int i16;
        g9.n nVar = this.f20564k.f236834b;
        int i17 = 0;
        while (true) {
            boolean z17 = true;
            if (i17 >= nVar.f236830a) {
                break;
            }
            if (z16 || !this.f20564k.a(this.f20570q, i17)) {
                z17 = false;
            }
            this.f20558e[i17] = z17;
            i17++;
        }
        t8.c0 c0Var = this.f20554a;
        g9.m[] mVarArr = nVar.f236831b;
        long jF = c0Var.f((g9.m[]) mVarArr.clone(), this.f20558e, this.f20557d, zArr, j16);
        this.f20570q = this.f20564k;
        this.f20562i = false;
        int i18 = 0;
        while (true) {
            t8.l0[] l0VarArr = this.f20557d;
            if (i18 >= l0VarArr.length) {
                break;
            }
            if (l0VarArr[i18] != null) {
                j9.a.d(mVarArr[i18] != null);
                this.f20562i = true;
            } else {
                j9.a.d(mVarArr[i18] == null);
            }
            i18++;
        }
        q0 q0Var = this.f20564k.f236833a;
        c cVar = (c) this.f20568o;
        cVar.f20493f = 0;
        int i19 = 0;
        while (true) {
            b0[] b0VarArr = this.f20565l;
            if (i19 >= b0VarArr.length) {
                h9.o oVar = cVar.f20488a;
                int i26 = cVar.f20493f;
                synchronized (oVar) {
                    boolean z18 = i26 < oVar.f260000d;
                    oVar.f260000d = i26;
                    if (z18) {
                        oVar.b();
                    }
                }
                return jF;
            }
            if (mVarArr[i19] != null) {
                int i27 = cVar.f20493f;
                int i28 = ((a) b0VarArr[i19]).f20478d;
                int i29 = j9.d0.f278579a;
                if (i28 == 0) {
                    i16 = TPMediaCodecProfileLevel.HEVCMainTierLevel62;
                } else if (i28 == 1) {
                    i16 = 3538944;
                } else if (i28 == 2) {
                    i16 = 13107200;
                } else {
                    if (i28 != 3 && i28 != 4) {
                        throw new IllegalStateException();
                    }
                    i16 = 131072;
                }
                cVar.f20493f = i27 + i16;
            }
            i19++;
        }
    }
}
