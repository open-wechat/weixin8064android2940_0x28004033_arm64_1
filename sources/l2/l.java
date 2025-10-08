package l2;

import java.util.List;

/* loaded from: classes12.dex */
public final class l {

    /* renamed from: a */
    public final List f295200a;

    /* renamed from: b */
    public final g f295201b;

    /* renamed from: c */
    public int f295202c;

    /* JADX WARN: Removed duplicated region for block: B:73:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public l(java.util.List r7, l2.g r8) {
        /*
            r6 = this;
            java.lang.String r0 = "changes"
            kotlin.jvm.internal.o.g(r7, r0)
            r6.<init>()
            r6.f295200a = r7
            r6.f295201b = r8
            r0 = 0
            if (r8 == 0) goto L14
            l2.v r1 = r8.f295176b
            android.view.MotionEvent r1 = r1.f295262b
            goto L15
        L14:
            r1 = r0
        L15:
            r2 = 0
            if (r1 == 0) goto L1b
            r1.getButtonState()
        L1b:
            if (r8 == 0) goto L22
            l2.v r1 = r8.f295176b
            android.view.MotionEvent r1 = r1.f295262b
            goto L23
        L22:
            r1 = r0
        L23:
            if (r1 == 0) goto L28
            r1.getMetaState()
        L28:
            if (r8 == 0) goto L2e
            l2.v r8 = r8.f295176b
            android.view.MotionEvent r0 = r8.f295262b
        L2e:
            r8 = 1
            r1 = 3
            r3 = 2
            if (r0 == 0) goto L4e
            int r7 = r0.getActionMasked()
            if (r7 == 0) goto L4b
            if (r7 == r8) goto L49
            if (r7 == r3) goto L47
            switch(r7) {
                case 5: goto L4b;
                case 6: goto L49;
                case 7: goto L47;
                case 8: goto L45;
                case 9: goto L43;
                case 10: goto L41;
                default: goto L40;
            }
        L40:
            goto L4c
        L41:
            r2 = 5
            goto L4c
        L43:
            r2 = 4
            goto L4c
        L45:
            r2 = 6
            goto L4c
        L47:
            r2 = r1
            goto L4c
        L49:
            r2 = r3
            goto L4c
        L4b:
            r2 = r8
        L4c:
            r8 = r2
            goto L6d
        L4e:
            int r0 = r7.size()
        L52:
            if (r2 >= r0) goto L6c
            java.lang.Object r4 = r7.get(r2)
            l2.s r4 = (l2.s) r4
            boolean r5 = l2.m.b(r4)
            if (r5 == 0) goto L62
            r8 = r3
            goto L6d
        L62:
            boolean r4 = l2.m.a(r4)
            if (r4 == 0) goto L69
            goto L6d
        L69:
            int r2 = r2 + 1
            goto L52
        L6c:
            r8 = r1
        L6d:
            r6.f295202c = r8
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: l2.l.<init>(java.util.List, l2.g):void");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public l(List changes) {
        this(changes, null);
        kotlin.jvm.internal.o.g(changes, "changes");
    }
}
