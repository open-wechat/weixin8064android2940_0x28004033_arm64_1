package com.tencent.mm.plugin.finder.profile.uic;

import java.util.List;

/* loaded from: classes2.dex */
public final class q0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileAllLayoutUIC f117244d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f117245e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(FinderProfileAllLayoutUIC finderProfileAllLayoutUIC, List list) {
        super(1);
        this.f117244d = finderProfileAllLayoutUIC;
        this.f117245e = list;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0044 A[LOOP:0: B:3:0x0012->B:21:0x0044, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0048 A[EDGE_INSN: B:33:0x0048->B:23:0x0048 BREAK  A[LOOP:0: B:3:0x0012->B:21:0x0044], SYNTHETIC] */
    @Override // di5.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
            com.tencent.mm.plugin.finder.profile.uic.FinderProfileAllLayoutUIC r0 = r8.f117244d
            java.util.ArrayList r1 = r0.G3()
            java.util.Iterator r1 = r1.iterator()
            r2 = 0
            r3 = r2
        L12:
            boolean r4 = r1.hasNext()
            r5 = 1
            if (r4 == 0) goto L47
            java.lang.Object r4 = r1.next()
            sf2.j5 r4 = (sf2.j5) r4
            int r6 = r4.h()
            java.lang.Class<kj2.b> r7 = kj2.b.class
            int r7 = r7.hashCode()
            if (r6 != r7) goto L40
            boolean r6 = r4 instanceof kj2.b
            if (r6 == 0) goto L32
            kj2.b r4 = (kj2.b) r4
            goto L33
        L32:
            r4 = 0
        L33:
            if (r4 == 0) goto L3b
            int r4 = r4.f290569d
            if (r4 != r9) goto L3b
            r4 = r5
            goto L3c
        L3b:
            r4 = r2
        L3c:
            if (r4 == 0) goto L40
            r4 = r5
            goto L41
        L40:
            r4 = r2
        L41:
            if (r4 == 0) goto L44
            goto L48
        L44:
            int r3 = r3 + 1
            goto L12
        L47:
            r3 = -1
        L48:
            java.util.ArrayList r9 = r0.G3()
            int r3 = r3 + r5
            java.util.List r1 = r8.f117245e
            r9.addAll(r3, r1)
            com.tencent.mm.plugin.finder.profile.uic.x1 r9 = r0.C3()
            if (r9 == 0) goto L67
            com.tencent.mm.view.recyclerview.WxRecyclerView r9 = r9.getRecyclerView()
            if (r9 == 0) goto L67
            androidx.recyclerview.widget.c2 r9 = r9.getAdapter()
            if (r9 == 0) goto L67
            r9.notifyDataSetChanged()
        L67:
            oh5.f0 r9 = oh5.f0.f319900a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.profile.uic.q0.invoke(java.lang.Object):java.lang.Object");
    }
}
