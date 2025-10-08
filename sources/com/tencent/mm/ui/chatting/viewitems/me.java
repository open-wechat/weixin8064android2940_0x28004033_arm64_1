package com.tencent.mm.ui.chatting.viewitems;

import android.content.Intent;
import android.view.View;
import com.google.android.gms.common.Scopes;

/* loaded from: classes.dex */
public class me extends p53.a {

    /* renamed from: e */
    public final /* synthetic */ nx4.c f191788e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public me(ge geVar, int i16, xp4.l3 l3Var, nx4.c cVar) {
        super(i16, l3Var);
        this.f191788e = cVar;
    }

    @Override // p53.a
    public void a(View view) {
        if (getTag() == null || !(getTag() instanceof String)) {
            return;
        }
        String str = (String) getTag();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgPat", "click %s", str);
        Intent intentPutExtra = new Intent().putExtra("Contact_User", str);
        nx4.c cVar = this.f191788e;
        intentPutExtra.putExtra("Contact_ChatRoomId", cVar.v());
        intentPutExtra.putExtra("CONTACT_INFO_UI_SOURCE", 21);
        intentPutExtra.putExtra("Contact_Scene", 14);
        oq4.l.j(cVar.g(), Scopes.PROFILE, ".ui.ContactInfoUI", intentPutExtra, null);
    }
}
