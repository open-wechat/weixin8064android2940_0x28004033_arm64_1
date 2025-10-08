package cl3;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.repairer.ui.RepairerMsgDebugUI;
import com.tencent.mm.plugin.repairer.ui.RepairerShowMsgXmlUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class r2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerMsgDebugUI f24939d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f24940e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f24941f;

    public r2(RepairerMsgDebugUI repairerMsgDebugUI, long j16, String str) {
        this.f24939d = repairerMsgDebugUI;
        this.f24940e = j16;
        this.f24941f = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/RepairerMsgDebugUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent(this.f24939d.getContext(), (Class<?>) RepairerShowMsgXmlUI.class);
        intent.putExtra("Chat_Msg_Id", this.f24940e);
        intent.putExtra("Chat_User", this.f24941f);
        RepairerMsgDebugUI repairerMsgDebugUI = this.f24939d;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(repairerMsgDebugUI, arrayList2.toArray(), "com/tencent/mm/plugin/repairer/ui/RepairerMsgDebugUI$onCreate$2", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        repairerMsgDebugUI.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(repairerMsgDebugUI, "com/tencent/mm/plugin/repairer/ui/RepairerMsgDebugUI$onCreate$2", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/RepairerMsgDebugUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
