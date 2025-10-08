package n;

import com.tencent.wcdb.support.CancellationSignal;
import java.util.HashSet;
import java.util.concurrent.Future;
import jo1.f;

/* loaded from: classes15.dex */
public final class d implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Future f307883d;

    /* renamed from: e */
    public final /* synthetic */ CancellationSignal f307884e;

    /* renamed from: f */
    public final /* synthetic */ HashSet f307885f;

    /* renamed from: g */
    public final /* synthetic */ f f307886g;

    public d(Future future, CancellationSignal cancellationSignal, HashSet hashSet, f fVar) {
        this.f307883d = future;
        this.f307884e = cancellationSignal;
        this.f307885f = hashSet;
        this.f307886g = fVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0014  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() throws java.util.concurrent.ExecutionException, java.lang.InterruptedException {
        /*
            r4 = this;
            java.util.concurrent.Future r0 = r4.f307883d
            if (r0 == 0) goto L7
            r0.get()
        L7:
            r0 = 0
            com.tencent.wcdb.support.CancellationSignal r1 = r4.f307884e
            if (r1 == 0) goto L14
            boolean r1 = r1.isCanceled()
            r2 = 1
            if (r1 != r2) goto L14
            goto L15
        L14:
            r2 = r0
        L15:
            r1 = 0
            java.lang.String r3 = "MicroMsg.CleanService"
            if (r2 != 0) goto L27
            java.lang.String r2 = "Start CompressOriginalMediaService"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r2, r1)
            io1.l0 r1 = io1.l0.f271564a
            java.util.HashSet r2 = r4.f307885f
            r1.k(r2, r0)
            goto L33
        L27:
            java.lang.String r0 = "CleanPersistOriginalMedia task cancelled"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r0, r1)
            oh5.f0 r0 = oh5.f0.f319900a
            jo1.f r1 = r4.f307886g
            r1.a(r0)
        L33:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: n.d.run():void");
    }
}
