package wc2;

import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ g f390453d;

    public a(g gVar) {
        this.f390453d = gVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/quota/widget/FinderLiveCloseRestrictConsumePanel$initContentView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        g gVar = this.f390453d;
        CheckBox checkBox = gVar.f390480q;
        if (checkBox == null) {
            kotlin.jvm.internal.o.o("lisenceCheck");
            throw null;
        }
        if (checkBox == null) {
            kotlin.jvm.internal.o.o("lisenceCheck");
            throw null;
        }
        checkBox.setChecked(!checkBox.isChecked());
        TextView textView = gVar.f390479p;
        if (textView == null) {
            kotlin.jvm.internal.o.o("rightBtn");
            throw null;
        }
        CheckBox checkBox2 = gVar.f390480q;
        if (checkBox2 == null) {
            kotlin.jvm.internal.o.o("lisenceCheck");
            throw null;
        }
        textView.setEnabled(checkBox2.isChecked());
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/quota/widget/FinderLiveCloseRestrictConsumePanel$initContentView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
