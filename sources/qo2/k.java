package qo2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class k implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ q f338403d;

    public k(q qVar) {
        this.f338403d = qVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/teens/FinderTeensGuideDetailDialog$initView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f338403d.dismiss();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/teens/FinderTeensGuideDetailDialog$initView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
