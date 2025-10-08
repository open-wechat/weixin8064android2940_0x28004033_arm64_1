package com.tencent.mm.plugin.finder.view;

import com.tencent.mm.autogen.events.FeedUpdateEvent;

/* loaded from: classes2.dex */
public final class h4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FeedUpdateEvent f124299d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderColumnFrameLayout f124300e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h4(FeedUpdateEvent feedUpdateEvent, FinderColumnFrameLayout finderColumnFrameLayout) {
        super(0);
        this.f124299d = feedUpdateEvent;
        this.f124300e = finderColumnFrameLayout;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008e A[LOOP:0: B:16:0x005d->B:31:0x008e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0092 A[EDGE_INSN: B:48:0x0092->B:33:0x0092 BREAK  A[LOOP:0: B:16:0x005d->B:31:0x008e], SYNTHETIC] */
    @Override // di5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke() {
        /*
            r12 = this;
            com.tencent.mm.autogen.events.FeedUpdateEvent r0 = r12.f124299d
            dl.ka r1 = r0.f51600g
            int r1 = r1.f213390b
            r2 = 8
            if (r1 != r2) goto Lc5
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "FeedUpdateEvent TYPE_LIVE_CHANGE id:"
            r1.<init>(r2)
            dl.ka r0 = r0.f51600g
            long r2 = r0.f213389a
            r1.append(r2)
            java.lang.String r2 = ",username:"
            r1.append(r2)
            java.lang.String r2 = r0.f213395g
            r1.append(r2)
            java.lang.String r2 = ",liveStaus:"
            r1.append(r2)
            int r2 = r0.f213396h
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "FinderColumnFrameLayout"
            r3 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r2, r1, r3)
            long r1 = r0.f213389a
            r4 = 0
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 == 0) goto Lc5
            int r1 = r0.f213392d
            r2 = 1
            if (r1 != r2) goto Lc5
            com.tencent.mm.plugin.finder.view.FinderColumnFrameLayout r1 = r12.f124300e
            to2.s r4 = r1.f123130m
            if (r4 == 0) goto Lc5
            androidx.lifecycle.j0 r4 = r4.f366370s
            if (r4 == 0) goto Lc5
            java.lang.Object r4 = r4.getValue()
            com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer r4 = (com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer) r4
            if (r4 != 0) goto L57
            goto Lc5
        L57:
            java.util.Iterator r5 = r4.iterator()
            r6 = 0
            r7 = r6
        L5d:
            boolean r8 = r5.hasNext()
            if (r8 == 0) goto L91
            java.lang.Object r8 = r5.next()
            sf2.j5 r8 = (sf2.j5) r8
            boolean r9 = r8 instanceof sf2.f1
            if (r9 == 0) goto L8a
            sf2.f1 r8 = (sf2.f1) r8
            com.tencent.mm.plugin.finder.storage.FinderItem r8 = r8.getFeedObject()
            wq4.jp1 r8 = r8.getLiveInfo()
            if (r8 == 0) goto L85
            long r8 = r8.getLong(r6)
            long r10 = r0.f213389a
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 != 0) goto L85
            r8 = r2
            goto L86
        L85:
            r8 = r6
        L86:
            if (r8 == 0) goto L8a
            r8 = r2
            goto L8b
        L8a:
            r8 = r6
        L8b:
            if (r8 == 0) goto L8e
            goto L92
        L8e:
            int r7 = r7 + 1
            goto L5d
        L91:
            r7 = -1
        L92:
            if (r7 < 0) goto Lc5
            java.lang.Object r2 = r4.get(r7)
            sf2.j5 r2 = (sf2.j5) r2
            boolean r4 = r2 instanceof sf2.f1
            if (r4 == 0) goto La1
            r3 = r2
            sf2.f1 r3 = (sf2.f1) r3
        La1:
            if (r3 == 0) goto Lc5
            com.tencent.mm.plugin.finder.storage.FinderItem r2 = r3.getFeedObject()
            wq4.jp1 r2 = r2.getLiveInfo()
            if (r2 != 0) goto Lae
            goto Lb8
        Lae:
            int r0 = r0.f213396h
            r3 = 2
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.set(r3, r0)
        Lb8:
            com.tencent.mm.plugin.finder.event.recyclerview.FinderRecyclerView r0 = r1.getRecyclerView()
            androidx.recyclerview.widget.c2 r0 = r0.getAdapter()
            if (r0 == 0) goto Lc5
            r0.notifyItemChanged(r7)
        Lc5:
            oh5.f0 r0 = oh5.f0.f319900a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.view.h4.invoke():java.lang.Object");
    }
}
