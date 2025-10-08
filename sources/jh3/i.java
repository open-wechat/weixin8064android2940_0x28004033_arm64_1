package jh3;

import android.view.View;
import com.tencent.mm.plugin.recharge.ui.form.InstantAutoCompleteTextView;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class i implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InstantAutoCompleteTextView f280048d;

    public i(j jVar, InstantAutoCompleteTextView instantAutoCompleteTextView) {
        this.f280048d = instantAutoCompleteTextView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recharge/ui/form/MallCommonHintViewConfig$MobileConfigure$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f280048d.requestFocus();
        ie0.a.h(this, "com/tencent/mm/plugin/recharge/ui/form/MallCommonHintViewConfig$MobileConfigure$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
