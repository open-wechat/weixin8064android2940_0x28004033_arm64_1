package cl3;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.repairer.ui.RepairerMsgDebugUI;
import com.tencent.mm.plugin.repairer.ui.RepairerUploadTestUI;
import com.tencent.mm.storage.i8;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class u2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerMsgDebugUI f24976d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i8 f24977e;

    public u2(RepairerMsgDebugUI repairerMsgDebugUI, i8 i8Var) {
        this.f24976d = repairerMsgDebugUI;
        this.f24977e = i8Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/RepairerMsgDebugUI$onCreate$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent((Context) this.f24976d, (Class<?>) RepairerUploadTestUI.class);
        i8 i8Var = this.f24977e;
        intent.putExtra("xmlContent", i8Var != null ? i8Var.X1() : null);
        intent.putExtra("msgId", i8Var != null ? Long.valueOf(i8Var.getMsgId()) : null);
        intent.putExtra("fromUsername", i8Var != null ? i8Var.V0() : null);
        intent.putExtra("toUsername", i8Var != null ? i8Var.V0() : null);
        RepairerMsgDebugUI repairerMsgDebugUI = this.f24976d;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(repairerMsgDebugUI, arrayList2.toArray(), "com/tencent/mm/plugin/repairer/ui/RepairerMsgDebugUI$onCreate$5", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        repairerMsgDebugUI.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(repairerMsgDebugUI, "com/tencent/mm/plugin/repairer/ui/RepairerMsgDebugUI$onCreate$5", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/RepairerMsgDebugUI$onCreate$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
