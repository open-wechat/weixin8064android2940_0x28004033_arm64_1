package wc1;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.appbrand.ui.record.WAGameRecordShareUI;
import com.tencent.mm.ui.widget.dialog.i1;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class l implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WAGameRecordShareUI f390438d;

    public l(WAGameRecordShareUI wAGameRecordShareUI) {
        this.f390438d = wAGameRecordShareUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/ui/record/WAGameRecordShareUI$layoutButton$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        i1 i1Var = new i1((Context) this.f390438d, 1, false);
        WAGameRecordShareUI wAGameRecordShareUI = this.f390438d;
        i1Var.O1 = true;
        i1Var.f198461i = new e(wAGameRecordShareUI);
        i1Var.f198469q = new k(wAGameRecordShareUI);
        i1Var.u();
        WAGameRecordShareUI.R6(wAGameRecordShareUI, 601L, 3L, 1, 1, null, 16, null);
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/ui/record/WAGameRecordShareUI$layoutButton$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
