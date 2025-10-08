package com.tencent.mm.plugin.profile;

import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.profile.ui.SayHiWithSnsPermissionUI;
import com.tencent.mm.plugin.profile.ui.SayHiWithSnsPermissionUI3;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;
import nt0.b2;

/* loaded from: classes7.dex */
public class x implements gr.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f145513a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MMActivity f145514b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d3 f145515c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f145516d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f145517e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f145518f;

    public x(l lVar, int i16, MMActivity mMActivity, d3 d3Var, String str, String str2, long j16) {
        this.f145513a = i16;
        this.f145514b = mMActivity;
        this.f145515c = d3Var;
        this.f145516d = str;
        this.f145517e = str2;
        this.f145518f = j16;
    }

    @Override // gr.f
    public boolean a(String str, String str2, String str3, int i16, String str4) {
        boolean zX = b2.X();
        int i17 = this.f145513a;
        MMActivity mMActivity = this.f145514b;
        if (zX && ((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode() && i17 != 14 && i17 != 30) {
            ((l44.a0) bv4.n0.c(l44.a0.class)).n9(mMActivity, mMActivity.getString(R.string.jtx));
            return true;
        }
        String stringExtra = mMActivity.getIntent().getStringExtra("room_name");
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_add_friends_without_choose_permission_threshold, 5000);
        d3 d3Var = this.f145515c;
        Intent intent = new Intent(mMActivity, (Class<?>) ((d3.d4(d3Var.h1()) || b2.i() < iSa) ? SayHiWithSnsPermissionUI.class : SayHiWithSnsPermissionUI3.class));
        intent.putExtra("Contact_User", d3Var.h1());
        intent.putExtra("Contact_Nick", d3Var.S0());
        intent.putExtra("Contact_RemarkName", d3Var.F0());
        if (i17 == 14 || i17 == 8) {
            intent.putExtra("Contact_RoomNickname", mMActivity.getIntent().getStringExtra("Contact_RoomNickname"));
        } else if (i17 == 17) {
            intent.putExtra("key_msg_id", mMActivity.getIntent().getLongExtra("key_msg_id", 0L));
        }
        intent.putExtra("Contact_Scene", i17);
        intent.putExtra("room_name", stringExtra);
        intent.putExtra("source_from_user_name", this.f145516d);
        intent.putExtra("source_from_nick_name", this.f145517e);
        intent.putExtra("sayhi_with_sns_perm_send_verify", true);
        intent.putExtra("sayhi_with_sns_perm_add_remark", true);
        intent.putExtra("sayhi_with_sns_perm_set_label", false);
        intent.putExtra("AntispamTicket", str3);
        intent.putExtra("sayhi_verify_add_errcode", i16);
        intent.putExtra("key_msg_id", this.f145518f);
        intent.putExtra("key_msg_talker", mMActivity.getIntent().getStringExtra("key_msg_talker"));
        MMActivity mMActivity2 = this.f145514b;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(mMActivity2, arrayList.toArray(), "com/tencent/mm/plugin/profile/NewContactWidgetNormal$19", "onNeedSentVerify", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        mMActivity2.startActivity((Intent) arrayList.get(0));
        ie0.a.f(mMActivity2, "com/tencent/mm/plugin/profile/NewContactWidgetNormal$19", "onNeedSentVerify", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        return true;
    }
}
