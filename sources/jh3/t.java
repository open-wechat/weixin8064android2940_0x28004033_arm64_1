package jh3;

import android.view.View;
import com.tencent.mm.plugin.recharge.ui.form.MallFormView;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class t implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f280059d;

    public t(y yVar) {
        this.f280059d = yVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recharge/ui/form/MobileHistoryAdapter$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        y yVar = this.f280059d;
        yVar.f280071m.dismissDropDown();
        MallFormView mallFormView = yVar.f280072n;
        if (mallFormView.L) {
            mallFormView.getContentEditText().clearFocus();
        } else {
            mallFormView.L = true;
        }
        ie0.a.h(this, "com/tencent/mm/plugin/recharge/ui/form/MobileHistoryAdapter$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
