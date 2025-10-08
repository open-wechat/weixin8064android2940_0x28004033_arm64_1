package j04;

import android.widget.ImageButton;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI;

/* loaded from: classes4.dex */
public final class y0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsAlbumPickerPreviewUI f275499d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(SnsAlbumPickerPreviewUI snsAlbumPickerPreviewUI) {
        super(0);
        this.f275499d = snsAlbumPickerPreviewUI;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI$mSelectButton$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI$mSelectButton$2");
        ImageButton imageButton = (ImageButton) this.f275499d.findViewById(R.id.bsv);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI$mSelectButton$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI$mSelectButton$2");
        return imageButton;
    }
}
