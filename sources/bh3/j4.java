package bh3;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.qqmail.ui.ReadMailUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class j4 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ReadMailUI f16034d;

    public j4(ReadMailUI readMailUI) {
        this.f16034d = readMailUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/qqmail/ui/ReadMailUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ReadMailUI readMailUI = this.f16034d;
        if (readMailUI.f145721r.getVisibility() == 8) {
            readMailUI.f145720q.setText(R.string.hrm);
            View view2 = readMailUI.f145721r;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/qqmail/ui/ReadMailUI$4", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/qqmail/ui/ReadMailUI$4", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            readMailUI.f145721r.post(new i4(this));
            readMailUI.f145724u.setVisibility(0);
        } else {
            readMailUI.f145720q.setText(R.string.hrn);
            View view3 = readMailUI.f145721r;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/qqmail/ui/ReadMailUI$4", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/qqmail/ui/ReadMailUI$4", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            readMailUI.f145724u.setVisibility(8);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/qqmail/ui/ReadMailUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
