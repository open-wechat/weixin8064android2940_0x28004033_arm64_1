package com.tencent.mm.plugin.finder.megavideo.topstory.flow;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public final class g0 {

    /* renamed from: a, reason: collision with root package name */
    public final MegaVideoFlowLoader f114000a;

    /* renamed from: b, reason: collision with root package name */
    public final String f114001b;

    /* renamed from: c, reason: collision with root package name */
    public final oh5.g f114002c;

    public g0(MegaVideoFlowLoader loader) {
        kotlin.jvm.internal.o.g(loader, "loader");
        this.f114000a = loader;
        this.f114001b = "Finder.MegaVideoFlowLoader_SeeLater";
        this.f114002c = oh5.h.a(f0.f113999d);
    }

    public final void a(List list) {
        if (list == null) {
            return;
        }
        if (d().isEmpty()) {
            d().addAll(list);
        } else {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                cf2.c cVar = (cf2.c) it.next();
                List listD = d();
                kotlin.jvm.internal.o.f(listD, "<get-seeLaterDetailList>(...)");
                Iterator it5 = listD.iterator();
                int i16 = 0;
                while (true) {
                    if (!it5.hasNext()) {
                        i16 = -1;
                        break;
                    } else {
                        if (((cf2.c) it5.next()).getItemId() == cVar.getItemId()) {
                            break;
                        } else {
                            i16++;
                        }
                    }
                }
                if (i16 == -1) {
                    d().add(cVar);
                }
            }
        }
        e(2);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00cc A[Catch: all -> 0x013d, TryCatch #1 {, blocks: (B:4:0x000c, B:5:0x0012, B:7:0x0019, B:12:0x0028, B:15:0x0043, B:17:0x004e, B:52:0x00f9, B:53:0x0100, B:54:0x0106, B:68:0x0132, B:70:0x0135, B:74:0x013b, B:75:0x013c, B:18:0x0053, B:20:0x005e, B:21:0x0063, B:22:0x006c, B:24:0x0072, B:26:0x007a, B:27:0x007e, B:29:0x0087, B:31:0x00a0, B:48:0x00ef, B:50:0x00f4, B:33:0x00a6, B:34:0x00ab, B:36:0x00b1, B:43:0x00c4, B:39:0x00bc, B:44:0x00cc, B:46:0x00ea, B:10:0x0024, B:55:0x0107, B:56:0x010c, B:58:0x0112, B:60:0x011c), top: B:81:0x000c, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(com.tencent.mm.plugin.finder.model.BaseFinderFeed r13, s65.q1 r14) {
        /*
            Method dump skipped, instructions count: 320
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.megavideo.topstory.flow.g0.b(com.tencent.mm.plugin.finder.model.BaseFinderFeed, s65.q1):void");
    }

    public final List c() {
        List listD = d();
        kotlin.jvm.internal.o.f(listD, "<get-seeLaterDetailList>(...)");
        ArrayList arrayList = new ArrayList(ph5.d0.q(listD, 10));
        Iterator it = listD.iterator();
        while (it.hasNext()) {
            arrayList.add((cf2.c) it.next());
        }
        return arrayList;
    }

    public final List d() {
        return (List) ((oh5.n) this.f114002c).getValue();
    }

    public final void e(int i16) {
        boolean zIsEmpty = d().isEmpty();
        String str = this.f114001b;
        if (zIsEmpty) {
            m2.j(str, i16 + " printSeeLaterList is empty!", null);
            return;
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(i16);
        sb6.append(" printSeeLaterList ");
        List listD = d();
        kotlin.jvm.internal.o.f(listD, "<get-seeLaterDetailList>(...)");
        ArrayList arrayList = new ArrayList(ph5.d0.q(listD, 10));
        Iterator it = listD.iterator();
        while (it.hasNext()) {
            arrayList.add((cf2.c) it.next());
        }
        sb6.append(arrayList);
        m2.j(str, sb6.toString(), null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object f(wq4.al2 r24, long r25, kotlin.coroutines.Continuation r27) {
        /*
            r23 = this;
            r0 = r23
            r1 = r27
            boolean r2 = r1 instanceof com.tencent.mm.plugin.finder.megavideo.topstory.flow.e0
            if (r2 == 0) goto L17
            r2 = r1
            com.tencent.mm.plugin.finder.megavideo.topstory.flow.e0 r2 = (com.tencent.mm.plugin.finder.megavideo.topstory.flow.e0) r2
            int r3 = r2.f113998g
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.f113998g = r3
            goto L1c
        L17:
            com.tencent.mm.plugin.finder.megavideo.topstory.flow.e0 r2 = new com.tencent.mm.plugin.finder.megavideo.topstory.flow.e0
            r2.<init>(r0, r1)
        L1c:
            r10 = r2
            java.lang.Object r1 = r10.f113996e
            uh5.a r2 = uh5.a.f373049d
            int r3 = r10.f113998g
            r13 = 1
            if (r3 == 0) goto L38
            if (r3 != r13) goto L30
            java.lang.Object r2 = r10.f113995d
            com.tencent.mm.plugin.finder.megavideo.topstory.flow.g0 r2 = (com.tencent.mm.plugin.finder.megavideo.topstory.flow.g0) r2
            kotlin.ResultKt.throwOnFailure(r1)
            goto L6d
        L30:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L38:
            kotlin.ResultKt.throwOnFailure(r1)
            we2.k r3 = we2.l.f391354a
            r15 = 0
            com.tencent.mm.plugin.finder.megavideo.topstory.flow.MegaVideoFlowLoader r1 = r0.f114000a
            com.tencent.mm.protobuf.g r1 = r1.f113971s
            r18 = 24
            r4 = 2
            int r19 = r3.a(r4)
            r20 = 0
            r21 = 32
            r22 = 0
            r14 = r3
            r16 = r24
            r17 = r1
            wq4.pr2 r5 = we2.k.d(r14, r15, r16, r17, r18, r19, r20, r21, r22)
            java.lang.String r4 = r0.f114001b
            r6 = 0
            r9 = 0
            r11 = 16
            r12 = 0
            r10.f113995d = r0
            r10.f113998g = r13
            r7 = r25
            java.lang.Object r1 = we2.k.b(r3, r4, r5, r6, r7, r9, r10, r11, r12)
            if (r1 != r2) goto L6c
            return r2
        L6c:
            r2 = r0
        L6d:
            com.tencent.mm.plugin.finder.megavideo.topstory.flow.c r1 = (com.tencent.mm.plugin.finder.megavideo.topstory.flow.c) r1
            com.tencent.mm.protobuf.g r3 = r1.getLastBuffer()
            if (r3 == 0) goto L7c
            com.tencent.mm.plugin.finder.megavideo.topstory.flow.MegaVideoFlowLoader r4 = r2.f114000a
            java.lang.String r5 = r2.f114001b
            r4.g(r5, r3)
        L7c:
            java.util.List r1 = r1.getIncrementList()
            if (r1 == 0) goto L9e
            java.util.Iterator r1 = r1.iterator()
        L86:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L9e
            java.lang.Object r3 = r1.next()
            sf2.j5 r3 = (sf2.j5) r3
            boolean r4 = r3 instanceof cf2.c
            if (r4 == 0) goto L86
            java.util.List r4 = r2.d()
            r4.add(r3)
            goto L86
        L9e:
            r2.e(r13)
            oh5.f0 r1 = oh5.f0.f319900a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.megavideo.topstory.flow.g0.f(wq4.al2, long, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
