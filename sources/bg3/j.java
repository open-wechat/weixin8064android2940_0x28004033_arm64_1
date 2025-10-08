package bg3;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class j implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f15702d;

    public j(c cVar) {
        this.f15702d = cVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/profile/ui/more_info/InfoItemConvert$onBindViewHolder$1$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f15702d.f15691t.invoke();
        ie0.a.h(this, "com/tencent/mm/plugin/profile/ui/more_info/InfoItemConvert$onBindViewHolder$1$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
