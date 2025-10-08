package cl3;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.repairer.ui.RepairerBlockDetectUI;
import com.tencent.mm.plugin.repairer.ui.RepairerNormalContainerUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class s extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerBlockDetectUI f24945d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(RepairerBlockDetectUI repairerBlockDetectUI) {
        super(1);
        this.f24945d = repairerBlockDetectUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        pl3.o0 state = (pl3.o0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        ft4.d dVar = state.f233567d;
        if (dVar != null && (dVar instanceof pl3.g0)) {
            pl3.g0 g0Var = (pl3.g0) dVar;
            StringBuilder sb6 = new StringBuilder();
            StringBuilder sb7 = new StringBuilder("\u65f6\u95f4\u70b9: ");
            sb7.append(g0Var.f328203b.f328193e.f328166a);
            sb7.append('(');
            pl3.f0 f0Var = g0Var.f328203b;
            sb7.append(qp4.m1.e(f0Var.f328193e.f328166a));
            sb7.append(")\n");
            sb6.append(sb7.toString());
            StringBuilder sb8 = new StringBuilder("Block\u65f6\u95f4: ");
            pl3.c cVar = f0Var.f328193e;
            sb8.append(cVar.f328167b);
            sb8.append("ms\n");
            sb6.append(sb8.toString());
            sb6.append("\u5806\u6808:\n");
            for (StackTraceElement stackTraceElement : cVar.f328168c) {
                sb6.append("    ");
                sb6.append(stackTraceElement.toString());
                sb6.append("\n");
            }
            RepairerBlockDetectUI repairerBlockDetectUI = this.f24945d;
            Intent intent = new Intent(repairerBlockDetectUI.getContext(), (Class<?>) RepairerNormalContainerUI.class);
            d05.j0.a(intent, pl3.d0.class);
            intent.putExtra("TraceInfo", sb6.toString());
            AppCompatActivity context = repairerBlockDetectUI.getContext();
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/repairer/ui/RepairerBlockDetectUI$onCreate$5", "invoke", "(Lcom/tencent/mm/plugin/repairer/ui/uic/RepairerBlockDetectState;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/repairer/ui/RepairerBlockDetectUI$onCreate$5", "invoke", "(Lcom/tencent/mm/plugin/repairer/ui/uic/RepairerBlockDetectState;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
        return oh5.f0.f319900a;
    }
}
