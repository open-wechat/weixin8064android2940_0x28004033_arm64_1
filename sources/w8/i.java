package w8;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.PrivFrame;
import j9.a0;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes15.dex */
public final class i extends u8.c {
    public static final AtomicInteger G = new AtomicInteger();
    public int A;
    public int B;
    public boolean C;
    public o D;
    public volatile boolean E;
    public volatile boolean F;

    /* renamed from: j */
    public final int f389643j;

    /* renamed from: k */
    public final int f389644k;

    /* renamed from: l */
    public final x8.a f389645l;

    /* renamed from: m */
    public final h9.k f389646m;

    /* renamed from: n */
    public final h9.n f389647n;

    /* renamed from: o */
    public final boolean f389648o;

    /* renamed from: p */
    public final boolean f389649p;

    /* renamed from: q */
    public final a0 f389650q;

    /* renamed from: r */
    public final String f389651r;

    /* renamed from: s */
    public final g8.e f389652s;

    /* renamed from: t */
    public final boolean f389653t;

    /* renamed from: u */
    public final boolean f389654u;

    /* renamed from: v */
    public final List f389655v;

    /* renamed from: w */
    public final boolean f389656w;

    /* renamed from: x */
    public final r8.i f389657x;

    /* renamed from: y */
    public final j9.p f389658y;

    /* renamed from: z */
    public g8.e f389659z;

    /* JADX WARN: Illegal instructions before constructor call */
    public i(h9.k kVar, h9.n nVar, h9.n nVar2, x8.a aVar, List list, int i16, Object obj, long j16, long j17, int i17, int i18, boolean z16, a0 a0Var, i iVar, byte[] bArr, byte[] bArr2) {
        h9.k aVar2 = (bArr == null || bArr2 == null) ? kVar : new a(kVar, bArr, bArr2);
        super(aVar2, nVar, aVar.f421361b, i16, obj, j16, j17, i17);
        this.f389644k = i18;
        this.f389647n = nVar2;
        this.f389645l = aVar;
        this.f389655v = list;
        this.f389649p = z16;
        this.f389650q = a0Var;
        this.f389648o = aVar2 instanceof a;
        String lastPathSegment = nVar.f259990a.getLastPathSegment();
        this.f389651r = lastPathSegment;
        boolean z17 = lastPathSegment.endsWith(".aac") || lastPathSegment.endsWith(".ac3") || lastPathSegment.endsWith(".ec3") || lastPathSegment.endsWith(".mp3");
        this.f389656w = z17;
        if (iVar != null) {
            this.f389657x = iVar.f389657x;
            this.f389658y = iVar.f389658y;
            this.f389652s = iVar.f389659z;
            boolean z18 = iVar.f389645l != aVar;
            this.f389653t = z18;
            this.f389654u = iVar.f389644k != i18 || z18;
        } else {
            this.f389657x = z17 ? new r8.i(null) : null;
            this.f389658y = z17 ? new j9.p(10) : null;
            this.f389652s = null;
            this.f389653t = false;
            this.f389654u = true;
        }
        this.f389646m = kVar;
        this.f389643j = G.getAndIncrement();
    }

    /* JADX WARN: Removed duplicated region for block: B:211:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x019e A[Catch: all -> 0x01e7, TryCatch #1 {all -> 0x01e7, blocks: (B:292:0x018c, B:294:0x019e, B:296:0x01a6, B:298:0x01af, B:297:0x01ad, B:300:0x01b7, B:309:0x01d5, B:307:0x01ca, B:308:0x01d4, B:302:0x01be, B:304:0x01c2), top: B:317:0x018c, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:300:0x01b7 A[Catch: all -> 0x01e7, TRY_LEAVE, TryCatch #1 {all -> 0x01e7, blocks: (B:292:0x018c, B:294:0x019e, B:296:0x01a6, B:298:0x01af, B:297:0x01ad, B:300:0x01b7, B:309:0x01d5, B:307:0x01ca, B:308:0x01d4, B:302:0x01be, B:304:0x01c2), top: B:317:0x018c, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:320:0x01be A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // h9.e0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a() {
        /*
            Method dump skipped, instructions count: 495
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: w8.i.a():void");
    }

    @Override // h9.e0
    public boolean b() {
        return this.E;
    }

    @Override // h9.e0
    public void c() {
        this.E = true;
    }

    @Override // u8.a
    public long d() {
        return this.B;
    }

    public final g8.e e(long j16) {
        g8.e aVar;
        String str = this.f389651r;
        if (str.endsWith(".aac")) {
            aVar = new m8.c(j16);
        } else if (str.endsWith(".ac3") || str.endsWith(".ec3")) {
            aVar = new m8.a(j16);
        } else {
            if (!str.endsWith(".mp3")) {
                throw new IllegalArgumentException("Unknown extension for audio file: " + str);
            }
            aVar = new j8.c(0, j16);
        }
        aVar.d(this.D);
        return aVar;
    }

    public final long f(g8.f fVar) {
        Metadata metadataB;
        ((g8.b) fVar).f236655e = 0;
        j9.p pVar = this.f389658y;
        g8.b bVar = (g8.b) fVar;
        if (!bVar.b(pVar.f278621a, 0, 10, true)) {
            return -9223372036854775807L;
        }
        pVar.t(10);
        if (pVar.o() != r8.i.f343102a) {
            return -9223372036854775807L;
        }
        pVar.x(3);
        int iL = pVar.l();
        int i16 = iL + 10;
        if (i16 > pVar.a()) {
            byte[] bArr = pVar.f278621a;
            pVar.t(i16);
            System.arraycopy(bArr, 0, pVar.f278621a, 0, 10);
        }
        if (!bVar.b(pVar.f278621a, 10, iL, true) || (metadataB = this.f389657x.b(pVar.f278621a, iL)) == null) {
            return -9223372036854775807L;
        }
        for (Metadata.Entry entry : metadataB.f25733d) {
            if (entry instanceof PrivFrame) {
                PrivFrame privFrame = (PrivFrame) entry;
                if ("com.apple.streaming.transportStreamTimestamp".equals(privFrame.f25764e)) {
                    System.arraycopy(privFrame.f25765f, 0, pVar.f278621a, 0, 8);
                    pVar.t(8);
                    return pVar.h();
                }
            }
        }
        return -9223372036854775807L;
    }
}
