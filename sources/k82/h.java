package k82;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class h implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ j f287165d;

    public h(j jVar) {
        this.f287165d = jVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/gift/widget/GiftActivityJumpToastWidget$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        j jVar = this.f287165d;
        jVar.c();
        jVar.e(jVar.f287123e);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/gift/widget/GiftActivityJumpToastWidget$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
