package qz0;

import android.content.Intent;
import com.google.android.gms.common.Scopes;
import nt0.b2;

/* loaded from: classes7.dex */
public class d4 implements gr.f {

    /* renamed from: a */
    public final /* synthetic */ rz0.a f340991a;

    /* renamed from: b */
    public final /* synthetic */ h4 f340992b;

    public d4(h4 h4Var, rz0.a aVar) {
        this.f340992b = h4Var;
        this.f340991a = aVar;
    }

    @Override // gr.f
    public boolean a(String str, String str2, String str3, int i16, String str4) {
        Intent intent = new Intent();
        rz0.a aVar = this.f340991a;
        intent.putExtra("Contact_User", aVar.i());
        intent.putExtra("Contact_Nick", aVar.g());
        intent.putExtra("Contact_Scene", 13);
        intent.putExtra("sayhi_with_sns_perm_send_verify", true);
        intent.putExtra("sayhi_with_sns_perm_add_remark", true);
        intent.putExtra("sayhi_with_jump_to_profile", true);
        intent.putExtra("AntispamTicket", str3);
        intent.putExtra("sayhi_verify_add_errcode", i16);
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_set_default_chatonly, 2);
        oq4.l.n(this.f340992b.f196425e, Scopes.PROFILE, (com.tencent.mm.storage.d3.d4(aVar.i()) || iSa != 1) ? (com.tencent.mm.storage.d3.d4(aVar.i()) || iSa != 2 || b2.i() < ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_add_friends_without_choose_permission_threshold, 5000)) ? ".ui.SayHiWithSnsPermissionUI" : ".ui.SayHiWithSnsPermissionUI3" : ".ui.SayHiWithSnsPermissionUI2", intent, 1);
        return true;
    }
}
