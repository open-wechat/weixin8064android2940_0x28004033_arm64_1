package v52;

import com.tencent.mm.plugin.finder.live.FinderLiveViewCallback;

/* loaded from: classes3.dex */
public final class z3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveViewCallback f378771d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z3(FinderLiveViewCallback finderLiveViewCallback) {
        super(0);
        this.f378771d = finderLiveViewCallback;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0080  */
    @Override // di5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke() {
        /*
            r10 = this;
            com.tencent.mm.plugin.finder.live.FinderLiveViewCallback r0 = r10.f378771d
            boolean r1 = r0.L
            if (r1 != 0) goto L80
            com.tencent.mm.plugin.finder.live.view.FinderLiveLayoutManager r1 = r0.f105653r
            r2 = -1
            if (r1 == 0) goto L10
            int r1 = r1.w()
            goto L11
        L10:
            r1 = r2
        L11:
            com.tencent.mm.plugin.finder.live.view.FinderLiveLayoutManager r3 = r0.f105653r
            if (r3 == 0) goto L19
            int r2 = r3.y()
        L19:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "firstVisiblePos:"
            r3.<init>(r4)
            r3.append(r1)
            java.lang.String r4 = " lastVisiblePos:"
            r3.append(r4)
            r3.append(r2)
            java.lang.String r3 = r3.toString()
            java.lang.String r4 = "Finder.FinderLiveViewCallback"
            r5 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r4, r3, r5)
            if (r1 != r2) goto L80
            com.tencent.mm.plugin.finder.live.view.FinderLiveRecyclerView r2 = r0.f105652q
            androidx.recyclerview.widget.c2 r2 = r2.getAdapter()
            boolean r3 = r2 instanceof v52.s1
            if (r3 == 0) goto L44
            v52.s1 r2 = (v52.s1) r2
            goto L45
        L44:
            r2 = r5
        L45:
            r6 = 0
            if (r2 == 0) goto L56
            xd2.m r1 = r2.y(r1)
            if (r1 == 0) goto L56
            com.tencent.mm.live.api.LiveConfig r1 = r1.f422690d
            if (r1 == 0) goto L56
            long r1 = r1.f64540e
            goto L57
        L56:
            r1 = r6
        L57:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r8 = "onItemChecked curLiveId:"
            r3.<init>(r8)
            r3.append(r1)
            java.lang.String r8 = " selectedLiveId:"
            r3.append(r8)
            long r8 = r0.K
            r3.append(r8)
            java.lang.String r3 = r3.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r4, r3, r5)
            int r3 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r3 == 0) goto L80
            long r3 = r0.K
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 == 0) goto L80
            r0.K = r1
            r0 = 1
            goto L81
        L80:
            r0 = 0
        L81:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: v52.z3.invoke():java.lang.Object");
    }
}
