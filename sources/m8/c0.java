package m8;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes15.dex */
public final class c0 implements g8.e {

    /* renamed from: l */
    public static final long f303088l = j9.d0.f("AC-3");

    /* renamed from: m */
    public static final long f303089m = j9.d0.f("EAC3");

    /* renamed from: n */
    public static final long f303090n = j9.d0.f("HEVC");

    /* renamed from: a */
    public final int f303091a;

    /* renamed from: b */
    public final List f303092b;

    /* renamed from: c */
    public final j9.p f303093c;

    /* renamed from: d */
    public final SparseIntArray f303094d;

    /* renamed from: e */
    public final f0 f303095e;

    /* renamed from: f */
    public final SparseArray f303096f;

    /* renamed from: g */
    public final SparseBooleanArray f303097g;

    /* renamed from: h */
    public g8.g f303098h;

    /* renamed from: i */
    public int f303099i;

    /* renamed from: j */
    public boolean f303100j;

    /* renamed from: k */
    public h0 f303101k;

    public c0(int i16, int i17) {
        this(i16, new j9.a0(0L), new e(i17, Collections.emptyList()));
    }

    @Override // g8.e
    public int a(g8.f fVar, g8.k kVar) throws InterruptedException, EOFException {
        h0 h0Var;
        j9.p pVar = this.f303093c;
        byte[] bArr = pVar.f278621a;
        int i16 = pVar.f278622b;
        if (9400 - i16 < 188) {
            int i17 = pVar.f278623c - i16;
            if (i17 > 0) {
                System.arraycopy(bArr, i16, bArr, 0, i17);
            }
            pVar.u(bArr, i17);
        }
        while (true) {
            int i18 = pVar.f278623c;
            int i19 = pVar.f278622b;
            if (i18 - i19 >= 188) {
                while (i19 < i18 && bArr[i19] != 71) {
                    i19++;
                }
                pVar.w(i19);
                int i26 = i19 + 188;
                if (i26 > i18) {
                    return 0;
                }
                int iC = pVar.c();
                if ((8388608 & iC) != 0) {
                    pVar.w(i26);
                    return 0;
                }
                boolean z16 = true;
                boolean z17 = (4194304 & iC) != 0;
                int i27 = (2096896 & iC) >> 8;
                boolean z18 = (iC & 32) != 0;
                boolean z19 = (iC & 16) != 0;
                if (this.f303091a != 2) {
                    int i28 = iC & 15;
                    SparseIntArray sparseIntArray = this.f303094d;
                    int i29 = sparseIntArray.get(i27, i28 - 1);
                    sparseIntArray.put(i27, i28);
                    if (i29 == i28) {
                        if (z19) {
                            pVar.w(i26);
                            return 0;
                        }
                    } else if (i28 == ((i29 + 1) & 15)) {
                    }
                    z16 = false;
                } else {
                    z16 = false;
                }
                if (z18) {
                    pVar.x(pVar.m());
                }
                if (z19 && (h0Var = (h0) this.f303096f.get(i27)) != null) {
                    if (z16) {
                        h0Var.b();
                    }
                    pVar.v(i26);
                    h0Var.a(pVar, z17);
                    pVar.v(i18);
                }
                pVar.w(i26);
                return 0;
            }
            int iC2 = ((g8.b) fVar).c(bArr, i18, 9400 - i18);
            if (iC2 == -1) {
                return -1;
            }
            pVar.v(i18 + iC2);
        }
    }

    public final void b() {
        this.f303097g.clear();
        SparseArray sparseArray = this.f303096f;
        sparseArray.clear();
        ((e) this.f303095e).getClass();
        SparseArray sparseArray2 = new SparseArray();
        int size = sparseArray2.size();
        for (int i16 = 0; i16 < size; i16++) {
            sparseArray.put(sparseArray2.keyAt(i16), sparseArray2.valueAt(i16));
        }
        sparseArray.put(0, new x(new a0(this)));
        this.f303101k = null;
    }

    @Override // g8.e
    public void d(g8.g gVar) {
        this.f303098h = gVar;
        gVar.n(new g8.l(-9223372036854775807L));
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0026, code lost:
    
        r1 = r1 + 1;
     */
    @Override // g8.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean e(g8.f r7) throws java.lang.InterruptedException, java.io.EOFException {
        /*
            r6 = this;
            j9.p r0 = r6.f303093c
            byte[] r0 = r0.f278621a
            r1 = r7
            g8.b r1 = (g8.b) r1
            r2 = 0
            r3 = 940(0x3ac, float:1.317E-42)
            r1.b(r0, r2, r3, r2)
            r1 = r2
        Le:
            r3 = 188(0xbc, float:2.63E-43)
            if (r1 >= r3) goto L2c
            r3 = r2
        L13:
            r4 = 5
            if (r3 != r4) goto L1d
            g8.b r7 = (g8.b) r7
            r7.f(r1)
            r7 = 1
            return r7
        L1d:
            int r4 = r3 * 188
            int r4 = r4 + r1
            r4 = r0[r4]
            r5 = 71
            if (r4 == r5) goto L29
            int r1 = r1 + 1
            goto Le
        L29:
            int r3 = r3 + 1
            goto L13
        L2c:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: m8.c0.e(g8.f):boolean");
    }

    @Override // g8.e
    public void release() {
    }

    @Override // g8.e
    public void seek(long j16, long j17) {
        List list = this.f303092b;
        int size = list.size();
        for (int i16 = 0; i16 < size; i16++) {
            ((j9.a0) list.get(i16)).f278572c = -9223372036854775807L;
        }
        this.f303093c.s();
        this.f303094d.clear();
        b();
    }

    public c0(int i16, j9.a0 a0Var, f0 f0Var) {
        f0Var.getClass();
        this.f303095e = f0Var;
        this.f303091a = i16;
        if (i16 != 1 && i16 != 2) {
            ArrayList arrayList = new ArrayList();
            this.f303092b = arrayList;
            arrayList.add(a0Var);
        } else {
            this.f303092b = Collections.singletonList(a0Var);
        }
        this.f303093c = new j9.p(9400);
        this.f303097g = new SparseBooleanArray();
        this.f303096f = new SparseArray();
        this.f303094d = new SparseIntArray();
        b();
    }
}
