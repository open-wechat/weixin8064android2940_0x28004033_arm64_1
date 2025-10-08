package gr4;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.recovery.ui.RecoveryUI;
import hr4.u;
import hr4.w;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes11.dex */
public class n implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ o f255524d;

    public n(o oVar) {
        this.f255524d = oVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        RecoveryUI recoveryUI;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/recovery/ui/RecoveryUI$2$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        RecoveryUI recoveryUI2 = this.f255524d.f255525d.f255527e.f255536d;
        int i16 = RecoveryUI.f181727o;
        recoveryUI2.getClass();
        u.b("MicroMsg.recovery.ui", "restart WeChat", new Object[0]);
        w wVar = new w(recoveryUI2.getApplication(), "recovery_statistic");
        wVar.e();
        int i17 = wVar.getInt("crash_count", 0);
        boolean z16 = wVar.getBoolean("launch_recovery", false);
        boolean z17 = wVar.getBoolean("launch_recovery_real", false);
        wVar.getBoolean("recover_from_crash", false);
        int i18 = wVar.getInt("recovery_status", -1);
        int i19 = wVar.getInt("recovery_from", 0);
        int i26 = wVar.getInt("recover_internal_status", 0);
        int i27 = wVar.getInt("recover_launch_mode", 0);
        long j16 = wVar.getLong("recover_running_time", 0L);
        wVar.getBoolean("recover_is_discard", false);
        String string = wVar.getString("recover_app_ver", "");
        wVar.g("crash_count", i17);
        wVar.putBoolean("launch_recovery", z16);
        wVar.putBoolean("launch_recovery_real", z17);
        wVar.putBoolean("recover_from_crash", true);
        wVar.putInt("recovery_status", i18);
        wVar.putInt("recovery_from", i19);
        wVar.putInt("recover_internal_status", i26);
        wVar.putInt("recover_launch_mode", i27);
        wVar.putLong("recover_running_time", j16);
        wVar.putBoolean("recover_is_discard", false);
        wVar.putString("recover_app_ver", string);
        wVar.c();
        u.a(recoveryUI2.getApplicationContext());
        Intent launchIntentForPackage = recoveryUI2.getApplication().getPackageManager().getLaunchIntentForPackage(recoveryUI2.getPackageName());
        if (launchIntentForPackage != null) {
            launchIntentForPackage.addFlags(268468224);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(launchIntentForPackage);
            Collections.reverse(arrayList2);
            ie0.a.d(recoveryUI2, arrayList2.toArray(), "com/tencent/mm/recovery/ui/RecoveryUI", "restart", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            recoveryUI = recoveryUI2;
            recoveryUI.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(recoveryUI, "com/tencent/mm/recovery/ui/RecoveryUI", "restart", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            recoveryUI.overridePendingTransition(0, 0);
        } else {
            recoveryUI = recoveryUI2;
        }
        recoveryUI.finish();
        ie0.a.h(this, "com/tencent/mm/recovery/ui/RecoveryUI$2$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
