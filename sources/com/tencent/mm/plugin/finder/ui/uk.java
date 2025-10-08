package com.tencent.mm.plugin.finder.ui;

/* loaded from: classes2.dex */
public final class uk implements c75.y0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ zk f122169a;

    public uk(zk zkVar) {
        this.f122169a = zkVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00c4 A[EDGE_INSN: B:54:0x00c4->B:43:0x00c4 BREAK  A[LOOP:2: B:15:0x0073->B:57:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[LOOP:2: B:15:0x0073->B:57:?, LOOP_END, SYNTHETIC] */
    @Override // c75.y0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(androidx.recyclerview.widget.RecyclerView r12, c75.w0 r13) {
        /*
            r11 = this;
            java.lang.String r0 = "recyclerView"
            kotlin.jvm.internal.o.g(r12, r0)
            java.lang.String r12 = "data"
            kotlin.jvm.internal.o.g(r13, r12)
            com.tencent.mm.plugin.finder.ui.zk r12 = r11.f122169a
            com.tencent.mm.ui.MMActivity r12 = r12.f101370d
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.o.g(r12, r0)
            d05.z r0 = d05.z.f207384a
            d05.v r12 = r0.a(r12)
            java.lang.Class<bj2.g> r0 = bj2.g.class
            d05.b0 r12 = r12.e(r0)
            bj2.g r12 = (bj2.g) r12
            if (r12 == 0) goto Le2
            java.util.LinkedList r13 = r13.f20468g
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r13 = r13.iterator()
        L2e:
            boolean r1 = r13.hasNext()
            if (r1 == 0) goto L45
            java.lang.Object r1 = r13.next()
            r2 = r1
            c75.x0 r2 = (c75.x0) r2
            c75.c r2 = r2.f20472a
            boolean r2 = r2 instanceof com.tencent.mm.plugin.finder.model.BaseFinderFeed
            if (r2 == 0) goto L2e
            r0.add(r1)
            goto L2e
        L45:
            java.util.ArrayList r13 = new java.util.ArrayList
            r1 = 10
            int r1 = ph5.d0.q(r0, r1)
            r13.<init>(r1)
            java.util.Iterator r0 = r0.iterator()
        L54:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L6d
            java.lang.Object r1 = r0.next()
            c75.x0 r1 = (c75.x0) r1
            c75.c r1 = r1.f20472a
            java.lang.String r2 = "null cannot be cast to non-null type com.tencent.mm.plugin.finder.model.BaseFinderFeed"
            kotlin.jvm.internal.o.e(r1, r2)
            com.tencent.mm.plugin.finder.model.BaseFinderFeed r1 = (com.tencent.mm.plugin.finder.model.BaseFinderFeed) r1
            r13.add(r1)
            goto L54
        L6d:
            java.util.concurrent.CopyOnWriteArrayList r12 = r12.f16495d
            java.util.Iterator r12 = r12.iterator()
        L73:
            boolean r0 = r12.hasNext()
            r1 = 0
            r2 = 1
            r3 = 0
            if (r0 == 0) goto Lc3
            java.lang.Object r0 = r12.next()
            r4 = r0
            com.tencent.mm.plugin.finder.model.BaseFinderFeed r4 = (com.tencent.mm.plugin.finder.model.BaseFinderFeed) r4
            if (r4 == 0) goto L8d
            boolean r5 = r4.getIsUnReadBackupFeed()
            if (r5 != r2) goto L8d
            r5 = r2
            goto L8e
        L8d:
            r5 = r3
        L8e:
            if (r5 == 0) goto Lbf
            boolean r5 = r13.isEmpty()
            if (r5 == 0) goto L97
            goto Lba
        L97:
            java.util.Iterator r5 = r13.iterator()
        L9b:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto Lba
            java.lang.Object r6 = r5.next()
            sf2.j5 r6 = (sf2.j5) r6
            long r7 = r4.getItemId()
            long r9 = r6.getItemId()
            int r6 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r6 != 0) goto Lb5
            r6 = r2
            goto Lb6
        Lb5:
            r6 = r3
        Lb6:
            if (r6 == 0) goto L9b
            r4 = r2
            goto Lbb
        Lba:
            r4 = r3
        Lbb:
            if (r4 == 0) goto Lbf
            r4 = r2
            goto Lc0
        Lbf:
            r4 = r3
        Lc0:
            if (r4 == 0) goto L73
            goto Lc4
        Lc3:
            r0 = r1
        Lc4:
            com.tencent.mm.plugin.finder.model.BaseFinderFeed r0 = (com.tencent.mm.plugin.finder.model.BaseFinderFeed) r0
            if (r0 == 0) goto Le2
            r0.H1(r3)
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r13 = "markRead feed:"
            r12.<init>(r13)
            java.lang.String r13 = j42.w.h(r0, r3, r2, r1)
            r12.append(r13)
            java.lang.String r12 = r12.toString()
            java.lang.String r13 = "FinderSharePageBackupUIC"
            com.tencent.mm.sdk.platformtools.m2.j(r13, r12, r1)
        Le2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.ui.uk.a(androidx.recyclerview.widget.RecyclerView, c75.w0):void");
    }
}
