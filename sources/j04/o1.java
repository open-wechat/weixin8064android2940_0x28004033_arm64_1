package j04;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI;

/* loaded from: classes4.dex */
public final class o1 extends androidx.recyclerview.widget.t0 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SnsAlbumPickerUI f275460b;

    public o1(SnsAlbumPickerUI snsAlbumPickerUI) {
        this.f275460b = snsAlbumPickerUI;
    }

    @Override // androidx.recyclerview.widget.t0
    public int c(int i16) {
        SnsMethodCalculate.markStartTimeMs("getSpanSize", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI$initSnsAlbumRecyclerView$1$1");
        int i17 = SnsAlbumPickerUI.R6(this.f275460b).getItemViewType(i16) != 1 ? 4 : 1;
        SnsMethodCalculate.markEndTimeMs("getSpanSize", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI$initSnsAlbumRecyclerView$1$1");
        return i17;
    }
}
