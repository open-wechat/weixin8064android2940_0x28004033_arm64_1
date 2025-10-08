package fo1;

import com.tencent.mm.plugin.choosemsgfile.logic.ui.w;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;

/* loaded from: classes13.dex */
public class f extends e {

    /* renamed from: f, reason: collision with root package name */
    public rn0.q f232283f;

    /* renamed from: g, reason: collision with root package name */
    public String f232284g;

    public f(w wVar, i8 i8Var, String str) {
        super(wVar, i8Var);
    }

    @Override // fo1.a
    public String c() {
        return p() != null ? x8.u1(p().f347455n, "") : "";
    }

    @Override // fo1.a
    public String d() {
        return p() != null ? p().f347423f : "";
    }

    @Override // fo1.a
    public long e() {
        if (p() != null) {
            return p().f347447l;
        }
        return 0L;
    }

    @Override // fo1.a
    public int h() {
        return 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001d  */
    @Override // fo1.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void k(android.view.View r5, fo1.a r6) {
        /*
            r4 = this;
            go1.b r5 = r4.a()
            long r0 = r4.f()
            monitor-enter(r5)
            java.util.Set r6 = r5.f254803d     // Catch: java.lang.Throwable -> L54
            r2 = 1
            r3 = 0
            if (r6 == 0) goto L1d
            java.lang.Long r0 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Throwable -> L54
            java.util.HashSet r6 = (java.util.HashSet) r6     // Catch: java.lang.Throwable -> L54
            boolean r6 = r6.contains(r0)     // Catch: java.lang.Throwable -> L54
            if (r6 == 0) goto L1d
            r6 = r2
            goto L1e
        L1d:
            r6 = r3
        L1e:
            monitor-exit(r5)
            if (r6 != 0) goto L53
            int r5 = r4.f232277e
            r6 = 4
            if (r5 == r6) goto L2b
            r6 = 5
            if (r5 != r6) goto L2a
            goto L2b
        L2a:
            r2 = r3
        L2b:
            if (r2 == 0) goto L2e
            goto L53
        L2e:
            boolean r5 = r4.i()
            if (r5 == 0) goto L46
            android.content.Context r5 = r4.b()
            long r0 = r4.f()
            com.tencent.mm.storage.i8 r6 = r4.f232274b
            java.lang.String r6 = r6.V0()
            go1.d.c(r5, r0, r6)
            goto L53
        L46:
            android.content.Context r5 = r4.b()
            go1.b r6 = r4.a()
            int r6 = r6.f254800a
            go1.d.h(r5, r6)
        L53:
            return
        L54:
            r6 = move-exception
            monitor-exit(r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: fo1.f.k(android.view.View, fo1.a):void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:193:0x031f  */
    @Override // fo1.e, fo1.a
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void j(fo1.o r3, int r4, fo1.a r5) {
        /*
            Method dump skipped, instructions count: 1186
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fo1.f.j(fo1.o, int, fo1.a):void");
    }

    public final rn0.q p() {
        if (this.f232283f == null) {
            this.f232283f = rn0.q.u(this.f232274b.j());
        }
        return this.f232283f;
    }
}
