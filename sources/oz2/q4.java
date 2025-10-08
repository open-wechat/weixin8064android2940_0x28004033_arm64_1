package oz2;

import android.view.View;
import com.tencent.mm.plugin.label.ui.ContactEditLabel;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class q4 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ n4 f323410d;

    /* renamed from: e */
    public final /* synthetic */ u4 f323411e;

    public q4(n4 n4Var, u4 u4Var) {
        this.f323410d = n4Var;
        this.f323411e = u4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/label/ui/HeaderLabelDataItem$HeaderLabelViewItem$setHolderView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        n4 n4Var = this.f323410d;
        n4Var.a();
        n4Var.a().setText(" ");
        t4 t4Var = this.f323411e.F;
        if (t4Var == null) {
            kotlin.jvm.internal.o.o("textListener");
            throw null;
        }
        ContactEditLabel contactEditLabel = ((x) t4Var).f323470a;
        contactEditLabel.f134720i = "";
        contactEditLabel.enableOptionMenu(!x8.K0(""));
        if (n4Var.b().getVisibility() == 0) {
            n4Var.b().setVisibility(8);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/label/ui/HeaderLabelDataItem$HeaderLabelViewItem$setHolderView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
