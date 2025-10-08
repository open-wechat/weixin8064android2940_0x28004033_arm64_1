package h45;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes11.dex */
public class k implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ o f259089d;

    public k(o oVar) {
        this.f259089d = oVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/twitter/TwitterDialog$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        o oVar = this.f259089d;
        ((j) oVar.f259095e).c();
        oVar.dismiss();
        ie0.a.h(this, "com/tencent/mm/ui/twitter/TwitterDialog$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
