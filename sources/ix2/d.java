package ix2;

import android.view.View;
import com.tencent.mm.plugin.groupsolitaire.ui.GroupSolitatireEditUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class d implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ g f274897d;

    public d(g gVar) {
        this.f274897d = gVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/groupsolitaire/ui/GroupSolitatireContactsPhoneNumPicker$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        g gVar = this.f274897d;
        f fVar = gVar.f274934g;
        if (fVar != null) {
            m2.j("MicroMsg.TiemDatePicker", "[getPhoneNum] :%s", gVar.f274935h);
            String str = gVar.f274935h;
            m0 m0Var = (m0) fVar;
            o9.i iVar = m0Var.f274954a.f274928a;
            if (iVar != null) {
                iVar.dismiss();
            }
            n0 n0Var = m0Var.f274955b;
            GroupSolitatireEditUI groupSolitatireEditUI = n0Var.f274957d;
            int i16 = GroupSolitatireEditUI.V;
            groupSolitatireEditUI.L6(str);
            n0Var.f274957d.P6(5);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/groupsolitaire/ui/GroupSolitatireContactsPhoneNumPicker$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
