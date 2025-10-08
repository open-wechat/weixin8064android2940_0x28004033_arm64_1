package com.tencent.mm.plugin.account.ui;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.MenuItem;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.R;
import com.tencent.youtu.sdkkitframework.common.StateEvent;

/* loaded from: classes8.dex */
public class n2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ InviteMMFBFriendsUI f69710d;

    public n2(InviteMMFBFriendsUI inviteMMFBFriendsUI) {
        this.f69710d = inviteMMFBFriendsUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        com.tencent.mm.ui.mmfb.sdk.l lVar = new com.tencent.mm.ui.mmfb.sdk.l();
        Bundle bundle = new Bundle();
        InviteMMFBFriendsUI inviteMMFBFriendsUI = this.f69710d;
        bundle.putString(StateEvent.Name.MESSAGE, inviteMMFBFriendsUI.getString(R.string.c8j));
        long[] jArrT = inviteMMFBFriendsUI.f69042f.t();
        String string = Long.toString(jArrT[0]);
        for (int i16 = 1; i16 < jArrT.length; i16++) {
            string = (string + ",") + Long.toString(jArrT[i16]);
        }
        bundle.putString("to", string);
        m2 m2Var = new m2(this, jArrT);
        String str = com.tencent.mm.ui.mmfb.sdk.l.f196069m + "apprequests";
        bundle.putString("display", "touch");
        bundle.putString("redirect_uri", "fbconnect://success");
        bundle.putString(ConstantsKinda.INTENT_LITEAPP_APPID, "290293790992170");
        if (lVar.d()) {
            bundle.putString("access_token", lVar.f196073a);
        }
        String str2 = str + "?" + com.tencent.mm.ui.mmfb.sdk.o.b(bundle);
        if (inviteMMFBFriendsUI.checkCallingOrSelfPermission("android.permission.INTERNET") != 0) {
            AlertDialog.Builder builder = new AlertDialog.Builder(inviteMMFBFriendsUI);
            builder.setTitle("Error");
            builder.setMessage("Application requires permission to access the Internet");
            builder.create().show();
        } else {
            new com.tencent.mm.ui.mmfb.sdk.s(inviteMMFBFriendsUI, str2, m2Var).show();
        }
        return true;
    }
}
