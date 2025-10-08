package cl3;

import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.repairer.ui.RepairerMsgDebugUI;
import com.tencent.mm.plugin.repairer.ui.RepairerNormalContainerUI;
import com.tencent.mm.storage.i8;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class n2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerMsgDebugUI f24896d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f24897e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i8 f24898f;

    public n2(RepairerMsgDebugUI repairerMsgDebugUI, long j16, i8 i8Var) {
        this.f24896d = repairerMsgDebugUI;
        this.f24897e = j16;
        this.f24898f = i8Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/RepairerMsgDebugUI$onCreate$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        RepairerMsgDebugUI repairerMsgDebugUI = this.f24896d;
        Intent intent = new Intent(repairerMsgDebugUI.getContext(), (Class<?>) RepairerNormalContainerUI.class);
        d05.j0.a(intent, pl3.n4.class);
        intent.putExtra("Chat_Msg_Id", this.f24897e);
        intent.putExtra("Chat_User", this.f24898f.V0());
        AppCompatActivity context = repairerMsgDebugUI.getContext();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/plugin/repairer/ui/RepairerMsgDebugUI$onCreate$11", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/repairer/ui/RepairerMsgDebugUI$onCreate$11", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/RepairerMsgDebugUI$onCreate$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
