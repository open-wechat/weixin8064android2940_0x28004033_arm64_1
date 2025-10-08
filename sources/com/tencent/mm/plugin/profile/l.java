package com.tencent.mm.plugin.profile;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.google.android.gms.common.Scopes;
import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.RecoverAccountFriendEvent;
import com.tencent.mm.feature.chatbot.IChatBotAgreement$AgreementInfo;
import com.tencent.mm.plugin.finder.service.m4;
import com.tencent.mm.plugin.profile.logic.OpenIMPreference;
import com.tencent.mm.plugin.profile.ui.FriendProfilePreference;
import com.tencent.mm.plugin.profile.ui.MultiButtonPreference;
import com.tencent.mm.plugin.profile.ui.NormalProfileHeaderPreference;
import com.tencent.mm.plugin.profile.ui.SayHiWithSnsPermissionUI;
import com.tencent.mm.plugin.profile.ui.SayHiWithSnsPermissionUI3;
import com.tencent.mm.plugin.sns.model.d6;
import com.tencent.mm.plugin.sns.model.f6;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.ui.preference.FinderPreference;
import com.tencent.mm.pluginsdk.ui.preference.FinderRecentLikePreference;
import com.tencent.mm.pluginsdk.ui.preference.SnsPreference;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.repairer.config.friend.RepairerConfigTestJumpSayHi3;
import com.tencent.mm.repairer.config.profile.RepairerConfigForceGetContact;
import com.tencent.mm.repairer.config.profile.RepairerConfigSendCardFromCard;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.i9;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.u2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.e2;
import com.tencent.mm.storage.f2;
import com.tencent.mm.storage.h7;
import com.tencent.mm.storage.h8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.o3;
import com.tencent.mm.storage.q6;
import com.tencent.mm.storage.v9;
import com.tencent.mm.storage.x9;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.base.preference.ButtonPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.TextPreference;
import com.tencent.mm.ui.chatting.j3;
import dl.kq;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import nt0.b2;
import nt0.kc;
import nt0.n8;
import nt0.s1;
import nt0.w6;
import nt0.x7;
import nt0.y7;
import pp2.f5;
import rz0.y1;
import vr.v1;
import vr.z1;
import wq4.mj6;
import wq4.pj6;
import wq4.s11;

/* loaded from: classes7.dex */
public class l implements vo4.b, cw3.i0 {
    public static boolean B;

    /* renamed from: d */
    public final MMActivity f144801d;

    /* renamed from: e */
    public d3 f144802e;

    /* renamed from: f */
    public com.tencent.mm.ui.base.preference.r f144803f;

    /* renamed from: g */
    public int f144804g;

    /* renamed from: p */
    public e2 f144810p;

    /* renamed from: q */
    public String f144811q;

    /* renamed from: r */
    public tf3.a0 f144812r;

    /* renamed from: s */
    public boolean f144813s;

    /* renamed from: v */
    public MultiButtonPreference f144816v;

    /* renamed from: h */
    public boolean f144805h = false;

    /* renamed from: i */
    public boolean f144806i = false;

    /* renamed from: m */
    public boolean f144807m = false;

    /* renamed from: n */
    public boolean f144808n = false;

    /* renamed from: o */
    public boolean f144809o = false;

    /* renamed from: t */
    public final List f144814t = new LinkedList();

    /* renamed from: u */
    public boolean f144815u = false;

    /* renamed from: w */
    public final Map f144817w = new HashMap();

    /* renamed from: x */
    public String f144818x = null;

    /* renamed from: y */
    public final IListener f144819y = new NewContactWidgetNormal$25(this, com.tencent.mm.app.b0.f50648d);

    /* renamed from: z */
    public boolean f144820z = false;
    public long A = 0;

    public l(MMActivity mMActivity) {
        this.f144801d = mMActivity;
    }

