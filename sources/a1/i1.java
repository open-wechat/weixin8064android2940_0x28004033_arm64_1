package a1;

import java.util.ArrayList;

/* loaded from: classes12.dex */
public final class i1 {

    /* renamed from: a, reason: collision with root package name */
    public final int f215a;

    /* renamed from: b, reason: collision with root package name */
    public final o2.m1[] f216b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f217c;

    /* renamed from: d, reason: collision with root package name */
    public final v1.b f218d;

    /* renamed from: e, reason: collision with root package name */
    public final v1.c f219e;

    /* renamed from: f, reason: collision with root package name */
    public final i3.s f220f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f221g;

    /* renamed from: h, reason: collision with root package name */
    public final int f222h;

    /* renamed from: i, reason: collision with root package name */
    public final int f223i;

    /* renamed from: j, reason: collision with root package name */
    public final q f224j;

    /* renamed from: k, reason: collision with root package name */
    public final int f225k;

    /* renamed from: l, reason: collision with root package name */
    public final long f226l;

    /* renamed from: m, reason: collision with root package name */
    public final Object f227m;

    /* renamed from: n, reason: collision with root package name */
    public final int f228n;

    /* renamed from: o, reason: collision with root package name */
    public final int f229o;

    /* renamed from: p, reason: collision with root package name */
    public final int f230p;

    public i1(int i16, o2.m1[] m1VarArr, boolean z16, v1.b bVar, v1.c cVar, i3.s sVar, boolean z17, int i17, int i18, q qVar, int i19, long j16, Object obj, kotlin.jvm.internal.i iVar) {
        this.f215a = i16;
        this.f216b = m1VarArr;
        this.f217c = z16;
        this.f218d = bVar;
        this.f219e = cVar;
        this.f220f = sVar;
        this.f221g = z17;
        this.f222h = i17;
        this.f223i = i18;
        this.f224j = qVar;
        this.f225k = i19;
        this.f226l = j16;
        this.f227m = obj;
        int i26 = 0;
        int iMax = 0;
        for (o2.m1 m1Var : m1VarArr) {
            boolean z18 = this.f217c;
            i26 += z18 ? m1Var.f316013e : m1Var.f316012d;
            iMax = Math.max(iMax, !z18 ? m1Var.f316013e : m1Var.f316012d);
        }
        this.f228n = i26;
        this.f229o = i26 + this.f225k;
        this.f230p = iMax;
    }

    public final q0 a(int i16, int i17, int i18) {
        long jA;
        ArrayList arrayList = new ArrayList();
        boolean z16 = this.f217c;
        int i19 = z16 ? i18 : i17;
        boolean z17 = this.f221g;
        int i26 = z17 ? (i19 - i16) - this.f228n : i16;
        o2.m1[] m1VarArr = this.f216b;
        int iM = z17 ? ph5.z.M(m1VarArr) : 0;
        while (true) {
            boolean z18 = true;
            if (!z17 ? iM >= m1VarArr.length : iM < 0) {
                z18 = false;
            }
            if (!z18) {
                int i27 = this.f215a;
                Object obj = this.f227m;
                int i28 = this.f228n;
                int i29 = this.f229o;
                int i36 = this.f222h;
                int i37 = this.f223i;
                int i38 = -(!z17 ? i36 : i37);
                if (!z17) {
                    i36 = i37;
                }
                return new q0(i16, i27, obj, i28, i29, i38, i19 + i36, this.f217c, arrayList, this.f224j, this.f226l, null);
            }
            o2.m1 m1Var = m1VarArr[iM];
            int size = z17 ? 0 : arrayList.size();
            if (z16) {
                v1.b bVar = this.f218d;
                if (bVar == null) {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                jA = i3.n.a(((v1.e) bVar).a(m1Var.f316012d, i17, this.f220f), i26);
            } else {
                v1.c cVar = this.f219e;
                if (cVar == null) {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                jA = i3.n.a(i26, ((v1.f) cVar).a(m1Var.f316013e, i18));
            }
            i26 += z16 ? m1Var.f316013e : m1Var.f316012d;
            arrayList.add(size, new p0(jA, m1Var, m1VarArr[iM].g(), null));
            iM = z17 ? iM - 1 : iM + 1;
        }
    }
}
