package cl3;

import android.view.View;
import com.tencent.mm.plugin.repairer.ui.RepairerMsgDebugUI;
import com.tencent.mm.storage.i8;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class t2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i8 f24963d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RepairerMsgDebugUI f24964e;

    public t2(i8 i8Var, RepairerMsgDebugUI repairerMsgDebugUI) {
        this.f24963d = i8Var;
        this.f24964e = repairerMsgDebugUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/RepairerMsgDebugUI$onCreate$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        i8 i8Var = this.f24963d;
        com.tencent.mm.sdk.platformtools.b0.e(i8Var != null ? i8Var.X1() : null);
        int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
        com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(this.f24964e);
        b4Var.f198353c = "\u590d\u5236\u6210\u529f";
        b4Var.c();
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/RepairerMsgDebugUI$onCreate$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
