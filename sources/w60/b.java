package w60;

import android.view.View;
import java.util.ArrayList;
import tw4.g3;

/* loaded from: classes6.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g3 f389112d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f389113e;

    public b(g3 g3Var, di5.a aVar) {
        this.f389112d = g3Var;
        this.f389113e = aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/feature/openmsg/ui/OpenMsgFunctionTipHelper$showFunctionTips$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f389112d.f198535d.dismiss();
        this.f389113e.invoke();
        ie0.a.h(this, "com/tencent/mm/feature/openmsg/ui/OpenMsgFunctionTipHelper$showFunctionTips$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
