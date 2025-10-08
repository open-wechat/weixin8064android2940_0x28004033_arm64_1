package j04;

import android.content.Intent;
import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class p0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsAlbumPickerPreviewUI f275462d;

    public p0(SnsAlbumPickerPreviewUI snsAlbumPickerPreviewUI) {
        this.f275462d = snsAlbumPickerPreviewUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI$initNextButton$1$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/picker/SnsAlbumPickerPreviewUI$initNextButton$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SnsAlbumPickerPreviewUI snsAlbumPickerPreviewUI = this.f275462d;
        if (SnsAlbumPickerPreviewUI.g7(snsAlbumPickerPreviewUI).isEmpty()) {
            SnsMethodCalculate.markStartTimeMs("access$getMCurrentMediaId$p", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
            String str = snsAlbumPickerPreviewUI.f160199p1;
            SnsMethodCalculate.markEndTimeMs("access$getMCurrentMediaId$p", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
            snsAlbumPickerPreviewUI.h7(str, SnsAlbumPickerPreviewUI.g7(snsAlbumPickerPreviewUI));
        }
        Intent intent = new Intent();
        intent.putExtra("sns_album_select_mediaobj_id_list", SnsAlbumPickerPreviewUI.g7(snsAlbumPickerPreviewUI));
        snsAlbumPickerPreviewUI.setResult(-1, intent);
        snsAlbumPickerPreviewUI.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/picker/SnsAlbumPickerPreviewUI$initNextButton$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI$initNextButton$1$1");
    }
}
