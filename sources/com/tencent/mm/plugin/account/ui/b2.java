package com.tencent.mm.plugin.account.ui;

import android.content.DialogInterface;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class b2 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ InviteMMFBFriendsUI f69424d;

    public b2(InviteMMFBFriendsUI inviteMMFBFriendsUI) {
        this.f69424d = inviteMMFBFriendsUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        InviteMMFBFriendsUI inviteMMFBFriendsUI = this.f69424d;
        Intent intent = new Intent(inviteMMFBFriendsUI.getContext(), (Class<?>) MMFBAuthUI.class);
        intent.putExtra("is_force_unbind", true);
        AppCompatActivity context = inviteMMFBFriendsUI.getContext();
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/InviteMMFBFriendsUI$10", "onClick", "(Landroid/content/DialogInterface;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/account/ui/InviteMMFBFriendsUI$10", "onClick", "(Landroid/content/DialogInterface;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        inviteMMFBFriendsUI.finish();
    }
}
