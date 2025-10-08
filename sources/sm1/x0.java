package sm1;

import com.tencent.mm.plugin.card.ui.v4.HistoryCardListUI;

/* loaded from: classes4.dex */
public final class x0 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HistoryCardListUI f357431d;

    public x0(HistoryCardListUI historyCardListUI) {
        this.f357431d = historyCardListUI;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0015  */
    @Override // androidx.lifecycle.k0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onChanged(java.lang.Object r7) {
        /*
            r6 = this;
            java.util.ArrayList r7 = (java.util.ArrayList) r7
            com.tencent.mm.plugin.card.ui.v4.HistoryCardListUI r0 = r6.f357431d
            r1 = 0
            if (r7 == 0) goto L15
            int r2 = com.tencent.mm.plugin.card.ui.v4.HistoryCardListUI.f90041s
            r0.getClass()
            boolean r2 = r7.isEmpty()
            if (r2 == 0) goto L13
            goto L15
        L13:
            r2 = r1
            goto L16
        L15:
            r2 = 1
        L16:
            r3 = 0
            java.lang.String r4 = "mHistoryCardListAdapter"
            java.lang.String r5 = "mEmptyView"
            if (r2 == 0) goto L36
            android.view.ViewGroup r7 = r0.f90043n
            if (r7 == 0) goto L32
            r7.setVisibility(r1)
            sm1.j r7 = r0.f90045p
            if (r7 == 0) goto L2e
            r7.notifyDataSetChanged()
            goto L48
        L2e:
            kotlin.jvm.internal.o.o(r4)
            throw r3
        L32:
            kotlin.jvm.internal.o.o(r5)
            throw r3
        L36:
            android.view.ViewGroup r1 = r0.f90043n
            if (r1 == 0) goto L4d
            r2 = 8
            r1.setVisibility(r2)
            sm1.j r0 = r0.f90045p
            if (r0 == 0) goto L49
            r0.f357370e = r7
            r0.notifyDataSetChanged()
        L48:
            return
        L49:
            kotlin.jvm.internal.o.o(r4)
            throw r3
        L4d:
            kotlin.jvm.internal.o.o(r5)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: sm1.x0.onChanged(java.lang.Object):void");
    }
}
