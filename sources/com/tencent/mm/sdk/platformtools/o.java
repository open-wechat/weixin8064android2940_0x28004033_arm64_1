package com.tencent.mm.sdk.platformtools;

/* loaded from: classes.dex */
public abstract class o {

    /* renamed from: a, reason: collision with root package name */
    public final long f182385a;

    /* renamed from: b, reason: collision with root package name */
    public final int f182386b;

    /* renamed from: c, reason: collision with root package name */
    public final String f182387c;

    /* renamed from: d, reason: collision with root package name */
    public final long[] f182388d;

    /* renamed from: e, reason: collision with root package name */
    public long f182389e;

    public o(long j16, int i16, int i17, kotlin.jvm.internal.i iVar) {
        j16 = (i17 & 1) != 0 ? 900L : j16;
        i16 = (i17 & 2) != 0 ? 3 : i16;
        this.f182385a = j16;
        this.f182386b = i16;
        StringBuilder sb6 = new StringBuilder("_slots_id");
        sb6.append(j16 == 900 ? "" : "_" + j16);
        sb6.append('_');
        this.f182387c = sb6.toString();
        long[] jArr = new long[i16];
        for (int i18 = 0; i18 < i16; i18++) {
            jArr[i18] = -1;
        }
        this.f182388d = jArr;
        this.f182389e = System.currentTimeMillis() / (this.f182385a * 1000);
    }

    public static /* synthetic */ Object h(o oVar, String str, long j16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getSlotByKey");
        }
        if ((i16 & 2) != 0) {
            j16 = -1;
        }
        return oVar.g(str, j16);
    }

    public final void a() {
        int i16 = this.f182386b;
        if (i16 < 0) {
            return;
        }
        int i17 = 0;
        while (true) {
            b(-1L, h(this, e(i17), 0L, 2, null));
            if (i17 == i16) {
                return;
            } else {
                i17++;
            }
        }
    }

    public abstract void b(long j16, Object obj);

    public abstract boolean c(Object obj, String str);

    public final Object d(String key) {
        kotlin.jvm.internal.o.g(key, "key");
        k();
        long jCurrentTimeMillis = System.currentTimeMillis() / (this.f182385a * 1000);
        int i16 = this.f182386b;
        long j16 = i16;
        long j17 = (jCurrentTimeMillis % j16) + j16;
        long j18 = 3;
        int i17 = (int) (j17 % j18);
        Object objG = g(e(i17), jCurrentTimeMillis);
        boolean zC = c(objG, key);
        long[] jArr = this.f182388d;
        if (zC) {
            jArr[i17] = -1;
        } else {
            objG = null;
        }
        if (objG != null) {
            return objG;
        }
        long j19 = jCurrentTimeMillis - 1;
        long j26 = i16;
        int i18 = (int) (((j19 % j26) + j26) % j18);
        Object objG2 = g(e(i18), j19);
        if (c(objG2, key)) {
            jArr[i18] = -1;
        } else {
            objG2 = null;
        }
        if (objG2 != null) {
            return objG2;
        }
        return null;
    }

    public final String e(int i16) {
        return f() + (i16 % this.f182386b);
    }

    public String f() {
        return this.f182387c;
    }

    public abstract Object g(String str, long j16);

    public final Object i() {
        k();
        long jCurrentTimeMillis = System.currentTimeMillis() / (this.f182385a * 1000);
        long j16 = this.f182386b;
        return g(e((int) (((jCurrentTimeMillis % j16) + j16) % 3)), jCurrentTimeMillis);
    }

    public abstract void j(String str, long j16);

    public final void k() {
        long[] jArr;
        int i16;
        long jCurrentTimeMillis = System.currentTimeMillis() / (this.f182385a * 1000);
        boolean z16 = this.f182389e != jCurrentTimeMillis;
        this.f182389e = jCurrentTimeMillis;
        long j16 = jCurrentTimeMillis - 1;
        long j17 = jCurrentTimeMillis + 1;
        if (j16 > j17) {
            return;
        }
        long j18 = j16;
        while (true) {
            long j19 = this.f182386b;
            int i17 = (int) (((j18 % j19) + j19) % 3);
            String strE = e(i17);
            long[] jArr2 = this.f182388d;
            if (z16 || jArr2[i17] != j18) {
                if (l(strE, j18)) {
                    jArr = jArr2;
                    i16 = i17;
                } else {
                    jArr = jArr2;
                    i16 = i17;
                    b(j18, h(this, strE, 0L, 2, null));
                    if (j18 == jCurrentTimeMillis) {
                        j(strE, j18);
                    }
                }
                jArr[i16] = j18;
            }
            if (j18 == j17) {
                return;
            } else {
                j18++;
            }
        }
    }

    public abstract boolean l(String str, long j16);
}
