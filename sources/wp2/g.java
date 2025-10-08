package wp2;

import java.util.List;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class g extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f394230d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f394231e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f394232f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(List list, String str, int i16) {
        super(0);
        this.f394230d = list;
        this.f394231e = str;
        this.f394232f = i16;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x004d A[Catch: all -> 0x006b, TRY_LEAVE, TryCatch #0 {, blocks: (B:5:0x000b, B:6:0x000f, B:8:0x0015, B:9:0x003b, B:11:0x004d), top: B:18:0x000b }] */
    @Override // di5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke() {
        /*
            r10 = this;
            wp2.i r0 = wp2.i.f394236a
            java.util.List r1 = r10.f394230d
            java.lang.String r2 = r10.f394231e
            int r3 = r10.f394232f
            monitor-enter(r0)
            if (r1 == 0) goto L3b
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L6b
        Lf:
            boolean r4 = r1.hasNext()     // Catch: java.lang.Throwable -> L6b
            if (r4 == 0) goto L3b
            java.lang.Object r4 = r1.next()     // Catch: java.lang.Throwable -> L6b
            oh5.l r4 = (oh5.l) r4     // Catch: java.lang.Throwable -> L6b
            java.lang.Object r5 = r4.f319907d     // Catch: java.lang.Throwable -> L6b
            java.lang.String r5 = (java.lang.String) r5     // Catch: java.lang.Throwable -> L6b
            java.lang.Object r4 = r4.f319908e     // Catch: java.lang.Throwable -> L6b
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Throwable -> L6b
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L6b
            r6.<init>()     // Catch: java.lang.Throwable -> L6b
            r6.append(r5)     // Catch: java.lang.Throwable -> L6b
            r5 = 45
            r6.append(r5)     // Catch: java.lang.Throwable -> L6b
            r6.append(r4)     // Catch: java.lang.Throwable -> L6b
            java.lang.String r4 = r6.toString()     // Catch: java.lang.Throwable -> L6b
            wp2.i.a(r0, r2, r4)     // Catch: java.lang.Throwable -> L6b
            goto Lf
        L3b:
            java.lang.String r1 = "_totalCount_"
            wp2.i.a(r0, r2, r1)     // Catch: java.lang.Throwable -> L6b
            java.util.HashMap r1 = wp2.i.f394240e     // Catch: java.lang.Throwable -> L6b
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Throwable -> L6b
            r1.put(r2, r3)     // Catch: java.lang.Throwable -> L6b
            kotlinx.coroutines.q2 r1 = wp2.i.f394241f     // Catch: java.lang.Throwable -> L6b
            if (r1 != 0) goto L67
            java.lang.String r1 = "Finder.LiveBatchReporter"
            java.lang.String r2 = "start"
            r3 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r1, r2, r3)     // Catch: java.lang.Throwable -> L6b
            kotlinx.coroutines.h2 r4 = kotlinx.coroutines.h2.f293122d     // Catch: java.lang.Throwable -> L6b
            kotlinx.coroutines.o0 r5 = kotlinx.coroutines.p1.f293216c     // Catch: java.lang.Throwable -> L6b
            r6 = 0
            wp2.h r7 = new wp2.h     // Catch: java.lang.Throwable -> L6b
            r7.<init>(r0, r3)     // Catch: java.lang.Throwable -> L6b
            r8 = 2
            r9 = 0
            kotlinx.coroutines.q2 r1 = kotlinx.coroutines.l.d(r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L6b
            wp2.i.f394241f = r1     // Catch: java.lang.Throwable -> L6b
        L67:
            monitor-exit(r0)
            oh5.f0 r0 = oh5.f0.f319900a
            return r0
        L6b:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: wp2.g.invoke():java.lang.Object");
    }
}
