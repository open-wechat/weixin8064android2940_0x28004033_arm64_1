package k8;

import android.util.SparseArray;
import c8.x;
import com.google.android.exoplayer2.Format;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import com.tencent.wcdb.core.Database;
import j9.a0;
import j9.d0;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Stack;

/* loaded from: classes15.dex */
public final class l implements g8.e {
    public static final int E = d0.f("seig");
    public static final byte[] F = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
    public g8.g A;
    public g8.o B;
    public g8.o[] C;
    public boolean D;

    /* renamed from: a, reason: collision with root package name */
    public final int f286995a;

    /* renamed from: h, reason: collision with root package name */
    public final a0 f287002h;

    /* renamed from: n, reason: collision with root package name */
    public int f287008n;

    /* renamed from: o, reason: collision with root package name */
    public long f287009o;

    /* renamed from: q, reason: collision with root package name */
    public j9.p f287011q;

    /* renamed from: r, reason: collision with root package name */
    public long f287012r;

    /* renamed from: s, reason: collision with root package name */
    public int f287013s;

    /* renamed from: v, reason: collision with root package name */
    public k f287016v;

    /* renamed from: w, reason: collision with root package name */
    public int f287017w;

    /* renamed from: x, reason: collision with root package name */
    public int f287018x;

    /* renamed from: y, reason: collision with root package name */
    public int f287019y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f287020z;

    /* renamed from: i, reason: collision with root package name */
    public final j9.p f287003i = new j9.p(16);

    /* renamed from: c, reason: collision with root package name */
    public final j9.p f286997c = new j9.p(j9.n.f278613a);

    /* renamed from: d, reason: collision with root package name */
    public final j9.p f286998d = new j9.p(5);

    /* renamed from: e, reason: collision with root package name */
    public final j9.p f286999e = new j9.p();

    /* renamed from: f, reason: collision with root package name */
    public final j9.p f287000f = new j9.p(1);

    /* renamed from: g, reason: collision with root package name */
    public final j9.p f287001g = new j9.p();

    /* renamed from: j, reason: collision with root package name */
    public final byte[] f287004j = new byte[16];

    /* renamed from: k, reason: collision with root package name */
    public final Stack f287005k = new Stack();

    /* renamed from: l, reason: collision with root package name */
    public final LinkedList f287006l = new LinkedList();

    /* renamed from: b, reason: collision with root package name */
    public final SparseArray f286996b = new SparseArray();

    /* renamed from: t, reason: collision with root package name */
    public long f287014t = -9223372036854775807L;

    /* renamed from: u, reason: collision with root package name */
    public long f287015u = -9223372036854775807L;

    /* renamed from: m, reason: collision with root package name */
    public int f287007m = 0;

    /* renamed from: p, reason: collision with root package name */
    public int f287010p = 0;