    public static void d(l lVar, d3 d3Var, int i16, String str) {
        rz0.a aVarG;
        int length;
        lVar.getClass();
        if (x8.K0(str)) {
            m2.s("MicroMsg.NewContactWidgetNormal", "addContact respUsername is empty", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(931, 21);
        }
        if (((int) d3Var.f61774x2) == 0) {
            if (!x8.K0(str)) {
                d3Var.c2(str);
            }
            ((o3) n8.b().r()).i0(d3Var);
            ((o3) n8.b().r()).m(d3Var.h1());
        } else if (x8.D0(d3Var.h1(), d3Var.Q0()) && !x8.K0(str)) {
            Object[] objArr = new Object[3];
            objArr[0] = str;
            String strH1 = d3Var.h1();
            if (strH1 == null) {
                strH1 = "";
            }
            objArr[1] = strH1;
            String strQ0 = d3Var.Q0();
            objArr[2] = strQ0 != null ? strQ0 : "";
            m2.j("MicroMsg.NewContactWidgetNormal", "addContact respUsername:%s, username:%s, encryptUsername:%s", objArr);
            d3Var.c2(str);
        }
        if (((int) d3Var.f61774x2) <= 0) {
            m2.e("MicroMsg.NewContactWidgetNormal", "addContact : insert contact failed", null);
            return;
        }
        if (!d3Var.u2() && i16 == 15 && (aVarG = nz0.k.aa().g(d3Var.h1())) != null && !x8.K0(d3Var.f248423x1)) {
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            String strH12 = d3Var.h1();
            Integer numValueOf = Integer.valueOf(!x8.K0(aVarG.e()) ? 1 : 0);
            String[] strArrB = com.tencent.mm.contact.a.b(d3Var);
            if (strArrB == null) {
                length = 0;
            } else {
                length = 5;
                if (strArrB.length < 5) {
                    length = strArrB.length;
                }
            }
            g0Var.c(12040, strH12, 3, numValueOf, Integer.valueOf(length));
        }
        b2.k0(d3Var);
        ((com.tencent.mm.ui.base.preference.h0) lVar.f144803f).notifyDataSetChanged();
        y1.c(d3Var.Q0(), 0);
        RecoverAccountFriendEvent recoverAccountFriendEvent = new RecoverAccountFriendEvent();
        String strQ02 = d3Var.Q0();
        kq kqVar = recoverAccountFriendEvent.f52015g;
        kqVar.f213432a = strQ02;
        kqVar.f213433b = 1;
        recoverAccountFriendEvent.e();
    }

    public final void A(com.tencent.mm.ui.base.preference.r rVar) {
        if (this.f144816v == null || rVar == null) {
            return;
        }
        com.tencent.mm.ui.base.preference.h0 h0Var = (com.tencent.mm.ui.base.preference.h0) rVar;
        if (h0Var.q("contact_profile_multi_button")) {
            return;
        }
        h0Var.m("line3", true);
    }

    public final void B(com.tencent.mm.ui.base.preference.r rVar, d3 d3Var) throws Resources.NotFoundException {
        if (this.f144815u) {
            com.tencent.mm.ui.base.preference.h0 h0Var = (com.tencent.mm.ui.base.preference.h0) rVar;
            TextPreference textPreference = (TextPreference) h0Var.h("contact_profile_wechat_info");
            MMActivity mMActivity = this.f144801d;
            String string = mMActivity.getResources().getString(R.string.g8p);
            StringBuilder sb6 = new StringBuilder();
            Resources resources = mMActivity.getResources();
            Object[] objArr = new Object[1];
            objArr[0] = mMActivity.getString(!((d3Var.f248428z1 & 2) > 0) ? R.string.ba3 : R.string.ba4);
            sb6.append(resources.getString(R.string.bj6, objArr));
            sb6.append("  ");
            sb6.append(string);
            String string2 = sb6.toString();
            ArrayList arrayList = new ArrayList();
            arrayList.add(string);
            textPreference.P = new s0(this, textPreference, string2, arrayList);
            if (!h0Var.q("contact_profile_hint")) {
                h0Var.m("line2", true);
                h0Var.m("line4", true);
            }
            A(h0Var);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void C(com.tencent.mm.ui.base.preference.r r9, com.tencent.mm.storage.d3 r10) {
        /*
            Method dump skipped, instructions count: 254
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.profile.l.C(com.tencent.mm.ui.base.preference.r, com.tencent.mm.storage.d3):void");
    }

    public final void D(d3 d3Var, h8 h8Var) {
        m2.j("MicroMsg.NewContactWidgetNormal", "verifyUser user:%s", d3Var.h1());
        v9 v9VarG0 = ((x9) n8.b().C()).G0(d3Var.h1());
        Intent intent = new Intent();
        intent.putExtra("Contact_User", d3Var.h1());
        intent.putExtra("Contact_Nick", d3Var.S0());
        if (v9VarG0 != null) {
            intent.putExtra("Contact_RemarkName", v9VarG0.field_conRemark);
        }
        if (!x8.K0(h8Var.f183460z)) {
            e2 e2VarG0 = ((f2) n8.b().m()).G0(h8Var.f183460z);
            if (e2VarG0 != null) {
                intent.putExtra("Contact_RoomNickname", e2VarG0.I0(h8Var.f183435a));
                intent.putExtra("room_name", h8Var.f183460z);
            }
        }
        intent.putExtra("Contact_Scene", h8Var.f183442h);
        intent.putExtra("Verify_ticket", h8Var.f183454t);
        intent.putExtra("sayhi_with_sns_perm_send_verify", false);
        intent.putExtra("sayhi_with_sns_perm_add_remark", true);
        intent.putExtra("sayhi_with_sns_perm_set_label", true);
        intent.putExtra("sayhi_with_jump_to_profile", true);
        intent.putExtra("CONTACT_INFO_UI_SOURCE", 7);
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_set_default_chatonly, 2);
        String str = (d3.d4(d3Var.h1()) || iSa != 1) ? (d3.d4(d3Var.h1()) || iSa != 2 || b2.i() < ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_add_friends_without_choose_permission_threshold, 5000)) ? ".ui.SayHiWithSnsPermissionUI" : ".ui.SayHiWithSnsPermissionUI3" : ".ui.SayHiWithSnsPermissionUI2";
        boolean zD4 = d3.d4(d3Var.h1());
        MMActivity mMActivity = this.f144801d;
        if ((zD4 || d3.e4(d3Var.h1())) && !i9.ContactNewFriendWeWeCom.k(mMActivity, null)) {
            return;
        }
        oq4.l.j(mMActivity, Scopes.PROFILE, str, intent, null);
    }

    public final void E(String str, d3 d3Var) {
        if (x8.K0(str)) {
            m2.s("MicroMsg.NewContactWidgetNormal", "view stranger remark, username is null", null);
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("Contact_Scene", this.f144804g);
        intent.putExtra("Contact_mode_name_type", 0);
        intent.putExtra("Contact_ModStrangerRemark", true);
        intent.putExtra("Contact_User", d3Var.h1());
        intent.putExtra("Contact_Nick", d3Var.S0());
        intent.putExtra("Contact_RemarkName", d3Var.F0());
        MMActivity mMActivity = this.f144801d;
        intent.putExtra("Contact_RoomNickname", mMActivity.getIntent().getStringExtra("Contact_RoomNickname"));
        int intExtra = mMActivity.getIntent().getIntExtra("key_label_click_source", 0);
        if (intExtra != 0) {
            intent.putExtra("CONTACT_INFO_UI_SOURCE", intExtra);
        }
        ((ur.d) ((v1) bv4.n0.c(v1.class))).f375172d.v(intent, mMActivity);
    }

    @Override // cw3.i0
    public void Q2(String str, boolean z16, int i16, cw3.z zVar) {
    }

    /* JADX WARN: Removed duplicated region for block: B:1000:0x0cae  */
    /* JADX WARN: Removed duplicated region for block: B:1003:0x0cd3  */
    /* JADX WARN: Removed duplicated region for block: B:1004:0x0cdc  */
    /* JADX WARN: Removed duplicated region for block: B:1010:0x0ced  */
    /* JADX WARN: Removed duplicated region for block: B:1013:0x0cf7  */
    /* JADX WARN: Removed duplicated region for block: B:1014:0x0d14  */
    /* JADX WARN: Removed duplicated region for block: B:1024:0x0b16 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:580:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:599:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:619:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:662:0x0406  */
    /* JADX WARN: Removed duplicated region for block: B:671:0x045b  */
    /* JADX WARN: Removed duplicated region for block: B:715:0x05de  */
    /* JADX WARN: Removed duplicated region for block: B:717:0x05e1  */
    /* JADX WARN: Removed duplicated region for block: B:718:0x05e6  */
    /* JADX WARN: Removed duplicated region for block: B:761:0x0715  */
    /* JADX WARN: Removed duplicated region for block: B:783:0x078a A[PHI: r0
  0x078a: PHI (r0v89 boolean) = (r0v87 boolean), (r0v128 boolean) binds: [B:782:0x0788, B:776:0x0777] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:784:0x078d A[PHI: r0
  0x078d: PHI (r0v125 boolean) = (r0v87 boolean), (r0v128 boolean) binds: [B:782:0x0788, B:776:0x0777] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:788:0x0795  */
    /* JADX WARN: Removed duplicated region for block: B:789:0x07a6  */
    /* JADX WARN: Removed duplicated region for block: B:800:0x07e5  */
    /* JADX WARN: Removed duplicated region for block: B:815:0x0864  */
    /* JADX WARN: Removed duplicated region for block: B:816:0x0866  */
    /* JADX WARN: Removed duplicated region for block: B:818:0x0869  */
    /* JADX WARN: Removed duplicated region for block: B:819:0x087b  */
    /* JADX WARN: Removed duplicated region for block: B:822:0x088e  */
    /* JADX WARN: Removed duplicated region for block: B:825:0x089c  */
    /* JADX WARN: Removed duplicated region for block: B:826:0x08a8  */
    /* JADX WARN: Removed duplicated region for block: B:863:0x09a0  */
    /* JADX WARN: Removed duplicated region for block: B:864:0x09a2  */
    /* JADX WARN: Removed duplicated region for block: B:868:0x09ab  */
    /* JADX WARN: Removed duplicated region for block: B:882:0x0a09  */
    /* JADX WARN: Removed duplicated region for block: B:890:0x0a2a  */
    /* JADX WARN: Removed duplicated region for block: B:894:0x0a48  */
    /* JADX WARN: Removed duplicated region for block: B:897:0x0a58  */
    /* JADX WARN: Removed duplicated region for block: B:898:0x0a5d  */
    /* JADX WARN: Removed duplicated region for block: B:901:0x0a71  */
    /* JADX WARN: Removed duplicated region for block: B:902:0x0a85  */
    /* JADX WARN: Removed duplicated region for block: B:919:0x0acc  */
    /* JADX WARN: Removed duplicated region for block: B:926:0x0b03  */
    /* JADX WARN: Removed duplicated region for block: B:943:0x0b44  */
    /* JADX WARN: Removed duplicated region for block: B:954:0x0b80  */
    /* JADX WARN: Removed duplicated region for block: B:956:0x0b8a  */
    /* JADX WARN: Removed duplicated region for block: B:957:0x0b8f  */
    /* JADX WARN: Removed duplicated region for block: B:980:0x0bf3  */
    /* JADX WARN: Removed duplicated region for block: B:992:0x0c29  */
    /* JADX WARN: Removed duplicated region for block: B:995:0x0c39  */
    /* JADX WARN: Removed duplicated region for block: B:996:0x0c52  */
    /* JADX WARN: Removed duplicated region for block: B:999:0x0c63  */
    @Override // vo4.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean R(com.tencent.mm.ui.base.preference.r r35, com.tencent.mm.storage.d3 r36, boolean r37, int r38) throws org.json.JSONException, android.content.res.Resources.NotFoundException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 3353
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.profile.l.R(com.tencent.mm.ui.base.preference.r, com.tencent.mm.storage.d3, boolean, int):boolean");
    }

    @Override // cw3.i0
    public void W5(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
    }

    @Override // cw3.i0
    public void X3(String str, String str2, boolean z16, int i16, cw3.z zVar, boolean z17) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(Context context, d3 d3Var) {
        Class cls;
        int i16;
        if (b2.X() && ((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode() && (i16 = this.f144804g) != 14 && i16 != 30) {
            ((l44.a0) bv4.n0.c(l44.a0.class)).n9(context, context.getString(R.string.jtx));
            return;
        }
        MMActivity mMActivity = (MMActivity) context;
        mMActivity.getIntent().removeExtra("Accept_NewFriend_FromOutside");
        cls = SayHiWithSnsPermissionUI3.class;
        Intent intent = new Intent(context, (Class<?>) (v55.c1.f378898a.g(new RepairerConfigTestJumpSayHi3()) == 1 ? SayHiWithSnsPermissionUI3.class : (d3.d4(d3Var.h1()) || b2.i() < ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_add_friends_without_choose_permission_threshold, 5000)) ? SayHiWithSnsPermissionUI.class : cls));
        intent.putExtra("Contact_User", d3Var.h1());
        intent.putExtra("room_name", this.f144811q);
        intent.putExtra("Contact_Nick", d3Var.S0());
        intent.putExtra("Contact_RemarkName", d3Var.F0());
        int i17 = this.f144804g;
        if (i17 == 14 || i17 == 8) {
            intent.putExtra("Contact_RoomNickname", mMActivity.getIntent().getStringExtra("Contact_RoomNickname"));
        }
        intent.putExtra("Contact_Scene", this.f144804g);
        String stringExtra = ((Activity) context).getIntent().getStringExtra("Verify_ticket");
        if (stringExtra == null) {
            stringExtra = "";
        }
        intent.putExtra("Verify_ticket", stringExtra);
        intent.putExtra("sayhi_with_sns_perm_send_verify", false);
        intent.putExtra("sayhi_with_sns_perm_add_remark", true);
        intent.putExtra("sayhi_with_sns_perm_set_label", true);
        intent.putExtra("sayhi_with_sns_permission", d3Var.A2());
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/profile/NewContactWidgetNormal", "acceptContact", "(Landroid/content/Context;Lcom/tencent/mm/storage/Contact;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/profile/NewContactWidgetNormal", "acceptContact", "(Landroid/content/Context;Lcom/tencent/mm/storage/Contact;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:467:0x0534  */
    @Override // vo4.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean b(java.lang.String r30) {
        /*
            Method dump skipped, instructions count: 3270
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.profile.l.b(java.lang.String):boolean");
    }

    public final void e(d3 d3Var) {
        if (v55.c1.f378898a.g(new RepairerConfigForceGetContact()) == 1) {
            List list = this.f144814t;
            if (((LinkedList) list).contains(d3Var.h1())) {
                return;
            }
            ((LinkedList) list).add(d3Var.h1());
            ((w6) x7.a()).a(d3Var.h1(), this.f144811q, new r0(this));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:287:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void f(com.tencent.mm.ui.MMActivity r25, com.tencent.mm.storage.d3 r26, int r27, boolean r28, java.lang.String r29) {
        /*
            Method dump skipped, instructions count: 1060
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.profile.l.f(com.tencent.mm.ui.MMActivity, com.tencent.mm.storage.d3, int, boolean, java.lang.String):void");
    }

    public void g(final MMActivity mMActivity, final d3 d3Var, final int i16, final boolean z16, final String str) {
        m2.j("MicroMsg.NewContactWidgetNormal", "dealAddContactPreCheck() called with: context = [" + mMActivity + "], user = [" + d3Var + "], addContactScene = [" + i16 + "], hasCheckNeedConfirm = [" + z16 + "]", null);
        ((fr.a) ((gr.k) bv4.n0.c(gr.k.class))).da(mMActivity, new gr.j() { // from class: com.tencent.mm.plugin.profile.l$$d
            @Override // gr.j
            public final void a(boolean z17) {
                l lVar = this.f144826a;
                MMActivity mMActivity2 = mMActivity;
                d3 d3Var2 = d3Var;
                int i17 = i16;
                boolean z18 = z16;
                String str2 = str;
                if (!z17) {
                    lVar.f(mMActivity2, d3Var2, i17, z18, str2);
                    return;
                }
                lVar.getClass();
                ((fr.a) ((gr.k) bv4.n0.c(gr.k.class))).fa(mMActivity2, 3, d3Var2.h1(), new v(lVar, mMActivity2, d3Var2, i17, z18, str2));
            }
        });
        if (m()) {
            MMActivity mMActivity2 = this.f144801d;
            int intExtra = mMActivity2.getIntent().getIntExtra("CONTACT_INFO_UI_SOURCE", 0) == 2 ? mMActivity2.getIntent().getIntExtra("chat_from_scene", 0) : 0;
            HashMap map = new HashMap();
            map.put("chat_name", this.f144802e.h1());
            map.put("enter_type", Integer.valueOf(bw.f0.a(intExtra)));
            map.put("view_id", "yuanbao_addrbook_add");
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).lc("view_clk", map, 34004);
        }
    }

    public void h(long j16, Context context) {
        ((rd5.t0) rd5.t0.f344539d).g(new k0(this, context, j16));
    }

    public final void i(final d3 d3Var, final String str, final xp4.a aVar, final LinkedList linkedList) {
        String str2;
        d3 d3VarN = ((o3) n8.b().r()).n(d3Var.h1(), true);
        String str3 = "";
        if (d3VarN != null && (str2 = d3VarN.f248426y1) != null) {
            str3 = str2;
        }
        m2.j("MicroMsg.NewContactWidgetNormal", "handleContactWithTicket dkverify footer add:%s chat:%s ticket:%s", d3Var.h1(), str, str3);
        if (!TextUtils.isEmpty(str3)) {
            aVar.m(str3);
            aVar.a(d3Var.h1(), str, linkedList);
        } else {
            ((w6) x7.a()).d(d3Var.h1());
            ((LinkedList) this.f144814t).add(d3Var.h1());
            ((w6) x7.a()).a(d3Var.h1(), str, new y7() { // from class: com.tencent.mm.plugin.profile.l$$f
                @Override // nt0.y7
                public final void a(String str4, boolean z16) {
                    String str5;
                    m2.j("MicroMsg.NewContactWidgetNormal", "handleContactWithTicket getContactCallBack() called with: username =%s, succ =%s", str4, Boolean.valueOf(z16));
                    h7 h7VarR = n8.b().r();
                    d3 d3Var2 = d3Var;
                    d3 d3VarN2 = ((o3) h7VarR).n(d3Var2.h1(), true);
                    if (d3VarN2 == null || (str5 = d3VarN2.f248426y1) == null) {
                        str5 = "";
                    }
                    String str6 = str;
                    m2.j("MicroMsg.NewContactWidgetNormal", "handleContactWithTicket userName:%s roomId:%s ticket:%s", str4, str6, str5);
                    xp4.a aVar2 = aVar;
                    aVar2.m(str5);
                    aVar2.a(d3Var2.h1(), str6, linkedList);
                }
            });
        }
    }

    public final void j() {
        boolean z16;
        int i16;
        MMActivity ui6 = this.f144801d;
        FrameLayout frameLayout = (FrameLayout) ui6.findViewById(R.id.l2v);
        if (frameLayout == null) {
            m2.e("MicroMsg.NewContactWidgetNormal", "[-] bottomContainer was not found, there must be some issues.", null);
            return;
        }
        bw.g gVar = (bw.g) ((bw.f1) bv4.n0.c(bw.f1.class));
        List listAa = gVar.aa(this.f144802e.h1());
        if (listAa.isEmpty()) {
            m2.e("MicroMsg.NewContactWidgetNormal", "[-] no service agreements found, hide bottom container.", null);
            frameLayout.removeAllViews();
            frameLayout.setVisibility(8);
            return;
        }
        frameLayout.removeAllViews();
        String chatBotUsername = this.f144802e.h1();
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(chatBotUsername, "chatBotUsername");
        if (listAa.isEmpty()) {
            m2.s("MicroMsg.ChatBotAgreementService", "[!] agreements is empty, skip attaching.", null);
            z16 = false;
        } else {
            View viewInflate = ui6.getLayoutInflater().inflate(R.layout.dyt, (ViewGroup) frameLayout, false);
            kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewGroup viewGroup = (ViewGroup) viewInflate;
            TextView textView = (TextView) viewGroup.findViewById(R.id.u35);
            textView.setMovementMethod(new fw.d());
            textView.setHighlightColor(0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            int i17 = 0;
            int i18 = 0;
            for (Object obj : listAa) {
                int i19 = i17 + 1;
                if (i17 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                IChatBotAgreement$AgreementInfo iChatBotAgreement$AgreementInfo = (IChatBotAgreement$AgreementInfo) obj;
                if (i17 > 0) {
                    spannableStringBuilder.append((CharSequence) APLogFileUtil.SEPARATOR_LOG);
                    i16 = i18 + 3;
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(ui6.getColor(R.color.agn)), i18, i16, 33);
                } else {
                    i16 = i18;
                }
                gw.m mVar = new gw.m(ui6, R.drawable.d35, 2, (iChatBotAgreement$AgreementInfo.f62172h || iChatBotAgreement$AgreementInfo.f62173i) ? false : true);
                int i26 = i16;
                SpannableStringBuilder spannableStringBuilder2 = spannableStringBuilder;
                gw.f fVar = new gw.f(ui6.getColor(R.color.a5), ui6.getColor(R.color.BW_0_Alpha_0_1), false, new bw.c(iChatBotAgreement$AgreementInfo, mVar, gVar, chatBotUsername, ui6));
                String str = "\u300a" + iChatBotAgreement$AgreementInfo.f62169e + '\u300b';
                spannableStringBuilder2.append((CharSequence) str);
                spannableStringBuilder2.setSpan(fVar, i26, str.length() + i26, 33);
                int length = i26 + str.length();
                spannableStringBuilder2.append((CharSequence) " ");
                i18 = length + 1;
                spannableStringBuilder2.setSpan(mVar, length, i18, 33);
                spannableStringBuilder = spannableStringBuilder2;
                i17 = i19;
                frameLayout = frameLayout;
            }
            textView.setText(spannableStringBuilder);
            frameLayout = frameLayout;
            frameLayout.addView(viewGroup);
            z16 = true;
        }
        if (z16) {
            frameLayout.setVisibility(0);
        } else {
            frameLayout.setVisibility(8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void k(com.tencent.mm.ui.base.preference.r r17, com.tencent.mm.plugin.profile.ui.NormalProfileHeaderPreference r18, com.tencent.mm.ui.base.preference.ButtonPreference r19, com.tencent.mm.ui.base.preference.ButtonPreference r20) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 567
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.profile.l.k(com.tencent.mm.ui.base.preference.r, com.tencent.mm.plugin.profile.ui.NormalProfileHeaderPreference, com.tencent.mm.ui.base.preference.ButtonPreference, com.tencent.mm.ui.base.preference.ButtonPreference):void");
    }

    public final void l(com.tencent.mm.ui.base.preference.r rVar, d3 d3Var) throws Resources.NotFoundException {
        String str;
        com.tencent.mm.ui.base.preference.h0 h0Var = (com.tencent.mm.ui.base.preference.h0) rVar;
        h0Var.m("contact_info_invite_source", true);
        e2 e2Var = this.f144810p;
        MMActivity mMActivity = this.f144801d;
        boolean booleanExtra = e2Var == null ? mMActivity.getIntent().getBooleanExtra("Is_RoomOwner", false) : e2Var.S0();
        if (this.f144804g != 14 || !booleanExtra || this.f144810p == null || d3Var.h1().equals(this.f144810p.field_roomowner)) {
            Object[] objArr = new Object[3];
            objArr[0] = Integer.valueOf(this.f144804g);
            objArr[1] = Boolean.valueOf(booleanExtra);
            objArr[2] = Boolean.valueOf(this.f144810p == null);
            m2.j("MicroMsg.NewContactWidgetNormal", "[initInviteSource] addContactScene:%s isOwner:%s null == member:%s", objArr);
            h0Var.m("contact_info_invite_source", true);
            return;
        }
        String stringExtra = mMActivity.getIntent().getStringExtra("inviteer");
        this.f144818x = stringExtra;
        if (x8.K0(stringExtra)) {
            mn.b bVarE0 = this.f144810p.E0(d3Var.h1());
            if (bVarE0 == null || (str = bVarE0.f305932g) == null) {
                str = "";
            }
            this.f144818x = str;
        }
        if (x8.K0(this.f144818x)) {
            String strH1 = d3Var.h1();
            String str2 = this.f144811q;
            Map map = s1.f314448a;
            String str3 = str2 + "#" + strH1;
            u2 u2Var = (u2) s1.f314450c;
            this.f144818x = u2Var.m(str3) ? (String) u2Var.get(str3) : "";
        }
        boolean zK0 = x8.K0(this.f144818x);
        List list = this.f144814t;
        if (zK0) {
            m2.s("MicroMsg.NewContactWidgetNormal", "mRoomId:%s member:%s , inviter is null!", this.f144811q, d3Var.h1());
            this.f144819y.alive();
            ((LinkedList) list).add(d3Var.h1());
            ((w6) x7.a()).a(d3Var.h1(), this.f144811q, new d0(this));
            return;
        }
        mMActivity.getIntent().putExtra("inviteer", this.f144818x);
        String strE = j1.e(this.f144810p, this.f144818x);
        if (!x8.K0(strE)) {
            t(h0Var, this.f144801d, this.f144818x, strE, d3Var, this.f144810p);
        } else {
            ((LinkedList) list).add(d3Var.h1());
            ((w6) x7.a()).a(d3Var.h1(), "", new e0(this, h0Var));
        }
    }

    public final boolean m() {
        return d3.G3(this.f144802e.h1());
    }

    public final boolean n() {
        ((dz0.w6) ((f5) bv4.n0.c(f5.class))).getClass();
        m4 m4Var = m4.f118706a;
        String strH1 = this.f144802e.h1();
        if (strH1 != null) {
            return wk5.i0.l(strH1, "@findermsg", false);
        }
        return false;
    }

    public final boolean o() {
        return this.f144801d.getIntent().getIntExtra("Contact_Scene", 0) == 18;
    }

    @Override // vo4.a
    public void onActivityResult(int i16, int i17, Intent intent) {
        s(this.f144803f, this.f144802e, true);
    }

    @Override // vo4.b
    public boolean onBackPress() {
        return false;
    }

    @Override // vo4.b
    public boolean onCreate() throws NumberFormatException {
        float f16;
        if (m()) {
            String strH1 = this.f144802e.h1();
            r4 r4VarH = r4.H(a3.e());
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j16 = r4VarH.getLong("SP_CHAT_BOT_GET_CONTACT", 0L);
            ((bw.j) ((bw.g1) bv4.n0.c(bw.g1.class))).getClass();
            String strJ = qy1.d.g().j("clicfg_chatbot_profile_getcontact_interval_hour", "1.0", false, true);
            try {
                kotlin.jvm.internal.o.d(strJ);
                f16 = Float.parseFloat(strJ);
            } catch (Exception e16) {
                m2.n("MicroMsg.ChatBotConfigService", e16, "", new Object[0]);
                f16 = 1.0f;
            }
            if (jCurrentTimeMillis - j16 < f16 * 3600000.0f) {
                m2.j("MicroMsg.NewContactWidgetNormal", "getChatBotContact not within the time range", null);
            } else {
                ((w6) ((su0.p) ((z1) bv4.n0.c(z1.class))).aa()).a(strH1, null, new j0(this));
                r4VarH.putLong("SP_CHAT_BOT_GET_CONTACT", jCurrentTimeMillis);
            }
        }
        return false;
    }

    @Override // vo4.b
    public boolean onDestroy() {
        return false;
    }

    @Override // vo4.a
    public boolean onDetach() {
        if (cw3.q0.b() != null) {
            ((d6) cw3.q0.b()).c(this, 3);
        }
        NormalProfileHeaderPreference normalProfileHeaderPreference = (NormalProfileHeaderPreference) ((com.tencent.mm.ui.base.preference.h0) this.f144803f).h("contact_profile_header_normal");
        if (normalProfileHeaderPreference != null) {
            normalProfileHeaderPreference.Z();
        }
        this.f144819y.dead();
        tf3.a0 a0Var = this.f144812r;
        if (a0Var != null) {
            ((ti1.n) ((op4.g) rg0.j1.s(op4.g.class))).c(a0Var);
        }
        Iterator it = this.f144814t.iterator();
        while (it.hasNext()) {
            ((w6) x7.a()).e((String) it.next());
        }
        return false;
    }

    @Override // vo4.b
    public void onPause() {
    }

    @Override // vo4.b
    public void onResume() throws Resources.NotFoundException {
        v();
        if (m()) {
            j();
        }
    }

    public final boolean p() {
        return !this.f144802e.u2() && this.f144801d.getIntent().getBooleanExtra("User_Verify", false);
    }

    public final boolean q() {
        d3 d3Var = this.f144802e;
        return d3Var != null && d3.g4(d3Var.h1());
    }

    public final boolean r() {
        int intExtra = this.f144801d.getIntent().getIntExtra("Contact_Scene", 0);
        return 26 <= intExtra && intExtra <= 29;
    }

    /* JADX WARN: Removed duplicated region for block: B:223:0x022d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void s(com.tencent.mm.ui.base.preference.r r17, com.tencent.mm.storage.d3 r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 581
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.profile.l.s(com.tencent.mm.ui.base.preference.r, com.tencent.mm.storage.d3, boolean):void");
    }

    public final void t(com.tencent.mm.ui.base.preference.r rVar, Activity activity, String str, String str2, d3 d3Var, final e2 e2Var) throws Resources.NotFoundException {
        CharSequence charSequence;
        m2.j("MicroMsg.NewContactWidgetNormal", "[showInviterView] inviter:%s inviterDisplayName:%s", str, str2);
        activity.getIntent().putExtra("inviteer", str);
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.tencent.mm.plugin.profile.l$$a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                l lVar = this.f144821d;
                lVar.getClass();
                ArrayList arrayList = new ArrayList();
                e2 e2Var2 = e2Var;
                arrayList.add(e2Var2);
                arrayList.add(view);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/plugin/profile/NewContactWidgetNormal", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", lVar, array);
                j1.j(lVar.f144801d, e2Var2, lVar.f144811q);
                ie0.a.h(lVar, "com/tencent/mm/plugin/profile/NewContactWidgetNormal", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            }
        };
        if (str2 == null) {
            charSequence = "";
        } else {
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            String string = activity.getResources().getString(R.string.be4, str2);
            ((w90.e) xVar).getClass();
            SpannableString spannableString = new SpannableString(com.tencent.mm.pluginsdk.ui.span.a0.i(activity, string));
            spannableString.setSpan(new y0(onClickListener), 0, str2.length(), 33);
            charSequence = spannableString;
        }
        ((FriendProfilePreference) ((com.tencent.mm.ui.base.preference.h0) rVar).h("contact_profile_info_profile")).T(R.string.be5, charSequence, 2, null, false);
    }

    public final void u(d3 d3Var, Context context) {
        String strH1 = d3Var.h1();
        if (!TextUtils.isEmpty(strH1)) {
            ((z75.d0) ((s95.n) bv4.n0.c(s95.n.class))).sa(strH1);
        }
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) this.f144801d, 1, false);
        i1Var.f198461i = new q(this);
        i1Var.U1 = true;
        i1Var.P1 = true;
        i1Var.f198469q = new r(this, context, d3Var);
        i1Var.u();
    }

    public final void v() throws Resources.NotFoundException {
        if (!((com.tencent.mm.ui.base.preference.h0) this.f144803f).q("contact_profile_add_contact")) {
            m2.j("MicroMsg.NewContactWidgetNormal", "updateAddContactPrefenceState, prefence no show. ", null);
            return;
        }
        ButtonPreference buttonPreference = (ButtonPreference) ((com.tencent.mm.ui.base.preference.h0) this.f144803f).h("contact_profile_add_contact");
        q6 q6VarO0 = yv0.w.aa().O0(this.f144802e.h1());
        this.f144808n = q6VarO0 != null && q6VarO0.field_state == 2 && kc.c() - q6VarO0.field_lastModifiedTime < ((long) ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("VerifyUserTicketTimeExceed", 259200)) * 1000;
        MMActivity mMActivity = this.f144801d;
        boolean z16 = this.f144808n && mMActivity.getIntent().getBooleanExtra("Contact_ToProfilePageFromSource", false);
        this.f144808n = z16;
        if (buttonPreference != null) {
            if (z16) {
                buttonPreference.S(mMActivity.getResources().getString(R.string.f3));
                buttonPreference.W(mMActivity.getResources().getString(R.string.f3), mMActivity.getResources().getColor(R.color.FG_2));
                buttonPreference.V(R.drawable.bbw);
                return;
            }
            int color = mMActivity.getResources().getColor(R.color.fp);
            if (RepairerConfigSendCardFromCard.f181742a.a() && this.f144804g == 17) {
                i8 i8VarS1 = sn0.g0.S1(mMActivity.getIntent().getStringExtra("key_msg_talker"), mMActivity.getIntent().getLongExtra("key_msg_id", -1L));
                if (i8VarS1 != null && j3.m(i8VarS1)) {
                    this.f144813s = true;
                    m2.j("MicroMsg.NewContactWidgetNormal", "SendCardFromCard: updateAddContactPrefenceState, msg is forbid forward", null);
                }
                if (this.f144813s) {
                    color = mMActivity.getResources().getColor(R.color.Link_170);
                    buttonPreference.H(false);
                    ((com.tencent.mm.ui.base.preference.h0) this.f144803f).m("contact_profile_has_forward_hint", false);
                } else {
                    buttonPreference.H(true);
                    ((com.tencent.mm.ui.base.preference.h0) this.f144803f).m("contact_profile_has_forward_hint", true);
                }
            }
            buttonPreference.W(mMActivity.getResources().getString(R.string.hnr), color);
            buttonPreference.S(mMActivity.getResources().getString(R.string.hnr));
            buttonPreference.V(R.drawable.azm);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:156:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0131  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void w(android.content.Context r29, com.tencent.mm.ui.base.preference.r r30, com.tencent.mm.storage.d3 r31) {
        /*
            Method dump skipped, instructions count: 716
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.profile.l.w(android.content.Context, com.tencent.mm.ui.base.preference.r, com.tencent.mm.storage.d3):void");
    }

    @Override // cw3.i0
    public void w2(String str, boolean z16, int i16, cw3.z zVar) {
        com.tencent.mm.ui.base.preference.s sVar = (com.tencent.mm.ui.base.preference.s) ((com.tencent.mm.ui.base.preference.h0) this.f144803f).h("contact_profile_sns");
        if (sVar == null || cw3.q0.c() == null) {
            return;
        }
        SnsPreference snsPreference = (SnsPreference) sVar;
        snsPreference.T(this.f144802e.h1());
        com.tencent.mm.plugin.sns.statistics.l0.f155111l0.B().f57853g = snsPreference.Y != null ? ((LinkedList) r5).size() : 0;
        if (cw3.q0.b() != null) {
            ((d6) cw3.q0.b()).c(this, 3);
        }
        ((com.tencent.mm.ui.base.preference.h0) this.f144803f).notifyDataSetChanged();
        if (!zVar.q() || cw3.q0.b() == null) {
            return;
        }
        cw3.j0 j0VarB = cw3.q0.b();
        String strH1 = this.f144802e.h1();
        ((d6) j0VarB).getClass();
        SnsMethodCalculate.markStartTimeMs("deleteBg", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
        String strGa = l4.ga();
        String str2 = strH1 + "bg_";
        String str3 = strH1 + "tbg_";
        if (com.tencent.mm.vfs.w6.k(str2)) {
            com.tencent.mm.vfs.w6.h(f6.d(strGa, strH1) + str3);
            com.tencent.mm.vfs.w6.Q(f6.d(strGa, strH1), str2, str3);
        }
        SnsMethodCalculate.markEndTimeMs("deleteBg", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
    }

    public final void x(com.tencent.mm.ui.base.preference.r rVar, Object obj) {
        boolean z16 = obj instanceof mj6;
        if (z16) {
            mj6 mj6Var = (mj6) obj;
            com.tencent.mm.ui.base.preference.h0 h0Var = (com.tencent.mm.ui.base.preference.h0) rVar;
            FinderPreference finderPreference = (FinderPreference) h0Var.h("contact_profile_finder");
            if (finderPreference == null) {
                m2.e("MicroMsg.NewContactWidgetNormal", "preference is null!", null);
                return;
            }
            if (((FinderContact) mj6Var.getCustom(0)) == null) {
                h0Var.m("contact_profile_finder", true);
            } else {
                if (!this.f144820z) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(21908, 2, 2, 1);
                }
                h0Var.m("contact_profile_finder", false);
                finderPreference.Q = mj6Var;
                finderPreference.T();
                this.f144820z = true;
                if (this.f144806i) {
                    Preference preferenceH = h0Var.h("openim_pref_key_info");
                    if (preferenceH instanceof OpenIMPreference) {
                        ((OpenIMPreference) preferenceH).f144845q1 = true;
                        h0Var.notifyDataSetChanged();
                    }
                }
            }
            String strH1 = this.f144802e.h1();
            boolean z17 = this.f144820z;
            d3 d3Var = l1.f144839e;
            if (d3Var != null && d3Var.h1().equals(strH1)) {
                l1.f144841g = Boolean.valueOf(z17);
            }
            l1.fa(this.f144801d.getIntent(), 33, 1, this.f144802e.h1());
        } else {
            ((com.tencent.mm.ui.base.preference.h0) rVar).m("contact_profile_finder", true);
        }
        if (z16) {
            NormalProfileHeaderPreference normalProfileHeaderPreference = (NormalProfileHeaderPreference) ((com.tencent.mm.ui.base.preference.h0) rVar).h("contact_profile_header_normal");
            if (normalProfileHeaderPreference != null) {
                normalProfileHeaderPreference.X = (FinderContact) ((mj6) obj).getCustom(0);
                ((com.tencent.mm.ui.base.preference.h0) this.f144803f).notifyDataSetChanged();
                return;
            }
            return;
        }
        NormalProfileHeaderPreference normalProfileHeaderPreference2 = (NormalProfileHeaderPreference) ((com.tencent.mm.ui.base.preference.h0) rVar).h("contact_profile_header_normal");
        if (normalProfileHeaderPreference2 != null) {
            normalProfileHeaderPreference2.X = null;
            ((com.tencent.mm.ui.base.preference.h0) this.f144803f).notifyDataSetChanged();
        }
    }

    public final void y(com.tencent.mm.ui.base.preference.r rVar, Object obj) {
        if ((obj instanceof mj6) && !this.f144806i && !this.f144807m) {
            mj6 mj6Var = (mj6) obj;
            if (mj6Var.getInteger(3) == 1) {
                com.tencent.mm.ui.base.preference.h0 h0Var = (com.tencent.mm.ui.base.preference.h0) rVar;
                h0Var.m("contact_profile_finder_recent_like", false);
                FinderRecentLikePreference finderRecentLikePreference = (FinderRecentLikePreference) h0Var.h("contact_profile_finder_recent_like");
                pj6 pj6Var = null;
                if (h0Var.q("contact_profile_finder")) {
                    finderRecentLikePreference.N = null;
                    finderRecentLikePreference.T();
                    return;
                }
                if (((s11) mj6Var.getCustom(4)) != null && !x8.L0(((s11) mj6Var.getCustom(4)).getList(1))) {
                    pj6Var = new pj6();
                    pj6Var.getList(1).addAll(((s11) mj6Var.getCustom(4)).getList(1));
                }
                finderRecentLikePreference.N = pj6Var;
                finderRecentLikePreference.T();
                return;
            }
        }
        ((com.tencent.mm.ui.base.preference.h0) rVar).m("contact_profile_finder_recent_like", true);
    }

    public final void z(com.tencent.mm.ui.base.preference.r rVar) {
        if (q()) {
            m2.j("MicroMsg.NewContactWidgetNormal", "isOpenIMKefuContact, hide all", null);
            com.tencent.mm.ui.base.preference.h0 h0Var = (com.tencent.mm.ui.base.preference.h0) rVar;
            h0Var.m("contact_profile_add_contact", true);
            h0Var.m("contact_profile_accept_contact", true);
            h0Var.m("contact_profile_accept_contact_by_wework", true);
            h0Var.m("contact_profile_send", true);
            h0Var.m("contact_profile_voip", true);
            h0Var.m("contact_profile_say_hi", true);
            h0Var.m("contact_profile_info_profile", true);
            h0Var.m("contact_profile_setting_permission", true);
            h0Var.m("contact_profile_multi_button", true);
            h0Var.m("contact_profile_set_des_category", true);
            h0Var.m("contact_profile_hint", true);
            h0Var.m("contact_info_invite_source", true);
            h0Var.m("contact_info_introduce", true);
            h0Var.m("contact_info_category_1", false);
            h0Var.m("line1", true);
            h0Var.m("line2", true);
            h0Var.m("line3", true);
            h0Var.m("line4", true);
        }
    }
}
