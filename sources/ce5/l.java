package ce5;

import android.os.SystemClock;
import ee5.v;
import java.util.concurrent.TimeUnit;
import rd5.v0;

/* loaded from: classes11.dex */
public class l {

    /* renamed from: a, reason: collision with root package name */
    public final f f23289a;

    /* renamed from: b, reason: collision with root package name */
    public final j f23290b;

    /* renamed from: c, reason: collision with root package name */
    public final q f23291c = new q();

    public l(rd5.c cVar) {
        this.f23289a = new f(cVar.f344479b, cVar.f344478a);
        this.f23290b = new j(cVar.f344480c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0057  */
    /* JADX WARN: Type inference failed for: r4v0, types: [ce5.j] */
    /* JADX WARN: Type inference failed for: r4v1, types: [ce5.f] */
    /* JADX WARN: Type inference failed for: r4v2, types: [ce5.k] */
    /* JADX WARN: Type inference failed for: r5v0, types: [ce5.l] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public de5.c a(de5.l r6, boolean r7) {
        /*
            r5 = this;
            java.lang.Object r0 = r6.f210811o
            boolean r1 = r0 instanceof de5.a
            r2 = 1
            r3 = 0
            ce5.j r4 = r5.f23290b
            if (r1 == 0) goto L27
            de5.a r0 = (de5.a) r0
            java.lang.String r1 = r6.getKey()
            boolean r0 = r0.h(r1)
            if (r0 == 0) goto L27
            ce5.i r0 = r4.f23287e
            java.util.concurrent.BlockingQueue r0 = r0.getQueue()
            int r0 = r0.size()
            if (r0 <= 0) goto L23
            goto L24
        L23:
            r2 = r3
        L24:
            if (r2 == 0) goto L59
            goto L57
        L27:
            vd5.g r0 = wd5.g.f391266a
            if (r0 == 0) goto L47
            java.lang.String r1 = r6.getKey()
            boolean r0 = r0.h(r1)
            if (r0 == 0) goto L36
            goto L57
        L36:
            ce5.i r0 = r4.f23287e
            java.util.concurrent.BlockingQueue r0 = r0.getQueue()
            int r0 = r0.size()
            if (r0 <= 0) goto L43
            goto L44
        L43:
            r2 = r3
        L44:
            if (r2 == 0) goto L59
            goto L57
        L47:
            ce5.i r0 = r4.f23287e
            java.util.concurrent.BlockingQueue r0 = r0.getQueue()
            int r0 = r0.size()
            if (r0 <= 0) goto L54
            goto L55
        L54:
            r2 = r3
        L55:
            if (r2 == 0) goto L59
        L57:
            ce5.f r4 = r5.f23289a
        L59:
            r5.b(r6, r7, r4)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ce5.l.a(de5.l, boolean):de5.c");
    }

    public final de5.c b(de5.l lVar, boolean z16, k kVar) {
        lVar.f210814r = kVar;
        SystemClock.uptimeMillis();
        if (lVar instanceof v) {
            v vVar = (v) lVar;
            vVar.f220810y.f220771b.d(z16 ? -2147483648L : lVar.getDelay(TimeUnit.MILLISECONDS), vVar);
        } else {
            ((b) lVar.f210814r).c(lVar);
        }
        return lVar;
    }

    public de5.c c(de5.l lVar, boolean z16) {
        q qVar = this.f23291c;
        lVar.f210814r = qVar;
        SystemClock.uptimeMillis();
        if (!z16) {
            return new v0(qVar.c(lVar));
        }
        qVar.f23295e.f23294d.postAtFrontOfQueue(lVar);
        return new v0(lVar);
    }
}
