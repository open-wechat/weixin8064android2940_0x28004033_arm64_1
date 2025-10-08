package x24;

import android.content.DialogInterface;
import com.tencent.mm.plugin.subapp.ui.pluginapp.InviteFriendsBy3rdUI;
import dv0.l0;
import nt0.n8;

/* loaded from: classes10.dex */
public class e0 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0 f419537d;

    public e0(InviteFriendsBy3rdUI inviteFriendsBy3rdUI, l0 l0Var) {
        this.f419537d = l0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        n8.e().d(this.f419537d);
    }
}
