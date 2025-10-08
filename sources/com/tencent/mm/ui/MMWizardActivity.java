package com.tencent.mm.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes6.dex */
public abstract class MMWizardActivity extends MMActivity {

    /* renamed from: e */
    public static final Map f185346e = new HashMap();

    public static void O6(Context context, Intent intent) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMWizardActivity", "startWizardActivity()", null);
        String stringExtra = intent.getStringExtra("WizardRootClass");
        String stringExtra2 = intent.getStringExtra("WizardTransactionId");
        boolean z16 = context instanceof Activity;
        Intent intent2 = z16 ? ((Activity) context).getIntent() : null;
        if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra) && intent2 != null) {
            stringExtra = intent2.getStringExtra("WizardRootClass");
            stringExtra2 = intent2.getStringExtra("WizardTransactionId");
            if (intent2.getComponent() != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMWizardActivity", "start wizard, callerIntent class=%s", intent2.getComponent().getClassName());
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMWizardActivity", "start wizard, root=%s", stringExtra);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
            intent.putExtra("WizardRootClass", stringExtra);
        }
        if (stringExtra2 != null) {
            intent.putExtra("WizardTransactionId", stringExtra2);
        }
        if (intent.getExtras() == null) {
            intent.putExtras(new Bundle());
        }
        if (!z16) {
            intent.addFlags(268435456);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/ui/MMWizardActivity", "startWizardActivity", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/ui/MMWizardActivity", "startWizardActivity", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public static void P6(Context context, Intent intent, Intent intent2) {
        try {
            StringBuilder sb6 = new StringBuilder("trans.");
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            sb6.append(SystemClock.elapsedRealtime());
            sb6.append(".");
            sb6.append(intent2.hashCode());
            String string = sb6.toString();
            ((HashMap) f185346e).put(string, intent2);
            intent.putExtra("WizardTransactionId", string);
            Intent intent3 = ((Activity) context).getIntent();
            if (intent3 != null) {
                intent3.putExtra("WizardTransactionId", string);
            }
            O6(context, intent);
        } catch (Exception e16) {
            boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMWizardActivity", "%s", com.tencent.mm.sdk.platformtools.c4.c(e16));
        }
    }

    public void K6() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMWizardActivity", "cancel()", null);
        String stringExtra = getIntent().getStringExtra("WizardTransactionId");
        Map map = f185346e;
        Intent intent = (Intent) ((HashMap) map).get(stringExtra);
        ((HashMap) map).remove(stringExtra);
        if (intent != null) {
            intent.toString();
        }
    }

    public void L6(int i16) {
        String stringExtra = getIntent().getStringExtra("WizardRootClass");
        String stringExtra2 = getIntent().getStringExtra("WizardTransactionId");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMWizardActivity", "exit resultCode:%d, rootClass:%s, transaction:%s", Integer.valueOf(i16), stringExtra, stringExtra2);
        Map map = f185346e;
        Intent intent = (Intent) ((HashMap) map).get(stringExtra2);
        ((HashMap) map).remove(stringExtra2);
        if (intent == null) {
            intent = new Intent();
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra) && intent.getComponent() != null) {
            stringExtra = intent.getComponent().getClassName();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMWizardActivity", "exit component rootClass %s", stringExtra);
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
            try {
                intent.putExtra("wizard_activity_result_code", i16);
                intent.setClassName(this, stringExtra);
                intent.addFlags(67108864);
                if (intent.getStringExtra("WizardRootClass") != null) {
                    O6(this, intent);
                } else {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(intent);
                    Collections.reverse(arrayList);
                    ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/ui/MMWizardActivity", "exit", "(I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    startActivity((Intent) arrayList.get(0));
                    ie0.a.f(this, "com/tencent/mm/ui/MMWizardActivity", "exit", "(I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                }
            } catch (Exception unused) {
            }
        }
        rd5.u0 u0Var = rd5.t0.f344539d;
        td tdVar = new td(this);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.z(tdVar, 200L, false);
    }

    public void M6() {
        N6(1);
    }

    public void N6(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMWizardActivity", "finishWizard()", null);
        L6(i16);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMWizardActivity", "onCreate()", null);
        if (com.tencent.mm.sdk.platformtools.c2.b(getIntent().getExtras(), "WizardRootKillSelf", false)) {
            super.finish();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMWizardActivity", "finish wizard, root=" + getComponentName().getClassName(), null);
            L6(getIntent().getExtras().getInt("wizard_activity_result_code"));
        }
    }
}
