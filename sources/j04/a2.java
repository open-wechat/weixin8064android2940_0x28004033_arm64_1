package j04;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI;

/* loaded from: classes4.dex */
public final class a2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsAlbumPickerUI f275378d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ cw3.z f275379e;

    public a2(SnsAlbumPickerUI snsAlbumPickerUI, cw3.z zVar) {
        this.f275378d = snsAlbumPickerUI;
        this.f275379e = zVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI$snsEventCallback$1$onNpAddSize$1");
        SnsAlbumPickerUI.R6(this.f275378d).P(this.f275379e.i());
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI$snsEventCallback$1$onNpAddSize$1");
    }
}
