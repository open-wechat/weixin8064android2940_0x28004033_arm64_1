package fl3;

import android.view.View;
import android.widget.Toast;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerTextStatusShowConfigUI;
import com.tencent.mm.sdk.platformtools.v9;
import com.tencent.wechat.aff.status.StatusLogicCommentManager;
import com.tencent.wechat.aff.status.StatusStorageManager;
import gf5.k90;
import gf5.m90;
import java.util.ArrayList;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public final class m6 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ RepairerTextStatusShowConfigUI f231432d;

    public m6(RepairerTextStatusShowConfigUI repairerTextStatusShowConfigUI) {
        this.f231432d = repairerTextStatusShowConfigUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i16;
        LinkedList<k90> linkedList;
        LinkedList linkedList2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/demo/RepairerTextStatusShowConfigUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ((ia0.z0) ((ja0.f0) bv4.n0.c(ja0.f0.class))).getClass();
        if ((vs4.c.a() || v9.f182561c) && r44.u.f342023c) {
            m90 m90VarSelectStatusInfoWithUsername = StatusStorageManager.getInstance().selectStatusInfoWithUsername("", 0, -1, -1L);
            int size = (m90VarSelectStatusInfoWithUsername == null || (linkedList2 = m90VarSelectStatusInfoWithUsername.f242262g) == null) ? 0 : linkedList2.size();
            if (m90VarSelectStatusInfoWithUsername == null || (linkedList = m90VarSelectStatusInfoWithUsername.f242262g) == null) {
                i16 = 0;
            } else {
                i16 = 0;
                for (k90 k90Var : linkedList) {
                    if (StatusStorageManager.getInstance().deleteStatusInfoWithId(k90Var.e(), k90Var.f241580o).f242259d) {
                        i16++;
                    }
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.StatusInfoAffStorage", "debugClearAffDB: origin size=" + size + ", deleteCount=" + i16, null);
            StatusLogicCommentManager.getInstance().clearAllMessage();
        }
        Toast.makeText(this.f231432d.getContext(), "done", 0).show();
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/demo/RepairerTextStatusShowConfigUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
