package cr;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import com.tencent.mm.ui.MMFragmentActivity;

/* loaded from: classes.dex */
public class u implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f205450d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Intent f205451e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ dr.f0 f205452f;

    public u(b0 b0Var, Activity activity, Intent intent, dr.f0 f0Var) {
        this.f205450d = activity;
        this.f205451e = intent;
        this.f205452f = f0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        oq4.l.x((MMFragmentActivity) this.f205450d, ".plugin.account.bind.ui.BindMContactUI", this.f205451e, 1, new t(this));
    }
}
