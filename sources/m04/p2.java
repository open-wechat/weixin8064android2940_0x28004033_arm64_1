package m04;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class p2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SnsGroupDialog f301814d;

    public p2(SnsGroupDialog snsGroupDialog) {
        this.f301814d = snsGroupDialog;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog$initContentView$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/sheet/SnsGroupDialog$initContentView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f301814d.cancel();
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/sheet/SnsGroupDialog$initContentView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog$initContentView$1");
    }
}
