package kl3;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerStateCenterDemoUI;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.ArrayList;
import java.util.Collections;
import zh1.d0;

/* loaded from: classes.dex */
public final class d extends d0 {
    @Override // zh1.d0, zh1.c0
    public void M(BallInfo ballInfo) {
    }

    @Override // zh1.d0, zh1.c0
    public void k0(BallInfo ballInfo) {
        Context context = a3.f181960a;
        Intent intent = new Intent(context, (Class<?>) RepairerStateCenterDemoUI.class);
        intent.addFlags(268435456);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/repairer/ui/floatball/RepairerMonitorFloatBallHelper$Companion$repairerMonitorFloatBallInfoEventListener$1", "onFloatBallInfoClicked", "(Lcom/tencent/mm/plugin/ball/model/BallInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/repairer/ui/floatball/RepairerMonitorFloatBallHelper$Companion$repairerMonitorFloatBallInfoEventListener$1", "onFloatBallInfoClicked", "(Lcom/tencent/mm/plugin/ball/model/BallInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    @Override // zh1.d0, zh1.c0
    public void w0(BallInfo ballInfo) {
    }
}
