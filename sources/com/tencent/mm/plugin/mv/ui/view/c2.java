package com.tencent.mm.plugin.mv.ui.view;

/* loaded from: classes9.dex */
public final class c2 implements c75.x {

    /* renamed from: d */
    public final /* synthetic */ h2 f142981d;

    public c2(h2 h2Var) {
        this.f142981d = h2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:74:0x00d2, code lost:
    
        r7.notifyDataSetChanged();
     */
    @Override // c75.x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void y1(androidx.recyclerview.widget.c2 r7, android.view.View r8, int r9, androidx.recyclerview.widget.h3 r10) {
        /*
            r6 = this;
            c75.s0 r10 = (c75.s0) r10
            java.lang.String r0 = "adapter"
            kotlin.jvm.internal.o.g(r7, r0)
            java.lang.String r0 = "view"
            kotlin.jvm.internal.o.g(r8, r0)
            java.lang.String r8 = "holder"
            kotlin.jvm.internal.o.g(r10, r8)
            com.tencent.mm.plugin.mv.ui.view.h2 r8 = r6.f142981d
            java.util.ArrayList r10 = r8.f143036e
            int r0 = r10.size()
            r1 = 0
            if (r0 <= r9) goto L1f
            r0 = 1
            goto L20
        L1f:
            r0 = r1
        L20:
            r2 = 0
            if (r0 == 0) goto L24
            goto L25
        L24:
            r10 = r2
        L25:
            if (r10 == 0) goto Le7
            java.lang.Object r9 = r10.get(r9)
            com.tencent.mm.plugin.mv.ui.view.d2 r9 = (com.tencent.mm.plugin.mv.ui.view.d2) r9
            if (r9 == 0) goto Le7
            xa3.u r10 = r8.f143040i
            xa3.u r9 = r9.f143004e
            boolean r10 = kotlin.jvm.internal.o.b(r10, r9)
            if (r10 != 0) goto Le2
            r8.f143040i = r9
            android.content.Context r10 = r8.f143035d
            java.lang.String r0 = "context"
            kotlin.jvm.internal.o.g(r10, r0)
            d05.z r0 = d05.z.f207384a
            boolean r3 = r10 instanceof androidx.appcompat.app.AppCompatActivity
            if (r3 == 0) goto Ld6
            androidx.appcompat.app.AppCompatActivity r10 = (androidx.appcompat.app.AppCompatActivity) r10
            d05.v r10 = r0.a(r10)
            java.lang.Class<com.tencent.mm.plugin.mv.ui.uic.MusicMvMainUIC> r0 = com.tencent.mm.plugin.mv.ui.uic.MusicMvMainUIC.class
            androidx.lifecycle.c1 r10 = r10.a(r0)
            com.tencent.mm.plugin.mv.ui.uic.MusicMvMainUIC r10 = (com.tencent.mm.plugin.mv.ui.uic.MusicMvMainUIC) r10
            r10.getClass()
            java.lang.String r0 = "musicMv"
            kotlin.jvm.internal.o.g(r9, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "start switchToMv from musicMv, dataList.size:"
            r0.<init>(r3)
            java.util.ArrayList r3 = r10.f142162g
            int r4 = r3.size()
            r0.append(r4)
            java.lang.String r0 = r0.toString()
            java.lang.String r4 = r10.f142159d
            com.tencent.mm.sdk.platformtools.m2.j(r4, r0, r2)
            java.util.Iterator r0 = r3.iterator()
        L7d:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto Ld2
            java.lang.Object r3 = r0.next()
            int r5 = r1 + 1
            if (r1 < 0) goto Lce
            db3.e r3 = (db3.e) r3
            xa3.u r3 = r3.f209781d
            boolean r3 = kotlin.jvm.internal.o.b(r3, r9)
            if (r3 == 0) goto Lcc
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r0 = "switchToMv index:"
            r9.<init>(r0)
            r9.append(r1)
            java.lang.String r9 = r9.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r4, r9, r2)
            r10.L3(r1)
            java.lang.Class<z80.e> r9 = z80.e.class
            bv4.m r9 = bv4.n0.c(r9)
            z80.e r9 = (z80.e) r9
            android.app.Activity r0 = r10.getContext()
            y80.e r9 = (y80.e) r9
            r2 = 7
            java.lang.Class<wq4.vh4> r3 = wq4.vh4.class
            com.tencent.mm.protobuf.f r9 = r9.ya(r0, r2, r3)
            wq4.vh4 r9 = (wq4.vh4) r9
            if (r9 != 0) goto Lc4
            goto Lc8
        Lc4:
            r0 = 12
            r9.f412524d = r0
        Lc8:
            r10.N3(r1)
            goto Ld2
        Lcc:
            r1 = r5
            goto L7d
        Lce:
            ph5.c0.p()
            throw r2
        Ld2:
            r7.notifyDataSetChanged()
            goto Le2
        Ld6:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "Check failed."
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            throw r7
        Le2:
            oa3.e r7 = r8.f143037f
            r7.c()
        Le7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.mv.ui.view.c2.y1(androidx.recyclerview.widget.c2, android.view.View, int, androidx.recyclerview.widget.h3):void");
    }
}
