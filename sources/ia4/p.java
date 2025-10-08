package ia4;

import android.view.View;
import com.tencent.mm.pluginsdk.ui.chat.ChatFooter;
import com.tencent.mm.pluginsdk.ui.chat.v4;
import com.tencent.mm.pluginsdk.ui.chat.x1;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class p implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ l0 f268995d;

    public p(l0 l0Var) {
        this.f268995d = l0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/transvoice/ui/TransVoiceDialog$init$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("MicroMsg.TransVoiceDialog", "sendVoiceMsg onClick.", null);
        l0 l0Var = this.f268995d;
        o oVar = l0Var.f268986y0;
        boolean z16 = false;
        if (oVar != null) {
            String str = l0Var.D;
            Long lValueOf = Long.valueOf(l0Var.C);
            x1 x1Var = (x1) oVar;
            m2.j("MicroMsg.ChatFooter", "onVoiceMsgSend, fileName: %s.", str);
            int iIntValue = lValueOf != null ? lValueOf.intValue() : 0;
            ChatFooter chatFooter = x1Var.f180321a;
            v4 v4Var = chatFooter.Q;
            if (true == (v4Var != null ? v4Var.o(str, iIntValue, chatFooter.getQuoteMsgInfo()) : false)) {
                z16 = true;
            }
        }
        if (z16) {
            l0Var.E = true;
        }
        l0Var.C(7);
        ie0.a.h(this, "com/tencent/mm/plugin/transvoice/ui/TransVoiceDialog$init$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
