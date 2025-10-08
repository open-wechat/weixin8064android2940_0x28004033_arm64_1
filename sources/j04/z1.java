package j04;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI;

/* loaded from: classes4.dex */
public final class z1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsAlbumPickerUI f275503d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ cw3.z f275504e;

    public z1(SnsAlbumPickerUI snsAlbumPickerUI, cw3.z zVar) {
        this.f275503d = snsAlbumPickerUI;
        this.f275504e = zVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI$snsEventCallback$1$onFpSetSize$1");
        SnsAlbumPickerUI.R6(this.f275503d).P(this.f275504e.i());
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI$snsEventCallback$1$onFpSetSize$1");
    }
}
