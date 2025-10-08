package cr;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.telephony.TelephonyManager;
import com.tencent.mm.plugin.account.bind.ui.BindMContactUI;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMFragmentActivity;

/* loaded from: classes.dex */
public class z implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f205463d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ dr.f0 f205464e;

    public z(b0 b0Var, Activity activity, dr.f0 f0Var) {
        this.f205463d = activity;
        this.f205464e = f0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        cv0.a aVarA;
        Activity activity = this.f205463d;
        Intent intent = new Intent(activity, (Class<?>) BindMContactUI.class);
        intent.putExtra("bind_scene", 3);
        String simCountryIso = ((TelephonyManager) activity.getSystemService("phone")).getSimCountryIso();
        if (!x8.K0(simCountryIso) && (aVarA = cv0.b.a(simCountryIso)) != null) {
            intent.putExtra("country_name", aVarA.f206380c);
            intent.putExtra("couttry_code", aVarA.f206379b);
        }
        oq4.l.x((MMFragmentActivity) activity, ".plugin.account.bind.ui.BindMContactUI", intent, 1, new y(this));
    }
}
