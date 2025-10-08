package w60;

import android.view.View;
import java.util.ArrayList;
import tw4.g3;

/* loaded from: classes6.dex */
public final class c implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g3 f389114d;

    public c(g3 g3Var) {
        this.f389114d = g3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/feature/openmsg/ui/OpenMsgFunctionTipHelper$showFunctionTips$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f389114d.f198535d.dismiss();
        ie0.a.h(this, "com/tencent/mm/feature/openmsg/ui/OpenMsgFunctionTipHelper$showFunctionTips$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
