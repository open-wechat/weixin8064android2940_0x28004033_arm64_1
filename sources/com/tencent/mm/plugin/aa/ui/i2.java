package com.tencent.mm.plugin.aa.ui;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public class i2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ LaunchAAByPersonAmountSelectUI f68487d;

    public i2(LaunchAAByPersonAmountSelectUI launchAAByPersonAmountSelectUI) {
        this.f68487d = launchAAByPersonAmountSelectUI;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0096  */
    @Override // android.view.MenuItem.OnMenuItemClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onMenuItemClick(android.view.MenuItem r12) {
        /*
            r11 = this;
            com.tencent.mm.plugin.aa.ui.LaunchAAByPersonAmountSelectUI r12 = r11.f68487d
            java.util.Map r0 = r12.f68307r
            r1 = 1
            if (r0 == 0) goto L9a
            java.util.HashMap r0 = (java.util.HashMap) r0
            int r0 = r0.size()
            if (r0 <= 0) goto L9a
            java.util.HashMap r0 = r12.f68308s
            if (r0 == 0) goto L6c
            int r0 = r0.size()
            java.util.Map r2 = r12.f68307r
            java.util.HashMap r2 = (java.util.HashMap) r2
            int r2 = r2.size()
            if (r0 != r2) goto L6c
            java.util.Map r0 = r12.f68307r
            java.util.HashMap r0 = (java.util.HashMap) r0
            java.util.Set r0 = r0.keySet()
            java.util.Iterator r0 = r0.iterator()
            r2 = 0
            r3 = r2
        L2f:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L61
            java.lang.Object r4 = r0.next()
            java.lang.String r4 = (java.lang.String) r4
            java.util.HashMap r5 = r12.f68308s
            java.lang.Object r5 = r5.get(r4)
            java.lang.Double r5 = (java.lang.Double) r5
            if (r5 != 0) goto L46
            goto L61
        L46:
            java.util.Map r6 = r12.f68307r
            java.util.HashMap r6 = (java.util.HashMap) r6
            java.lang.Object r4 = r6.get(r4)
            java.lang.String r4 = (java.lang.String) r4
            r6 = 0
            double r6 = com.tencent.mm.sdk.platformtools.x8.F(r4, r6)
            double r4 = r5.doubleValue()
            int r4 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r4 != 0) goto L61
            int r3 = r3 + 1
            goto L2f
        L61:
            java.util.Map r0 = r12.f68307r
            java.util.HashMap r0 = (java.util.HashMap) r0
            int r0 = r0.size()
            if (r3 != r0) goto L6c
            goto L6d
        L6c:
            r2 = r1
        L6d:
            if (r2 == 0) goto L96
            com.tencent.mm.plugin.aa.ui.LaunchAAByPersonAmountSelectUI r3 = r11.f68487d
            r0 = 2131755090(0x7f100052, float:1.914105E38)
            java.lang.String r4 = r3.getString(r0)
            r5 = 0
            r0 = 2131755094(0x7f100056, float:1.9141058E38)
            java.lang.String r6 = r12.getString(r0)
            r0 = 2131755093(0x7f100055, float:1.9141056E38)
            java.lang.String r7 = r12.getString(r0)
            r8 = 0
            com.tencent.mm.plugin.aa.ui.g2 r9 = new com.tencent.mm.plugin.aa.ui.g2
            r9.<init>(r11)
            com.tencent.mm.plugin.aa.ui.h2 r10 = new com.tencent.mm.plugin.aa.ui.h2
            r10.<init>(r11)
            tw4.e1.B(r3, r4, r5, r6, r7, r8, r9, r10)
            goto L9d
        L96:
            r12.finish()
            goto L9d
        L9a:
            r12.finish()
        L9d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.aa.ui.i2.onMenuItemClick(android.view.MenuItem):boolean");
    }
}
