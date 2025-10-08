package od2;

import android.view.View;
import java.util.ArrayList;
import wq4.rv1;

/* loaded from: classes.dex */
public final class n6 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ p6 f318407d;

    /* renamed from: e */
    public final /* synthetic */ rv1 f318408e;

    public n6(p6 p6Var, rv1 rv1Var) {
        this.f318407d = p6Var;
        this.f318408e = rv1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveNoticeAdapter$onBindViewHolder$1$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.l lVar = this.f318407d.f318463d;
        if (lVar != null) {
            lVar.invoke(this.f318408e);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveNoticeAdapter$onBindViewHolder$1$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
