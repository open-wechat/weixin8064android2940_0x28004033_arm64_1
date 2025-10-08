package sz0;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.plugin.account.friend.ui.FindMContactAddUI;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class h implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FindMContactAddUI f359736d;

    public h(FindMContactAddUI findMContactAddUI) {
        this.f359736d = findMContactAddUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/friend/ui/FindMContactAddUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StringBuilder sb6 = new StringBuilder();
        rg0.j1.b();
        sb6.append(rg0.m.e());
        sb6.append(",");
        FindMContactAddUI findMContactAddUI = this.f359736d;
        sb6.append(findMContactAddUI.getClass().getName());
        sb6.append(",R300_300_AddAllButton,");
        rg0.j1.b();
        sb6.append(rg0.m.f("R300_300_AddAllButton"));
        sb6.append(",3");
        l01.a.b(10645, sb6.toString());
        int i16 = findMContactAddUI.f68896u;
        if (i16 == 2) {
            findMContactAddUI.f68885g.f(true);
            findMContactAddUI.f68885g.notifyDataSetChanged();
            findMContactAddUI.f68892q.setVisibility(8);
            TextView textView = findMContactAddUI.f68891p;
            if (textView != null) {
                textView.setVisibility(0);
            }
        } else if (i16 == 1) {
            findMContactAddUI.f68885g.f(true);
            findMContactAddUI.f68885g.notifyDataSetChanged();
            FindMContactAddUI.Q6(findMContactAddUI);
        } else {
            findMContactAddUI.f68885g.f(true);
            findMContactAddUI.f68885g.notifyDataSetChanged();
            findMContactAddUI.f68892q.setVisibility(8);
            TextView textView2 = findMContactAddUI.f68891p;
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/account/friend/ui/FindMContactAddUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
