package ix2;

import android.view.View;
import com.tencent.mm.plugin.groupsolitaire.ui.GroupSolitatireEditUI;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class l0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GroupSolitatireEditUI f274946d;

    public l0(GroupSolitatireEditUI groupSolitatireEditUI) {
        this.f274946d = groupSolitatireEditUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/groupsolitaire/ui/GroupSolitatireEditUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = GroupSolitatireEditUI.V;
        GroupSolitatireEditUI groupSolitatireEditUI = this.f274946d;
        groupSolitatireEditUI.U6();
        groupSolitatireEditUI.V6();
        groupSolitatireEditUI.P6(2);
        ie0.a.h(this, "com/tencent/mm/plugin/groupsolitaire/ui/GroupSolitatireEditUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
