package j04;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class n1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsAlbumPickerUI f275457d;

    public n1(SnsAlbumPickerUI snsAlbumPickerUI) {
        this.f275457d = snsAlbumPickerUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException, Resources.NotFoundException, NumberFormatException {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI$initSnsAlbumNextButton$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/picker/SnsAlbumPickerUI$initSnsAlbumNextButton$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SnsAlbumPickerUI snsAlbumPickerUI = this.f275457d;
        g0 g0VarR6 = SnsAlbumPickerUI.R6(snsAlbumPickerUI);
        g0VarR6.getClass();
        SnsMethodCalculate.markStartTimeMs("getSelectedItemList", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
        List listM = g0VarR6.M();
        SnsMethodCalculate.markEndTimeMs("getSelectedItemList", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
        snsAlbumPickerUI.b7(listM);
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/picker/SnsAlbumPickerUI$initSnsAlbumNextButton$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerUI$initSnsAlbumNextButton$1");
    }
}
