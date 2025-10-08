package r22;

import android.view.View;
import java.util.ArrayList;
import y32.q0;

/* loaded from: classes2.dex */
public final class v implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ x f341548d;

    /* renamed from: e */
    public final /* synthetic */ q0 f341549e;

    public v(x xVar, q0 q0Var) {
        this.f341548d = xVar;
        this.f341549e = q0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/activity/template/FinderTemplateTopicTabUIC$onError$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f341548d.v4();
        q0 q0Var = this.f341549e;
        q0Var.f429285b.setVisibility(0);
        q0Var.f429287d.setVisibility(8);
        q0Var.f429286c.setVisibility(0);
        q0Var.f429285b.setOnClickListener(null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/activity/template/FinderTemplateTopicTabUIC$onError$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
