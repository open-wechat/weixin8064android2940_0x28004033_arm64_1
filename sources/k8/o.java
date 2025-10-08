package k8;

import com.tencent.wcdb.core.Database;
import j9.d0;
import java.util.Stack;

/* loaded from: classes15.dex */
public final class o implements g8.e, g8.m {

    /* renamed from: p, reason: collision with root package name */
    public static final int f287051p = d0.f("qt  ");

    /* renamed from: e, reason: collision with root package name */
    public int f287056e;

    /* renamed from: f, reason: collision with root package name */
    public int f287057f;

    /* renamed from: g, reason: collision with root package name */
    public long f287058g;

    /* renamed from: h, reason: collision with root package name */
    public int f287059h;

    /* renamed from: i, reason: collision with root package name */
    public j9.p f287060i;

    /* renamed from: j, reason: collision with root package name */
    public int f287061j;

    /* renamed from: k, reason: collision with root package name */
    public int f287062k;

    /* renamed from: l, reason: collision with root package name */
    public g8.g f287063l;

    /* renamed from: m, reason: collision with root package name */
    public n[] f287064m;

    /* renamed from: n, reason: collision with root package name */
    public long f287065n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f287066o;

    /* renamed from: c, reason: collision with root package name */
    public final j9.p f287054c = new j9.p(16);

    /* renamed from: d, reason: collision with root package name */
    public final Stack f287055d = new Stack();

    /* renamed from: a, reason: collision with root package name */
    public final j9.p f287052a = new j9.p(j9.n.f278613a);

    /* renamed from: b, reason: collision with root package name */
    public final j9.p f287053b = new j9.p(4);

    public o(int i16) {
    }

    /* JADX WARN: Removed duplicated region for block: B:171:0x0187 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x02c8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:174:0x02c9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0006 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0006 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0200  */
    @Override // g8.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int a(g8.f r25, g8.k r26) throws c8.x, java.lang.InterruptedException, java.lang.NumberFormatException, java.io.EOFException {
        /*
            Method dump skipped, instructions count: 721
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: k8.o.a(g8.f, g8.k):int");
    }

    @Override // g8.m
    public boolean b() {
        return true;
    }

    @Override // g8.m
    public long c(long j16) {
        int i16;
        n[] nVarArr = this.f287064m;
        long j17 = Database.DictDefaultMatchValue;
        for (n nVar : nVarArr) {
            t tVar = nVar.f287048b;
            int iC = d0.c(tVar.f287105e, j16, true, false);
            while (true) {
                i16 = -1;
                if (iC < 0) {
                    iC = -1;
                    break;
                }
                if ((tVar.f287106f[iC] & 1) != 0) {
                    break;
                }
                iC--;
            }
            if (iC == -1) {
                long[] jArr = tVar.f287105e;
                int iB = d0.b(jArr, j16, true, false);
                while (true) {
                    if (iB >= jArr.length) {
                        break;
                    }
                    if ((tVar.f287106f[iB] & 1) != 0) {
                        i16 = iB;
                        break;
                    }
                    iB++;
                }
                iC = i16;
            }
            long j18 = tVar.f287102b[iC];
            if (j18 < j17) {
                j17 = j18;
            }
        }
        return j17;
    }

    @Override // g8.e
    public void d(g8.g gVar) {
        this.f287063l = gVar;
    }

    @Override // g8.e
    public boolean e(g8.f fVar) {
        return p.a(fVar, false);
    }

    @Override // g8.m
    public long g() {
        return this.f287065n;
    }

    /* JADX WARN: Code restructure failed: missing block: B:409:0x09bd, code lost:
    
        if (r0.f287056e == 2) goto L411;
     */
    /* JADX WARN: Code restructure failed: missing block: B:410:0x09bf, code lost:
    
        r73.f287056e = 0;
        r73.f287059h = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:412:0x09c9, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:463:?, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:142:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x04c8  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x055a  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x05f9  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0600  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x063d  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0642  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0644  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x0650  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x06a0  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x06a2  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x06a6  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x06a9  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x06ac  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x06af  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x06b2  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x06b4  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x06b8  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x06bb  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x06c6  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x0773 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:372:0x077b  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x077d  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x0784  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x079c  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x07ad  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void h(long r74) throws c8.x, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 2506
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: k8.o.h(long):void");
    }

    @Override // g8.e
    public void release() {
    }

    @Override // g8.e
    public void seek(long j16, long j17) {
        int i16;
        this.f287055d.clear();
        this.f287059h = 0;
        this.f287061j = 0;
        this.f287062k = 0;
        if (j16 == 0) {
            this.f287056e = 0;
            this.f287059h = 0;
            return;
        }
        n[] nVarArr = this.f287064m;
        if (nVarArr != null) {
            for (n nVar : nVarArr) {
                t tVar = nVar.f287048b;
                int iC = d0.c(tVar.f287105e, j17, true, false);
                while (true) {
                    i16 = -1;
                    if (iC < 0) {
                        iC = -1;
                        break;
                    } else if ((tVar.f287106f[iC] & 1) != 0) {
                        break;
                    } else {
                        iC--;
                    }
                }
                if (iC == -1) {
                    long[] jArr = tVar.f287105e;
                    int iB = d0.b(jArr, j17, true, false);
                    while (true) {
                        if (iB >= jArr.length) {
                            break;
                        }
                        if ((tVar.f287106f[iB] & 1) != 0) {
                            i16 = iB;
                            break;
                        }
                        iB++;
                    }
                    iC = i16;
                }
                nVar.f287050d = iC;
            }
        }
    }
}
