package y45;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class y3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.snackbar.g f429971d;

    public y3(c4 c4Var, com.tencent.mm.ui.widget.snackbar.g gVar) {
        this.f429971d = gVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/widget/WeSnackBar$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.ui.widget.snackbar.g gVar = this.f429971d;
        if (gVar != null) {
            gVar.a();
        }
        ie0.a.h(this, "com/tencent/mm/ui/widget/WeSnackBar$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
