package sz0;

import android.view.View;
import com.tencent.mm.plugin.account.friend.ui.FindMContactAddUI;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class i implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FindMContactAddUI f359739d;

    public i(FindMContactAddUI findMContactAddUI) {
        this.f359739d = findMContactAddUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/friend/ui/FindMContactAddUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FindMContactAddUI findMContactAddUI = this.f359739d;
        findMContactAddUI.f68892q.setVisibility(0);
        findMContactAddUI.f68891p.setVisibility(8);
        findMContactAddUI.f68885g.f(false);
        findMContactAddUI.f68885g.notifyDataSetChanged();
        ie0.a.h(this, "com/tencent/mm/plugin/account/friend/ui/FindMContactAddUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
