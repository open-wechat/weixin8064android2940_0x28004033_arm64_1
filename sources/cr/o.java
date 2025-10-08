package cr;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import com.tencent.mm.ui.MMFragmentActivity;

/* loaded from: classes.dex */
public class o implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f205435d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Intent f205436e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ dr.f0 f205437f;

    public o(b0 b0Var, Activity activity, Intent intent, dr.f0 f0Var) {
        this.f205435d = activity;
        this.f205436e = intent;
        this.f205437f = f0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        oq4.l.x((MMFragmentActivity) this.f205435d, ".plugin.account.bind.ui.BindMContactUI", this.f205436e, 1, new n(this));
    }
}