    public l(int i16, a0 a0Var) {
        this.f286995a = i16 | 0;
        this.f287002h = a0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0094 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.android.exoplayer2.drm.DrmInitData b(java.util.List r14) {
        /*
            int r0 = r14.size()
            r1 = 0
            r2 = 0
            r4 = r1
            r3 = r2
        L8:
            if (r3 >= r0) goto L98
            java.lang.Object r5 = r14.get(r3)
            k8.b r5 = (k8.b) r5
            int r6 = r5.f286957a
            int r7 = k8.c.V
            if (r6 != r7) goto L94
            if (r4 != 0) goto L1d
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
        L1d:
            j9.p r5 = r5.P0
            byte[] r5 = r5.f278621a
            j9.p r6 = new j9.p
            r6.<init>(r5)
            int r8 = r6.f278623c
            r9 = 32
            if (r8 >= r9) goto L2d
            goto L74
        L2d:
            r6.w(r2)
            int r8 = r6.c()
            int r9 = r6.f278623c
            int r10 = r6.f278622b
            int r9 = r9 - r10
            int r9 = r9 + 4
            if (r8 == r9) goto L3e
            goto L74
        L3e:
            int r8 = r6.c()
            if (r8 == r7) goto L45
            goto L74
        L45:
            int r7 = r6.c()
            int r7 = r7 >> 24
            r7 = r7 & 255(0xff, float:3.57E-43)
            r8 = 1
            if (r7 <= r8) goto L51
            goto L74
        L51:
            java.util.UUID r9 = new java.util.UUID
            long r10 = r6.h()
            long r12 = r6.h()
            r9.<init>(r10, r12)
            if (r7 != r8) goto L69
            int r7 = r6.p()
            int r7 = r7 * 16
            r6.x(r7)
        L69:
            int r7 = r6.p()
            int r8 = r6.f278623c
            int r10 = r6.f278622b
            int r8 = r8 - r10
            if (r7 == r8) goto L76
        L74:
            r6 = r1
            goto L7f
        L76:
            byte[] r8 = new byte[r7]
            r6.b(r8, r2, r7)
            android.util.Pair r6 = android.util.Pair.create(r9, r8)
        L7f:
            if (r6 != 0) goto L83
            r6 = r1
            goto L87
        L83:
            java.lang.Object r6 = r6.first
            java.util.UUID r6 = (java.util.UUID) r6
        L87:
            if (r6 != 0) goto L8a
            goto L94
        L8a:
            com.google.android.exoplayer2.drm.DrmInitData$SchemeData r7 = new com.google.android.exoplayer2.drm.DrmInitData$SchemeData
            java.lang.String r8 = "video/mp4"
            r7.<init>(r6, r1, r8, r5)
            r4.add(r7)
        L94:
            int r3 = r3 + 1
            goto L8
        L98:
            if (r4 != 0) goto L9b
            goto Lac
        L9b:
            com.google.android.exoplayer2.drm.DrmInitData r1 = new com.google.android.exoplayer2.drm.DrmInitData
            int r14 = r4.size()
            com.google.android.exoplayer2.drm.DrmInitData$SchemeData[] r14 = new com.google.android.exoplayer2.drm.DrmInitData.SchemeData[r14]
            java.lang.Object[] r14 = r4.toArray(r14)
            com.google.android.exoplayer2.drm.DrmInitData$SchemeData[] r14 = (com.google.android.exoplayer2.drm.DrmInitData.SchemeData[]) r14
            r1.<init>(r2, r14)
        Lac:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: k8.l.b(java.util.List):com.google.android.exoplayer2.drm.DrmInitData");
    }

    public static void f(j9.p pVar, int i16, s sVar) throws x {
        pVar.w(i16 + 8);
        int iC = pVar.c();
        int i17 = c.f286907b;
        int i18 = iC & 16777215;
        if ((i18 & 1) != 0) {
            throw new x("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        boolean z16 = (i18 & 2) != 0;
        int iP = pVar.p();
        if (iP != sVar.f287087e) {
            throw new x("Length mismatch: " + iP + ", " + sVar.f287087e);
        }
        Arrays.fill(sVar.f287095m, 0, iP, z16);
        int i19 = pVar.f278623c - pVar.f278622b;
        j9.p pVar2 = sVar.f287098p;
        if (pVar2 == null || pVar2.f278623c < i19) {
            sVar.f287098p = new j9.p(i19);
        }
        sVar.f287097o = i19;
        sVar.f287094l = true;
        sVar.f287099q = true;
        pVar.b(sVar.f287098p.f278621a, 0, i19);
        sVar.f287098p.w(0);
        sVar.f287099q = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0262 A[LOOP:5: B:112:0x025c->B:114:0x0262, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0490  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x04a8  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x04de  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x02aa A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:297:0x061e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0614 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0002 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0004 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0200 A[LOOP:6: B:93:0x0200->B:95:0x0206, LOOP_START] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0223  */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v13 */
    @Override // g8.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int a(g8.f r29, g8.k r30) throws c8.x, java.lang.InterruptedException, java.io.EOFException {
        /*
            Method dump skipped, instructions count: 1574
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: k8.l.a(g8.f, g8.k):int");
    }

    public final void c() {
        int i16 = this.f286995a;
        int i17 = i16 & 4;
        SparseArray sparseArray = this.f286996b;
        if (i17 != 0 && this.B == null) {
            g8.o oVarK = this.A.k(sparseArray.size(), 4);
            this.B = oVarK;
            oVarK.a(Format.e(null, MimeTypes.APPLICATION_EMSG, Database.DictDefaultMatchValue));
        }
        if ((i16 & 8) == 0 || this.C != null) {
            return;
        }
        g8.o oVarK2 = this.A.k(sparseArray.size() + 1, 3);
        oVarK2.a(Format.h(null, MimeTypes.APPLICATION_CEA608, 0, null, null));
        this.C = new g8.o[]{oVarK2};
    }

    @Override // g8.e
    public void d(g8.g gVar) {
        this.A = gVar;
    }

    @Override // g8.e
    public boolean e(g8.f fVar) {
        return p.a(fVar, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:313:0x0736, code lost:
    
        r7 = r0;
        r7.f287007m = 0;
        r7.f287010p = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:314:0x073c, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:156:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0399  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0609  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0611  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void g(long r56) throws c8.x {
        /*
            Method dump skipped, instructions count: 1853
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: k8.l.g(long):void");
    }

    @Override // g8.e
    public void release() {
    }

    @Override // g8.e
    public void seek(long j16, long j17) {
        SparseArray sparseArray = this.f286996b;
        int size = sparseArray.size();
        for (int i16 = 0; i16 < size; i16++) {
            ((k) sparseArray.valueAt(i16)).b();
        }
        this.f287006l.clear();
        this.f287013s = 0;
        this.f287005k.clear();
        this.f287007m = 0;
        this.f287010p = 0;
    }
}
