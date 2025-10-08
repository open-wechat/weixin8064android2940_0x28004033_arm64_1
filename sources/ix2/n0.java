package ix2;

import android.view.View;
import android.widget.RelativeLayout;
import com.tencent.mm.plugin.groupsolitaire.ui.GroupSolitatireEditUI;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class n0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GroupSolitatireEditUI f274957d;

    public n0(GroupSolitatireEditUI groupSolitatireEditUI) {
        this.f274957d = groupSolitatireEditUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/groupsolitaire/ui/GroupSolitatireEditUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = GroupSolitatireEditUI.V;
        GroupSolitatireEditUI groupSolitatireEditUI = this.f274957d;
        groupSolitatireEditUI.U6();
        View view2 = groupSolitatireEditUI.f133767w;
        if ((view2 instanceof MMEditText) && (view2.getParent() instanceof RelativeLayout)) {
            ((RelativeLayout) groupSolitatireEditUI.f133767w.getParent()).setTag(1);
        }
        g gVar = new g(groupSolitatireEditUI);
        gVar.f274934g = new m0(this, gVar);
        groupSolitatireEditUI.S = gVar;
        gVar.a();
        groupSolitatireEditUI.P6(4);
        ie0.a.h(this, "com/tencent/mm/plugin/groupsolitaire/ui/GroupSolitatireEditUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
