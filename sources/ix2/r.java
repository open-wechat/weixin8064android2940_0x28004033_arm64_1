package ix2;

import android.view.View;
import com.tencent.mm.plugin.groupsolitaire.ui.GroupSolitatireEditUI;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class r implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GroupSolitatireEditUI f274963d;

    public r(GroupSolitatireEditUI groupSolitatireEditUI) {
        this.f274963d = groupSolitatireEditUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/groupsolitaire/ui/GroupSolitatireEditUI$13", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = GroupSolitatireEditUI.V;
        this.f274963d.O6(false);
        ie0.a.h(this, "com/tencent/mm/plugin/groupsolitaire/ui/GroupSolitatireEditUI$13", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
