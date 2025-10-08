package cc2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class f9 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.finder.view.w2 f22250d;

    /* renamed from: e */
    public final /* synthetic */ p8 f22251e;

    public f9(com.tencent.mm.plugin.finder.view.w2 w2Var, p8 p8Var) {
        this.f22250d = w2Var;
        this.f22251e = p8Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/moreaction/VisitorMoreSettingOption$showMoreSettingPanel$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f22250d.h();
        e8 e8Var = this.f22251e.f22525f;
        if (e8Var != null) {
            e8Var.f22207h = null;
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/moreaction/VisitorMoreSettingOption$showMoreSettingPanel$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
