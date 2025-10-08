package r22;

import android.view.View;
import java.util.ArrayList;
import wq4.vr2;

/* loaded from: classes2.dex */
public final class s implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f341543d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ vr2 f341544e;

    public s(t tVar, vr2 vr2Var) {
        this.f341543d = tVar;
        this.f341544e = vr2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/activity/template/FinderTemplateTopicHeaderUIC$updateViews$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        t.J3(this.f341543d, this.f341544e);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/activity/template/FinderTemplateTopicHeaderUIC$updateViews$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
