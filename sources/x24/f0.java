package x24;

import android.content.DialogInterface;
import com.tencent.mm.plugin.subapp.ui.pluginapp.InviteFriendsBy3rdUI;
import dv0.q0;
import nt0.n8;

/* loaded from: classes10.dex */
public class f0 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q0 f419539d;

    public f0(InviteFriendsBy3rdUI inviteFriendsBy3rdUI, q0 q0Var) {
        this.f419539d = q0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        n8.e().d(this.f419539d);
    }
}
