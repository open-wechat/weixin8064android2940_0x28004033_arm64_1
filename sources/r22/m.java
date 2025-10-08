package r22;

import android.view.View;
import java.util.ArrayList;
import wq4.vr2;

/* loaded from: classes2.dex */
public final class m implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ t f341532d;

    /* renamed from: e */
    public final /* synthetic */ vr2 f341533e;

    public m(t tVar, vr2 vr2Var) {
        this.f341532d = tVar;
        this.f341533e = vr2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/activity/template/FinderTemplateTopicHeaderUIC$initBottomBar$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        t.J3(this.f341532d, this.f341533e);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/activity/template/FinderTemplateTopicHeaderUIC$initBottomBar$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
