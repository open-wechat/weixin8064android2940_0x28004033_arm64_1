package qu1;

/* loaded from: classes10.dex */
public final class w implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ x f340225d;

    public w(x xVar) {
        this.f340225d = xVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0020  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() {
        /*
            r8 = this;
            qu1.x r0 = r8.f340225d
            qu1.u r1 = r0.f340232m
            qu1.u r2 = qu1.u.f340222f
            if (r1 != r2) goto L9
            return
        L9:
            long r1 = r0.f340234o
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 <= 0) goto L20
            long r1 = android.os.SystemClock.uptimeMillis()
            long r3 = r0.f340234o
            long r1 = r1 - r3
            r3 = 1000(0x3e8, double:4.94E-321)
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 > 0) goto L20
            float r1 = (float) r1
            goto L23
        L20:
            r1 = 1099257173(0x41855555, float:16.666666)
        L23:
            qu1.u r2 = r0.f340232m
            qu1.u r3 = qu1.u.f340220d
            r4 = 1000(0x3e8, float:1.401E-42)
            r5 = 0
            r6 = 0
            java.lang.String r7 = "recyclerView"
            if (r2 != r3) goto L44
            androidx.recyclerview.widget.RecyclerView r2 = r0.f340227e
            if (r2 == 0) goto L40
            int r3 = r0.f340233n
            int r3 = -r3
            float r3 = (float) r3
            float r4 = (float) r4
            float r1 = r1 / r4
            float r3 = r3 * r1
            int r1 = (int) r3
            r2.scrollBy(r5, r1)
            goto L52
        L40:
            kotlin.jvm.internal.o.o(r7)
            throw r6
        L44:
            androidx.recyclerview.widget.RecyclerView r2 = r0.f340227e
            if (r2 == 0) goto L71
            int r3 = r0.f340233n
            float r3 = (float) r3
            float r4 = (float) r4
            float r1 = r1 / r4
            float r3 = r3 * r1
            int r1 = (int) r3
            r2.scrollBy(r5, r1)
        L52:
            long r1 = android.os.SystemClock.uptimeMillis()
            r0.f340234o = r1
            androidx.recyclerview.widget.RecyclerView r1 = r0.f340227e
            if (r1 == 0) goto L6d
            r1.removeCallbacks(r8)
            androidx.recyclerview.widget.RecyclerView r0 = r0.f340227e
            if (r0 == 0) goto L69
            java.util.WeakHashMap r1 = g4.o1.f235921a
            g4.x0.m(r0, r8)
            return
        L69:
            kotlin.jvm.internal.o.o(r7)
            throw r6
        L6d:
            kotlin.jvm.internal.o.o(r7)
            throw r6
        L71:
            kotlin.jvm.internal.o.o(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: qu1.w.run():void");
    }
}
