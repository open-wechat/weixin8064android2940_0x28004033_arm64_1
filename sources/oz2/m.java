package oz2;

import android.view.View;
import com.tencent.mm.plugin.label.ui.AbsLabelUserDialog;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class m implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ AbsLabelUserDialog f323364d;

    public m(AbsLabelUserDialog absLabelUserDialog) {
        this.f323364d = absLabelUserDialog;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/label/ui/AbsLabelUserDialog$initContentView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f323364d.cancel();
        ie0.a.h(this, "com/tencent/mm/plugin/label/ui/AbsLabelUserDialog$initContentView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
