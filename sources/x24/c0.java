package x24;

import android.content.DialogInterface;
import com.tencent.mm.R;
import com.tencent.mm.plugin.subapp.ui.pluginapp.InviteFriendsBy3rdUI;
import tw4.e1;

/* loaded from: classes10.dex */
public class c0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InviteFriendsBy3rdUI f419533d;

    public c0(InviteFriendsBy3rdUI inviteFriendsBy3rdUI) {
        this.f419533d = inviteFriendsBy3rdUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        InviteFriendsBy3rdUI inviteFriendsBy3rdUI = this.f419533d;
        inviteFriendsBy3rdUI.f162529h = e1.P(inviteFriendsBy3rdUI.getContext(), inviteFriendsBy3rdUI.getContext().getString(R.string.f46545yv), inviteFriendsBy3rdUI.getContext().getString(R.string.f49148k23), true, true, new b0(this));
        inviteFriendsBy3rdUI.f162534p.b(inviteFriendsBy3rdUI, inviteFriendsBy3rdUI.getContext());
    }
}
