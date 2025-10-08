package cr;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import com.tencent.mm.plugin.account.ui.MobileVerifyUI;
import com.tencent.mm.ui.MMFragmentActivity;

/* loaded from: classes.dex */
public class r implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f205443d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f205444e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ dr.f0 f205445f;

    public r(b0 b0Var, Activity activity, String str, dr.f0 f0Var) {
        this.f205443d = activity;
        this.f205444e = str;
        this.f205445f = f0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        Activity activity = this.f205443d;
        Intent intent = new Intent(activity, (Class<?>) MobileVerifyUI.class);
        intent.putExtra("bindmcontact_mobile", this.f205444e);
        intent.putExtra("mobile_verify_purpose", 5);
        oq4.l.x((MMFragmentActivity) activity, ".plugin.account.ui.MobileVerifyUI", intent, 1, new q(this));
    }
}
