package jh3;

import android.view.View;
import android.widget.EditText;
import com.tencent.mm.plugin.recharge.ui.form.MallFormView;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class l implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MallFormView f280056d;

    public l(MallFormView mallFormView) {
        this.f280056d = mallFormView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recharge/ui/form/MallFormView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        EditText editText = this.f280056d.f145946f;
        if (editText != null) {
            editText.setText("");
        }
        ie0.a.h(this, "com/tencent/mm/plugin/recharge/ui/form/MallFormView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
