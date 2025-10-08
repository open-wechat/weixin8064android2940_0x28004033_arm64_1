package j04;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class m0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsAlbumPickerPreviewUI f275454d;

    public m0(SnsAlbumPickerPreviewUI snsAlbumPickerPreviewUI) {
        this.f275454d = snsAlbumPickerPreviewUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI$initBackButton$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/picker/SnsAlbumPickerPreviewUI$initBackButton$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = SnsAlbumPickerPreviewUI.f160196u1;
        SnsMethodCalculate.markStartTimeMs("access$goBack", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
        this.f275454d.n7();
        SnsMethodCalculate.markEndTimeMs("access$goBack", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI");
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/picker/SnsAlbumPickerPreviewUI$initBackButton$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerPreviewUI$initBackButton$1");
    }
}
