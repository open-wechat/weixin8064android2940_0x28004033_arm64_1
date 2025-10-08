package com.tencent.mm.ui.conversation;

import android.app.Activity;
import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.ui.conversation.OpenImKefuServiceConversationUI;

/* loaded from: classes7.dex */
public final class ea implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ OpenImKefuServiceConversationUI.OpenImKefuServiceConversationFmUI f194766d;

    public ea(OpenImKefuServiceConversationUI.OpenImKefuServiceConversationFmUI openImKefuServiceConversationFmUI) {
        this.f194766d = openImKefuServiceConversationFmUI;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        OpenImKefuServiceConversationUI.OpenImKefuServiceConversationFmUI openImKefuServiceConversationFmUI = this.f194766d;
        if (itemId == 1) {
            String str = openImKefuServiceConversationFmUI.f194483h;
            openImKefuServiceConversationFmUI.getClass();
            if (str == null || str.length() == 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenImKefuServiceConversationUI", "closeConversation talker invalid", null);
                return;
            }
            com.tencent.mm.ui.report.e0.a(3, str, openImKefuServiceConversationFmUI.f194484i);
            Activity context = openImKefuServiceConversationFmUI.getContext();
            Activity context2 = openImKefuServiceConversationFmUI.getContext();
            String string = context2 != null ? context2.getString(R.string.heo) : null;
            Activity context3 = openImKefuServiceConversationFmUI.getContext();
            String string2 = context3 != null ? context3.getString(R.string.hem) : null;
            Activity context4 = openImKefuServiceConversationFmUI.getContext();
            tw4.e1.A(context, string, "", string2, context4 != null ? context4.getString(R.string.sg) : null, new t9(str, openImKefuServiceConversationFmUI), null, R.color.ch);
            return;
        }
        if (itemId != 2) {
            return;
        }
        String str2 = openImKefuServiceConversationFmUI.f194483h;
        openImKefuServiceConversationFmUI.getClass();
        if (str2 == null || str2.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenImKefuServiceConversationUI", "deleteConversationAndMsg talker invalid", null);
            return;
        }
        com.tencent.mm.ui.report.e0.a(1, str2, openImKefuServiceConversationFmUI.f194484i);
        Activity context5 = openImKefuServiceConversationFmUI.getContext();
        Activity context6 = openImKefuServiceConversationFmUI.getContext();
        String string3 = context6 != null ? context6.getString(R.string.fc_) : null;
        Activity context7 = openImKefuServiceConversationFmUI.getContext();
        String string4 = context7 != null ? context7.getString(R.string.t0) : null;
        Activity context8 = openImKefuServiceConversationFmUI.getContext();
        tw4.e1.A(context5, string3, "", string4, context8 != null ? context8.getString(R.string.sg) : null, new v9(str2, openImKefuServiceConversationFmUI), null, R.color.ch);
    }
}
