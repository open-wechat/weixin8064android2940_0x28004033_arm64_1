package k83;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public class f4 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ a5 f287386d;

    public f4(a5 a5Var) {
        this.f287386d = a5Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        a5 a5Var = this.f287386d;
        if (a5Var.f287289d.findViewById(R.id.k6o) != null) {
            a5Var.f287289d.N6(1);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
