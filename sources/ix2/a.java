package ix2;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.telephony.TelephonyManager;
import com.tencent.mm.plugin.account.bind.ui.BindMContactUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class a implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ g f274886d;

    public a(g gVar) {
        this.f274886d = gVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        String stringExtra;
        cv0.a aVarA;
        g gVar = this.f274886d;
        Intent intent = new Intent(gVar.f274930c, (Class<?>) BindMContactUI.class);
        intent.putExtra("bind_scene", 0);
        String simCountryIso = ((TelephonyManager) gVar.f274930c.getSystemService("phone")).getSimCountryIso();
        if (!x8.K0(simCountryIso) && (aVarA = cv0.b.a(simCountryIso)) != null) {
            intent.putExtra("country_name", aVarA.f206380c);
            intent.putExtra("couttry_code", aVarA.f206379b);
        }
        Context context = gVar.f274930c;
        gVar.getClass();
        String stringExtra2 = null;
        m2.j("MicroMsg.TiemDatePicker", "startWizardActivity()", null);
        nh5.a.g("startWizardActivity: Param context should be a Activity :" + context.toString(), context instanceof Activity);
        Activity activity = (Activity) context;
        Intent intent2 = activity.getIntent();
        if (intent2 != null) {
            stringExtra2 = intent2.getStringExtra("WizardRootClass");
            stringExtra = intent2.getStringExtra("WizardTransactionId");
        } else {
            stringExtra = null;
        }
        intent.putExtra("WizardRootClass", stringExtra2);
        if (stringExtra != null) {
            intent.putExtra("WizardTransactionId", stringExtra);
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4098);
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.k(activity, arrayList.toArray(), "com/tencent/mm/plugin/groupsolitaire/ui/GroupSolitatireContactsPhoneNumPicker", "startBindActivity", "(Landroid/content/Context;Landroid/content/Intent;)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
    }
}
