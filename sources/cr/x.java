package cr;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import com.tencent.mm.plugin.account.ui.MobileVerifyUI;
import com.tencent.mm.ui.MMFragmentActivity;

/* loaded from: classes.dex */
public class x implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f205458d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f205459e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ dr.f0 f205460f;

    public x(b0 b0Var, Activity activity, String str, dr.f0 f0Var) {
        this.f205458d = activity;
        this.f205459e = str;
        this.f205460f = f0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        Activity activity = this.f205458d;
        Intent intent = new Intent(activity, (Class<?>) MobileVerifyUI.class);
        intent.putExtra("bindmcontact_mobile", this.f205459e);
        intent.putExtra("mobile_verify_purpose", 5);
        oq4.l.x((MMFragmentActivity) activity, ".plugin.account.ui.MobileVerifyUI", intent, 1, new w(this));
    }
}
