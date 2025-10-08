package j04;

import com.tencent.mm.plugin.sns.model.d6;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI;

/* loaded from: classes4.dex */
public final class p1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsAlbumPickerUI f275463d;

    public p1(SnsAlbumPickerUI snsAlbumPickerUI) {
        this.f275463d = snsAlbumPickerUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI$initSnsAlbumRecyclerView$2$onLoadMore$1");
        int i16 = SnsAlbumPickerUI.I;
        SnsMethodCalculate.markStartTimeMs("access$getMSnsServer$p", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        SnsAlbumPickerUI snsAlbumPickerUI = this.f275463d;
        d6 d6Var = snsAlbumPickerUI.f160209i;
        SnsMethodCalculate.markEndTimeMs("access$getMSnsServer$p", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        if (d6Var == null) {
            d6 d6VarJc = l4.Jc();
            SnsMethodCalculate.markStartTimeMs("access$setMSnsServer$p", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
            snsAlbumPickerUI.f160209i = d6VarJc;
            SnsMethodCalculate.markEndTimeMs("access$setMSnsServer$p", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        }
        SnsMethodCalculate.markStartTimeMs("access$getMIsDataFetching$p", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        boolean z16 = snsAlbumPickerUI.f160208h;
        SnsMethodCalculate.markEndTimeMs("access$getMIsDataFetching$p", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        if (!z16 && SnsAlbumPickerUI.Q6(snsAlbumPickerUI)) {
            SnsAlbumPickerUI.O6(snsAlbumPickerUI);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI$initSnsAlbumRecyclerView$2$onLoadMore$1");
    }
}
