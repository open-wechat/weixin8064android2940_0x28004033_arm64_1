package ah;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.Toast;
import com.tencent.matrix.batterycanary.stats.ui.BatteryStatsActivity;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f3209d;

    public b(o oVar) {
        this.f3209d = oVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        o oVar = this.f3209d;
        if (oVar.f3244f == null) {
            View view = oVar.f3243e;
            if (view != null) {
                Toast.makeText(view.getContext(), "Search TAG 'TOP_THREAD_DUMP' for detail report", 1).show();
                return;
            }
            return;
        }
        Intent intent = new Intent(oVar.f3244f.d(), (Class<?>) BatteryStatsActivity.class);
        if (!(oVar.f3244f.d() instanceof Activity)) {
            intent.addFlags(268435456);
        }
        Context contextD = oVar.f3244f.d();
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(contextD, arrayList.toArray(), "com/tencent/matrix/batterycanary/shell/ui/TopThreadIndicator$2", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        contextD.startActivity((Intent) arrayList.get(0));
        ie0.a.f(contextD, "com/tencent/matrix/batterycanary/shell/ui/TopThreadIndicator$2", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
