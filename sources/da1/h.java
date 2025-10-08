package da1;

import java.util.LinkedList;

/* loaded from: classes3.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public volatile int f209384a;

    /* renamed from: b, reason: collision with root package name */
    public final LinkedList f209385b = new LinkedList();

    public h(int i16) {
        this.f209384a = i16;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(java.lang.Runnable r2) {
        /*
            r1 = this;
            monitor-enter(r1)
            if (r2 == 0) goto L8
            java.util.LinkedList r0 = r1.f209385b     // Catch: java.lang.Throwable -> L41
            r0.addLast(r2)     // Catch: java.lang.Throwable -> L41
        L8:
            int r2 = r1.f209384a     // Catch: java.lang.Throwable -> L41
            int r2 = r2 + (-1)
            r1.f209384a = r2     // Catch: java.lang.Throwable -> L41
            if (r2 > 0) goto L28
            java.util.LinkedList r2 = r1.f209385b     // Catch: java.lang.Throwable -> L41
            int r2 = r2.size()     // Catch: java.lang.Throwable -> L41
            if (r2 <= 0) goto L28
            java.util.LinkedList r2 = new java.util.LinkedList     // Catch: java.lang.Throwable -> L41
            r2.<init>()     // Catch: java.lang.Throwable -> L41
            java.util.LinkedList r0 = r1.f209385b     // Catch: java.lang.Throwable -> L41
            r2.addAll(r0)     // Catch: java.lang.Throwable -> L41
            java.util.LinkedList r0 = r1.f209385b     // Catch: java.lang.Throwable -> L41
            r0.clear()     // Catch: java.lang.Throwable -> L41
            goto L29
        L28:
            r2 = 0
        L29:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L41
            if (r2 == 0) goto L40
            java.util.Iterator r2 = r2.iterator()
        L30:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L40
            java.lang.Object r0 = r2.next()
            java.lang.Runnable r0 = (java.lang.Runnable) r0
            r0.run()
            goto L30
        L40:
            return
        L41:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L41
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: da1.h.a(java.lang.Runnable):void");
    }
}
