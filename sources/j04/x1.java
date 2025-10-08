package j04;

import com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI;

/* loaded from: classes4.dex */
public final class x1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsAlbumPickerUI f275497d;

    public x1(SnsAlbumPickerUI snsAlbumPickerUI) {
        this.f275497d = snsAlbumPickerUI;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00bf  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() {
        /*
            r11 = this;
            java.lang.String r0 = "run"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI$showLoadingMoreFooter$1"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI r2 = r11.f275497d
            boolean r3 = com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI.Q6(r2)
            if (r3 == 0) goto Lc2
            j04.g0 r2 = com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI.R6(r2)
            r2.getClass()
            java.lang.String r3 = "showLoadingView"
            java.lang.String r4 = "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r3, r4)
            java.util.List r5 = r2.J()
            boolean r5 = r5.isEmpty()
            r5 = r5 ^ 1
            if (r5 == 0) goto L4b
            j04.l0 r5 = r2.L()
            java.util.List r6 = r2.J()
            java.lang.Object r6 = ph5.n0.g0(r6)
            j04.f2 r6 = (j04.f2) r6
            boolean r5 = r5.d(r6)
            if (r5 == 0) goto L4b
            di5.a r2 = r2.f275424t
            if (r2 == 0) goto L46
            r2.invoke()
        L46:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r3, r4)
            goto Lc2
        L4b:
            java.util.List r5 = r2.J()
            boolean r5 = r5.isEmpty()
            if (r5 != 0) goto Lbf
            java.lang.String r5 = "isDataLoadAll"
            java.lang.String r6 = "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapterBase"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r5, r6)
            j04.h0 r7 = r2.w()
            r7.getClass()
            java.lang.String r8 = "getMAllPageDataLoadFinish"
            java.lang.String r9 = "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapterBase$SnsInfoArguments"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r8, r9)
            boolean r7 = r7.f275436e
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r8, r9)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r5, r6)
            if (r7 == 0) goto L75
            goto Lbf
        L75:
            java.util.List r5 = r2.J()
            j04.l0 r6 = r2.L()
            r6.getClass()
            java.lang.String r6 = "createSnsPickerLoadingInfo"
            java.lang.String r7 = "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapterHelper"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r6, r7)
            com.tencent.mm.plugin.sns.storage.SnsInfo r8 = new com.tencent.mm.plugin.sns.storage.SnsInfo
            r8.<init>()
            r9 = -4
            r8.setCreateTime(r9)
            r8.setTypeFlag(r9)
            wq4.q84 r9 = new wq4.q84
            r9.<init>()
            java.lang.String r10 = "-4"
            r9.f408099d = r10
            j04.f2 r10 = new j04.f2
            r10.<init>(r8, r9)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r6, r7)
            r5.add(r10)
            java.util.List r5 = r2.J()
            int r5 = r5.size()
            int r5 = r5 + (-1)
            r2.notifyItemInserted(r5)
            di5.a r2 = r2.f275424t
            if (r2 == 0) goto Lbb
            r2.invoke()
        Lbb:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r3, r4)
            goto Lc2
        Lbf:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r3, r4)
        Lc2:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: j04.x1.run():void");
    }
}
