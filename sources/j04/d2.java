package j04;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI;

/* loaded from: classes4.dex */
public final class d2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ SnsAlbumPickerUI f275393d;

    public d2(SnsAlbumPickerUI snsAlbumPickerUI) {
        this.f275393d = snsAlbumPickerUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI$updateAdapterRunnable$1");
        int i16 = SnsAlbumPickerUI.I;
        SnsMethodCalculate.markStartTimeMs("access$updateAdapterData", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        SnsAlbumPickerUI snsAlbumPickerUI = this.f275393d;
        snsAlbumPickerUI.getClass();
        SnsMethodCalculate.markStartTimeMs("updateAdapterData", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        snsAlbumPickerUI.W6().O();
        SnsMethodCalculate.markEndTimeMs("updateAdapterData", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        SnsMethodCalculate.markEndTimeMs("access$updateAdapterData", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI$updateAdapterRunnable$1");
    }
}
