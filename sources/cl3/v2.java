package cl3;

import android.view.View;
import com.tencent.mm.plugin.repairer.ui.RepairerMsgDebugUI;
import com.tencent.mm.storage.i8;
import java.util.ArrayList;
import nt0.kc;

/* loaded from: classes.dex */
public final class v2 implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i8 f24984d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RepairerMsgDebugUI f24985e;

    public v2(i8 i8Var, RepairerMsgDebugUI repairerMsgDebugUI) {
        this.f24984d = i8Var;
        this.f24985e = repairerMsgDebugUI;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/RepairerMsgDebugUI$onCreate$6", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        i8 i8Var = this.f24984d;
        if (i8Var != null) {
            i8Var.h1(kc.c() - 1209600000);
            sn0.g0.U0.s(i8Var.V0(), i8Var.getMsgId(), i8Var);
            int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(this.f24985e);
            b4Var.f198353c = "\u6d88\u606f\u63a5\u6536\u65f6\u95f4\u5df2\u4fee\u6539\u4e3a14\u5929\u4e4b\u524d";
            b4Var.c();
        }
        ie0.a.i(true, this, "com/tencent/mm/plugin/repairer/ui/RepairerMsgDebugUI$onCreate$6", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
