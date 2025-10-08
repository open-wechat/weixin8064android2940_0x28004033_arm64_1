package kw3;

import android.view.View;
import com.tencent.mm.plugin.sns.cover.edit.SnsCoverFinderPreviewUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SnsCoverFinderPreviewUI f294387d;

    public a(SnsCoverFinderPreviewUI snsCoverFinderPreviewUI) {
        this.f294387d = snsCoverFinderPreviewUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.cover.edit.SnsCoverFinderPreviewUI$onCreate$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/cover/edit/SnsCoverFinderPreviewUI$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f294387d.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/sns/cover/edit/SnsCoverFinderPreviewUI$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.cover.edit.SnsCoverFinderPreviewUI$onCreate$1");
    }
}
