package i45;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.masssend.ui.MassSendMsgUI;
import com.tencent.mm.sdk.platformtools.x8;
import hl.i1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes.dex */
public final class e1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ g1 f266891d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(g1 g1Var) {
        super(1);
        this.f266891d = g1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        x25.l0 state = (x25.l0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        ft4.d dVar = state.f233567d;
        g1 g1Var = this.f266891d;
        if (dVar != null && (dVar instanceof x25.f0)) {
            ((i1) ((oh5.n) g1Var.f266904d).getValue()).e().setOnClickListener(new d1(g1Var, state));
        }
        if (((x25.c) state.a(x25.c.class)) != null) {
            LinkedList linkedList = state.f419610o;
            Iterator it = linkedList.iterator();
            int i16 = 0;
            int i17 = 0;
            while (it.hasNext()) {
                Integer num = (Integer) g1Var.f266905e.get((String) it.next());
                if (num != null && num.intValue() == 1) {
                    i16++;
                } else if (num != null && num.intValue() == 3) {
                    i17++;
                }
            }
            String strC1 = x8.c1(linkedList, ";");
            Intent intent = new Intent(g1Var.getActivity(), (Class<?>) MassSendMsgUI.class);
            intent.putExtra("mass_send_contact_list", strC1);
            intent.putExtra("mass_send_contact_chatroom", i16);
            intent.putExtra("mass_send_contact_label", i17);
            AppCompatActivity activity = g1Var.getActivity();
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(activity, arrayList.toArray(), "com/tencent/mm/ui/uic/SelectMassSendContactUIC$onCreate$2", "invoke", "(Lcom/tencent/mm/ui/mvvm/state/SelectContactState;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            activity.startActivity((Intent) arrayList.get(0));
            ie0.a.f(activity, "com/tencent/mm/ui/uic/SelectMassSendContactUIC$onCreate$2", "invoke", "(Lcom/tencent/mm/ui/mvvm/state/SelectContactState;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
        return oh5.f0.f319900a;
    }
}
