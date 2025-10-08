package x62;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class c implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ h f421016d;

    public c(h hVar) {
        this.f421016d = hVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/component/ui/NoticeCancelEditTipsDialog$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        View.OnClickListener onClickListener = this.f421016d.R;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/component/ui/NoticeCancelEditTipsDialog$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
