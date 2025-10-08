package fn2;

import java.util.HashSet;
import java.util.concurrent.ConcurrentHashMap;
import nt0.kc;
import wq4.al2;
import wq4.yt2;

/* loaded from: classes2.dex */
public final class c {

    /* renamed from: b, reason: collision with root package name */
    public long f231982b;

    /* renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f231981a = new ConcurrentHashMap();

    /* renamed from: c, reason: collision with root package name */
    public final HashSet f231983c = new HashSet();

    public c(al2 al2Var) {
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00ed A[PHI: r10
  0x00ed: PHI (r10v6 java.lang.String) = (r10v5 java.lang.String), (r10v11 java.lang.String) binds: [B:58:0x011a, B:48:0x00ea] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(long r9, com.tencent.mm.protocal.protobuf.FinderCommentInfo r11) {
        /*
            Method dump skipped, instructions count: 290
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fn2.c.a(long, com.tencent.mm.protocal.protobuf.FinderCommentInfo):void");
    }

    public final void b(long j16, int i16, dm.g gVar) {
        b bVar;
        if (j16 == 0 || (bVar = (b) this.f231981a.get(Long.valueOf(j16))) == null) {
            return;
        }
        if (i16 != 0) {
            bVar.f231960j = i16;
            bVar.f231967q = i16;
        }
        String str = gVar != null ? gVar.f214926d : null;
        if (str == null) {
            str = "";
        }
        bVar.f231965o = str;
        bVar.f231966p = gVar != null ? gVar.f214927e : 0;
        bVar.f231970t = gVar != null ? gVar.field_averageConnectCost : 0L;
        bVar.f231969s = gVar != null ? gVar.field_connectCostTime : 0L;
        long j17 = gVar != null ? gVar.field_fileLength : 0L;
        if (j17 > 0) {
            bVar.f231956f = j17;
        }
    }

    public final void c(long j16, long j17) {
        b bVar;
        if (j16 == 0 || (bVar = (b) this.f231981a.get(Long.valueOf(j16))) == null) {
            return;
        }
        if (!(bVar.f231961k == 0)) {
            bVar = null;
        }
        if (bVar != null) {
            long jC = kc.c();
            long j18 = jC - j17;
            bVar.f231961k = j18;
            if (bVar.f231959i == -1) {
                long j19 = bVar.f231973w;
                bVar.f231959i = 1 <= j19 && j19 < jC ? jC - j19 : 0L;
            }
            if (bVar.f231954d == 2) {
                bVar.f231971u = j18;
            }
        }
    }

    public final void d(long j16) {
        b bVar;
        if (j16 == 0 || (bVar = (b) this.f231981a.get(Long.valueOf(j16))) == null || bVar.f231976z <= 0) {
            return;
        }
        long jC = kc.c();
        bVar.f231964n += jC;
        yt2 yt2Var = new yt2();
        yt2Var.set(2, Integer.valueOf((int) jC));
        yt2Var.set(1, Integer.valueOf(bVar.A));
        if (bVar.f231962l == 0) {
            yt2Var.set(0, 2);
        } else {
            yt2Var.set(0, 0);
        }
        bVar.f231975y.add(yt2Var);
        bVar.f231976z = 0L;
    }

    public final void e(long j16) {
        if (j16 == 0) {
            return;
        }
        b bVar = (b) this.f231981a.get(Long.valueOf(j16));
        HashSet hashSet = this.f231983c;
        if (bVar != null) {
            if (!(bVar.f231973w == 0)) {
                bVar = null;
            }
            if (bVar != null) {
                bVar.f231973w = kc.c();
                bVar.f231957g = hashSet.contains(Long.valueOf(j16)) ? 0L : 1L;
            }
        }
        hashSet.add(Long.valueOf(j16));
    }
}
