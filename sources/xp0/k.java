package xp0;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class k implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f425786d;

    public k(di5.a aVar) {
        this.f425786d = aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/movie_composing/panel/sticker/subviews/WhenPickerView$setWhereEditView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f425786d.invoke();
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/sticker/subviews/WhenPickerView$setWhereEditView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
