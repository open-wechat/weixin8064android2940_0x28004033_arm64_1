package j04;

import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI;

/* loaded from: classes4.dex */
public final class s0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsAlbumPickerPreviewUI f275473d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(SnsAlbumPickerPreviewUI snsAlbumPickerPreviewUI) {
        super(0);
        this.f275473d = snsAlbumPickerPreviewUI;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI$mActionBarLayout$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI$mActionBarLayout$2");
        RelativeLayout relativeLayout = (RelativeLayout) this.f275473d.findViewById(R.id.f39277h2);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI$mActionBarLayout$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI$mActionBarLayout$2");
        return relativeLayout;
    }
}
