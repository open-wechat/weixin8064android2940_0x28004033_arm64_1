package x62;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class b implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ h f421015d;

    public b(h hVar) {
        this.f421015d = hVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/component/ui/NoticeCancelEditTipsDialog$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f421015d.z();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/component/ui/NoticeCancelEditTipsDialog$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
