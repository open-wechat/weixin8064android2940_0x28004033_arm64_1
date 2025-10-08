package vi2;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class d1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g1 f382215d;

    public d1(g1 g1Var) {
        this.f382215d = g1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/post/PostExtendLinkUIC$checkRedPackVisible$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        g1 g1Var = this.f382215d;
        di5.a aVar = g1Var.f382255h;
        if (aVar != null) {
            aVar.invoke();
        }
        View view2 = g1Var.f382251d;
        TextView textView = view2 != null ? (TextView) view2.findViewById(R.id.u2f) : null;
        if (textView != null) {
            textView.setVisibility(8);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/post/PostExtendLinkUIC$checkRedPackVisible$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
