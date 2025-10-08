package od2;

import android.view.View;
import java.util.ArrayList;
import wq4.kr1;

/* loaded from: classes3.dex */
public final class m2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ p2 f318381d;

    /* renamed from: e */
    public final /* synthetic */ kotlin.jvm.internal.h0 f318382e;

    public m2(p2 p2Var, kotlin.jvm.internal.h0 h0Var) {
        this.f318381d = p2Var;
        this.f318382e = h0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveCommentManagerAdapter$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.l lVar = this.f318381d.f318454d;
        if (lVar != null) {
            lVar.invoke(((kr1) this.f318382e.f292782d).getString(0));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveCommentManagerAdapter$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
