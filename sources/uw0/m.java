package uw0;

import android.view.View;
import com.tencent.mm.ui.widget.dialog.o3;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class m implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ o3 f376337d;

    public m(n nVar, o3 o3Var) {
        this.f376337d = o3Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/msgsubscription/ui/SubscribeMsgDetailUI$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f376337d.z();
        ie0.a.h(this, "com/tencent/mm/msgsubscription/ui/SubscribeMsgDetailUI$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
