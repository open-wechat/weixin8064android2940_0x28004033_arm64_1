package qz0;

import android.content.DialogInterface;
import com.tencent.mm.plugin.account.bind.ui.BindMContactIntroUI;

/* loaded from: classes7.dex */
public class i0 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rz0.d1 f341044d;

    public i0(BindMContactIntroUI bindMContactIntroUI, rz0.d1 d1Var) {
        this.f341044d = d1Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        rg0.j1.d().d(this.f341044d);
    }
}
