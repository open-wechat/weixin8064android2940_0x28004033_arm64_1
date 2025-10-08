package j04;

import android.content.DialogInterface;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI;

/* loaded from: classes4.dex */
public final class y1 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ SnsAlbumPickerUI f275500d;

    public y1(SnsAlbumPickerUI snsAlbumPickerUI) {
        this.f275500d = snsAlbumPickerUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        SnsMethodCalculate.markStartTimeMs("onCancel", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI$showMaterialLoadingDialog$1");
        int i16 = SnsAlbumPickerUI.I;
        SnsMethodCalculate.markStartTimeMs("access$setMIsCancelCurDownload$p", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        SnsAlbumPickerUI snsAlbumPickerUI = this.f275500d;
        snsAlbumPickerUI.f160219v = true;
        SnsMethodCalculate.markEndTimeMs("access$setMIsCancelCurDownload$p", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        SnsMethodCalculate.markStartTimeMs("access$getSnsFileSaveHelper", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        g gVarZ6 = snsAlbumPickerUI.Z6();
        SnsMethodCalculate.markEndTimeMs("access$getSnsFileSaveHelper", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI");
        gVarZ6.f();
        SnsMethodCalculate.markEndTimeMs("onCancel", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI$showMaterialLoadingDialog$1");
    }
}
