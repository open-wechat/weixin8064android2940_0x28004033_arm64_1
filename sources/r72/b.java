package r72;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ d f342945d;

    public b(d dVar) {
        this.f342945d = dVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/convert/comment/FinderLiveConvertCommentAdapter$_onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f342945d.f342948i.invoke();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/convert/comment/FinderLiveConvertCommentAdapter$_onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
