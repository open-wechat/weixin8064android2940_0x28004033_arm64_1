package j04;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI;

/* loaded from: classes4.dex */
public final class q1 extends iy3.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsAlbumPickerUI f275466d;

    public q1(SnsAlbumPickerUI snsAlbumPickerUI) {
        this.f275466d = snsAlbumPickerUI;
    }

    @Override // iy3.q
    public void a() {
        SnsMethodCalculate.markStartTimeMs("onLoadMore", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI$initSnsAlbumRecyclerView$2");
        SnsAlbumPickerUI snsAlbumPickerUI = this.f275466d;
        SnsAlbumPickerUI.P6(snsAlbumPickerUI).post(new p1(snsAlbumPickerUI));
        SnsMethodCalculate.markEndTimeMs("onLoadMore", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI$initSnsAlbumRecyclerView$2");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    @Override // iy3.q, androidx.recyclerview.widget.t2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onScrollStateChanged(androidx.recyclerview.widget.RecyclerView r7, int r8) {
        /*
            r6 = this;
            java.lang.String r8 = "onScrollStateChanged"
            java.lang.String r0 = "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI$initSnsAlbumRecyclerView$2"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r8, r0)
            java.lang.String r1 = "recyclerView"
            kotlin.jvm.internal.o.g(r7, r1)
            com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI r1 = r6.f275466d
            boolean r2 = com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI.Q6(r1)
            r3 = 1
            if (r2 == 0) goto L28
            java.lang.String r2 = "access$getMIsDataFetching$p"
            java.lang.String r4 = "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r4)
            boolean r5 = r1.f160208h
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r4)
            if (r5 != 0) goto L26
            goto L28
        L26:
            r2 = 0
            goto L29
        L28:
            r2 = r3
        L29:
            r1.setBounceEnabled(r2)
            androidx.recyclerview.widget.RecyclerView$LayoutManager r7 = r7.getLayoutManager()
            java.lang.String r1 = "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager"
            kotlin.jvm.internal.o.e(r7, r1)
            androidx.recyclerview.widget.GridLayoutManager r7 = (androidx.recyclerview.widget.GridLayoutManager) r7
            int r1 = r7.x()
            int r7 = r7.getItemCount()
            int r7 = r7 - r3
            if (r1 != r7) goto L46
            r6.a()
        L46:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r8, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: j04.q1.onScrollStateChanged(androidx.recyclerview.widget.RecyclerView, int):void");
    }
}
