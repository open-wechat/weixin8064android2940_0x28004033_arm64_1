package tz0;

import android.content.Intent;
import bv4.n0;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.storage.d3;
import gr.f;
import iw1.d0;
import iw1.e0;
import nt0.b2;
import oq4.l;

/* loaded from: classes7.dex */
public class b implements f {

    /* renamed from: a */
    public final /* synthetic */ c f368254a;

    public b(c cVar) {
        this.f368254a = cVar;
    }

    @Override // gr.f
    public boolean a(String str, String str2, String str3, int i16, String str4) {
        Intent intent = new Intent();
        c cVar = this.f368254a;
        intent.putExtra("Contact_User", cVar.f368255d.f368264g.f351052a.field_encryptUsername);
        intent.putExtra("Contact_Nick", cVar.f368255d.f368264g.f351052a.field_nickname);
        intent.putExtra("Contact_Scene", 17);
        intent.putExtra("sayhi_with_sns_perm_send_verify", true);
        intent.putExtra("sayhi_with_sns_perm_add_remark", true);
        intent.putExtra("sayhi_with_sns_perm_set_label", false);
        intent.putExtra("AntispamTicket", cVar.f368255d.f368264g.f351052a.field_ticket);
        intent.putExtra("sayhi_verify_add_errcode", i16);
        int iSa = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_set_default_chatonly, 2);
        l.j(cVar.f368256e.f368257a.getContext(), Scopes.PROFILE, (d3.d4(cVar.f368255d.f368264g.f351052a.field_encryptUsername) || iSa != 1) ? (d3.d4(cVar.f368255d.f368264g.f351052a.field_encryptUsername) || iSa != 2 || b2.i() < ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_add_friends_without_choose_permission_threshold, 5000)) ? ".ui.SayHiWithSnsPermissionUI" : ".ui.SayHiWithSnsPermissionUI3" : ".ui.SayHiWithSnsPermissionUI2", intent, null);
        return true;
    }
}
