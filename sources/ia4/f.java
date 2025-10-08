package ia4;

import android.view.View;
import com.tencent.mm.plugin.transvoice.ui.LanguageChoiceLayout;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class f implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ LanguageChoiceLayout f268951d;

    public f(LanguageChoiceLayout languageChoiceLayout) {
        this.f268951d = languageChoiceLayout;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/transvoice/ui/LanguageChoiceLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f268951d.a();
        ie0.a.h(this, "com/tencent/mm/plugin/transvoice/ui/LanguageChoiceLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
