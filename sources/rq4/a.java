package rq4;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.KillSelfEvent;
import com.tencent.mm.process.KillProcessHelperActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import f4.d;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import nl.g0;
import zg.c;

/* loaded from: classes6.dex */
public final class a {
    public a(i iVar) {
    }

    public final void a(Context context, boolean z16) {
        o.g(context, "context");
        m2.n("MicroMsg.KillProcessHelperActivity", new Throwable("killSelf"), "killAllProcessAndStartDstIntent() called with: context = " + context, new Object[0]);
        KillSelfEvent killSelfEvent = new KillSelfEvent();
        killSelfEvent.f51800g.f212607a = 0;
        killSelfEvent.e();
        List listN = c.n(context);
        ArrayList arrayList = new ArrayList();
        Iterator it = listN.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) ((d) it.next()).f225778a;
            if (num != null) {
                arrayList.add(num);
            }
        }
        if (!arrayList.isEmpty()) {
            g0.f312543a.d(arrayList);
        }
        Intent intent = new Intent(context, (Class<?>) KillProcessHelperActivity.class);
        intent.addFlags(268435456);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/process/KillProcessHelperActivity$Companion", "killAllProcessAndRestartLauncher", "(Landroid/content/Context;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(context, "com/tencent/mm/process/KillProcessHelperActivity$Companion", "killAllProcessAndRestartLauncher", "(Landroid/content/Context;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        if (z16) {
            int i16 = c4.f198366n;
            b4 b4Var = new b4(context);
            b4Var.f198353c = context.getResources().getString(R.string.f46439vx);
            b4Var.f198357g = 2;
            b4Var.c();
        }
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null) {
            activity.overridePendingTransition(0, 0);
        }
    }
}
