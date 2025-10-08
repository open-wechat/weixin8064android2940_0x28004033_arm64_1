package qo2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class u implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f338422d;

    public u(v vVar) {
        this.f338422d = vVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/teens/FinderTeensRestDialog$initView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        r rVar = r.f338417g;
        v vVar = this.f338422d;
        vVar.f338429m = rVar;
        vVar.dismiss();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/teens/FinderTeensRestDialog$initView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
