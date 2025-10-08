package j04;

import android.widget.Button;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI;

/* loaded from: classes4.dex */
public final class w0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsAlbumPickerPreviewUI f275486d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(SnsAlbumPickerPreviewUI snsAlbumPickerPreviewUI) {
        super(0);
        this.f275486d = snsAlbumPickerPreviewUI;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI$mNextButton$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI$mNextButton$2");
        Button button = (Button) this.f275486d.findViewById(R.id.f39222fp);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI$mNextButton$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI$mNextButton$2");
        return button;
    }
}
