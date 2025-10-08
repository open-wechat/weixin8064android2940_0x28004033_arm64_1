package k83;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public class w4 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ a5 f287664d;

    public w4(a5 a5Var) {
        this.f287664d = a5Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        a5 a5Var = this.f287664d;
        if (a5Var.f287289d.findViewById(R.id.k6o) != null) {
            a5Var.f287289d.N6(2);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
