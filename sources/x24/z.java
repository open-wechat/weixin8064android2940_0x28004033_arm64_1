package x24;

import android.content.DialogInterface;
import android.content.Intent;
import com.tencent.mm.plugin.subapp.ui.pluginapp.InviteFriendsBy3rdUI;

/* loaded from: classes10.dex */
public class z implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InviteFriendsBy3rdUI f419578d;

    public z(InviteFriendsBy3rdUI inviteFriendsBy3rdUI) {
        this.f419578d = inviteFriendsBy3rdUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        oq4.l.j(this.f419578d.getContext(), "account", ".ui.FacebookAuthUI", new Intent(), null);
    }
}
