package k83;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.multitalk.ui.widget.CollapseView;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class s implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f287605d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CollapseView f287606e;

    public s(CollapseView collapseView, t tVar) {
        this.f287606e = collapseView;
        this.f287605d = tVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/multitalk/ui/widget/CollapseView$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (this.f287606e.findViewById(R.id.k6o) != null) {
            this.f287605d.a();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/multitalk/ui/widget/CollapseView$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
