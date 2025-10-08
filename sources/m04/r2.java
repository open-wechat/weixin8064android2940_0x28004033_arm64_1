package m04;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.NewSnsLabelUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class r2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SnsGroupDialog f301830d;

    public r2(SnsGroupDialog snsGroupDialog) {
        this.f301830d = snsGroupDialog;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog$initView$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/sheet/SnsGroupDialog$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = SnsGroupDialog.M;
        SnsMethodCalculate.markStartTimeMs("access$jumpToSnsLabelUI", "com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog");
        SnsGroupDialog snsGroupDialog = this.f301830d;
        snsGroupDialog.getClass();
        SnsMethodCalculate.markStartTimeMs("jumpToSnsLabelUI", "com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog");
        snsGroupDialog.H = true;
        StringBuilder sb6 = new StringBuilder("jumpToSnsLabelUI mLocalId:");
        int i17 = snsGroupDialog.f160573s;
        sb6.append(i17);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsGroupDialog", sb6.toString(), null);
        NewSnsLabelUI.e7(snsGroupDialog.getContext(), i17, snsGroupDialog.f160575u);
        SnsMethodCalculate.markEndTimeMs("jumpToSnsLabelUI", "com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog");
        SnsMethodCalculate.markEndTimeMs("access$jumpToSnsLabelUI", "com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog");
        snsGroupDialog.dismiss();
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/sheet/SnsGroupDialog$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog$initView$1");
    }
}
