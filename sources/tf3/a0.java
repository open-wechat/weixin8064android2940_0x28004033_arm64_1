package tf3;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Build;
import android.os.Handler;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import android.widget.CheckBox;
import android.widget.TextView;
import b45.d0;
import bv4.n0;
import bw.f0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.PostSnsTagMemberOptionEvent;
import com.tencent.mm.chatroom.ui.ChatroomInfoUI;
import com.tencent.mm.modelsimple.h1;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.profile.l1;
import com.tencent.mm.plugin.profile.ui.PermissionSettingUI;
import com.tencent.mm.plugin.profile.ui.PermissionSettingUI2;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.repairer.config.friend.RepairerConfigForceLBSDeleteContact;
import com.tencent.mm.repairer.config.friend.RepairerConfigShowCheckBoxDeleteContact;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.f2;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.o3;
import com.tencent.mm.storage.q3;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.chatting.j3;
import com.tencent.mm.ui.kk;
import com.tencent.mm.ui.transmit.MsgRetransmitUI;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import com.tencent.mm.ui.widget.dialog.i1;
import com.tencent.mm.ui.widget.dialog.z3;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.x1;
import cw3.q0;
import dl.qo;
import ht4.x0;
import iw1.e0;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import lv0.b0;
import nt0.b2;
import nt0.g9;
import nt0.n8;
import nt0.q7;
import ph5.c1;
import r53.i3;
import r53.p3;
import rg0.j1;
import tw4.e1;
import tw4.o4;
import tw4.t4;
import vr.v1;
import wq4.lq4;

/* loaded from: classes7.dex */
public class a0 implements MenuItem.OnMenuItemClickListener, o4, t4, op4.e {

    /* renamed from: d */
    public final MMActivity f364243d;

    /* renamed from: e */
    public d3 f364244e;

    /* renamed from: f */
    public int f364245f;

    /* renamed from: g */
    public final boolean f364246g;

    /* renamed from: i */
    public boolean f364248i;

    /* renamed from: h */
    public boolean f364247h = false;

    /* renamed from: m */
    public ProgressDialog f364249m = null;

    /* renamed from: n */
    public boolean f364250n = true;

    public a0(MMActivity mMActivity, d3 d3Var) {
        this.f364243d = mMActivity;
        this.f364244e = d3Var;
        this.f364245f = mMActivity.getIntent().getIntExtra("Contact_Scene", 9);
        this.f364246g = mMActivity.getIntent().getBooleanExtra("Contact_FMessageCard", false);
    }

    public static void a(a0 a0Var) {
        LayoutInflater.Factory factory = a0Var.f364243d;
        if (factory instanceof x0) {
            ((x0) factory).g(0, null, a0Var.f364244e.h1());
        }
    }

    public static void b(a0 a0Var, boolean z16) throws NoSuchAlgorithmException {
        Iterable<x1> iterableT;
        a0Var.getClass();
        g0.INSTANCE.c(14553, 2, 2, a0Var.f364244e.h1());
        String strH1 = a0Var.f364244e.h1();
        boolean zK = b2.K(strH1);
        m2.j("MicroMsg.ProfileMenuManager", "dealDelContactEvent() called isClearRecord:%s ctName:%s isGroupCard:%s", Boolean.valueOf(z16), strH1, Boolean.valueOf(zK));
        a0Var.f364244e.y1("");
        a0Var.f364244e.e3("");
        a0Var.f364244e.R2(null);
        String strA = pv0.o.h().a(strH1);
        r6 r6Var = new r6(strA);
        if (r6Var.m() && r6Var.w() && (iterableT = w6.t(strA, true)) != null) {
            for (x1 x1Var : iterableT) {
                if (x1Var != null) {
                    m2.j("MicroMsg.ProfileMenuManager", "deleteUselessFiles: %s", x1Var.f199918b);
                    x1Var.a();
                }
            }
        }
        String strH12 = a0Var.f364244e.h1();
        m2.j("MicroMsg.ProfileMenuManager", "removeNoSeeHimeBlackTag, userName: %s.", strH12);
        if (((com.tencent.mm.plugin.sns.storage.m2) q0.f()).d1(strH12, 5L)) {
            LinkedList linkedList = new LinkedList();
            linkedList.add(strH12);
            PostSnsTagMemberOptionEvent postSnsTagMemberOptionEvent = new PostSnsTagMemberOptionEvent();
            qo qoVar = postSnsTagMemberOptionEvent.f51969g;
            qoVar.f213939e = linkedList;
            qoVar.f213935a = 2;
            qoVar.f213936b = 5L;
            qoVar.f213937c = 1;
            postSnsTagMemberOptionEvent.e();
        } else {
            m2.j("MicroMsg.ProfileMenuManager", "removeNoSeeHimeBlackTag, is no InTagList, userName: %s.", strH12);
        }
        if (zK) {
            a0Var.f364244e.s3();
            ((b0) n8.b().x()).f(new lv0.l(strH1, true));
            ((o3) n8.b().r()).k(strH1);
            ((f2) n8.b().m()).x0(strH1);
            return;
        }
        a0Var.f364248i = false;
        MMActivity mMActivity = a0Var.f364243d;
        a0Var.f364249m = e1.P(mMActivity, mMActivity.getString(R.string.yv), mMActivity.getString(R.string.zq), true, true, new y(a0Var));
        String strAa = a0Var.f364248i ? null : ((nb0.o) ((ob0.n) n0.c(ob0.n.class))).aa(a0Var.f364244e.h1());
        if (x8.K0(strAa)) {
            a0Var.f(strH1, z16);
        } else {
            a0Var.f364249m.dismiss();
            e1.K(mMActivity, false, mMActivity.getString(R.string.kl3, strAa), null, mMActivity.getString(R.string.fs8), mMActivity.getString(R.string.boj), new i(a0Var), new j(a0Var, strH1, z16), -1, R.color.ch);
        }
    }

    @Override // op4.e
    public void A0(String str, int i16, lq4 lq4Var) {
        rz0.a aVarG;
        ProgressDialog progressDialog = this.f364249m;
        if (progressDialog != null) {
            progressDialog.dismiss();
            this.f364249m = null;
        }
        MMActivity mMActivity = this.f364243d;
        if (i16 != 0) {
            if (x8.K0(lq4Var.f404323d)) {
                e1.r(mMActivity, mMActivity.getString(R.string.t1), "");
                return;
            } else {
                e1.r(mMActivity, lq4Var.f404323d, lq4Var.f404324e);
                return;
            }
        }
        if (!str.equals(this.f364244e.h1())) {
            m2.s("MicroMsg.ProfileMenuManager", "not current contact %s,%s", this.f364244e.h1(), str);
            return;
        }
        if (this.f364245f == 13 && (aVarG = nz0.k.aa().g(str)) != null && !x8.K0(aVarG.f350866u)) {
            aVarG.f350860o = 1;
            nz0.k.aa().i(aVarG.e(), aVarG);
        }
        if (this.f364245f == 9) {
            m2.j("MicroMsg.ProfileMenuManager", "add scene unkown, check the contact getsource: " + this.f364244e.getSource(), null);
            int source = this.f364244e.getSource();
            if (source == 10 || source == 13) {
                m2.j("MicroMsg.ProfileMenuManager", "delete the system contact info added by wechat", null);
            }
        }
        int intExtra = mMActivity.getIntent().getIntExtra("Kdel_from", -1);
        m2.j("MicroMsg.ProfileMenuManager", "deleteContact() called with: delFrom:%d mIsClearRecord:%s", Integer.valueOf(intExtra), Boolean.valueOf(this.f364250n));
        if (intExtra == 0 && this.f364250n) {
            Intent intent = new Intent();
            intent.addFlags(67108864);
            ((ur.d) ((v1) n0.c(v1.class))).f375172d.r(intent, mMActivity);
        } else {
            mMActivity.setResult(-1, mMActivity.getIntent().putExtra("_delete_ok_", true));
            mMActivity.finish();
        }
        if (this.f364247h) {
            i();
        }
        Context context = a3.f181960a;
        int i17 = c4.f198366n;
        b4 b4Var = new b4(context);
        b4Var.f198353c = mMActivity.getResources().getString(R.string.mf7);
        b4Var.b(R.raw.check_mark_regular);
        if (b4Var.f198351a == null) {
            b4Var.f198351a = b4Var.a();
        }
        Window window = b4Var.f198351a.getWindow();
        if (window != null) {
            if (Build.VERSION.SDK_INT >= 26) {
                window.setType(2038);
            } else {
                window.setType(2002);
            }
            window.addFlags(524288);
            kk.a("dialog", "show top window not null!!", new Object[0]);
        }
        b4Var.f198351a.show();
        int i18 = b4Var.f198357g;
        if (i18 == 0 || i18 == 1) {
            new Handler().postDelayed(new z3(b4Var), 2000);
        }
    }

    public void c() {
        String strH1 = this.f364244e.h1();
        l lVar = new l(this);
        ((ds2.b0) n0.c(ds2.b0.class)).getClass();
        ex4.a aVar = new ex4.a();
        aVar.p(this.f364244e.h1());
        ds2.r rVarA = ds2.r.a(0);
        rVarA.f215822g.add(strH1);
        rVarA.f215818c = lVar;
        rVarA.f215819d.f215830a = 8;
        d0 d0Var = (d0) ((ds2.b0) n0.c(ds2.b0.class));
        MMActivity mMActivity = this.f364243d;
        d0Var.da(mMActivity, aVar, rVarA);
        if (d3.G3(this.f364244e.h1())) {
            int intExtra = mMActivity.getIntent().getIntExtra("chat_from_scene", 0);
            HashMap map = new HashMap();
            map.put("chat_name", this.f364244e.h1());
            map.put("enter_type", Integer.valueOf(f0.a(intExtra)));
            map.put("view_id", "yuanbao_recom_friend");
            ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).lc("view_clk", map, 34004);
        }
    }

    public void d() {
        q7 q7VarC;
        boolean zR2 = this.f364244e.r2();
        MMActivity mMActivity = this.f364243d;
        if (!zR2) {
            View viewInflate = View.inflate(mMActivity, R.layout.bxs, null);
            viewInflate.setPadding(0, 0, 0, 0);
            TextView textView = (TextView) viewInflate.findViewById(R.id.jlf);
            textView.setPadding(0, 0, 0, 0);
            textView.setText(d3.d4(this.f364244e.h1()) ? R.string.bfe : R.string.bfd);
            CheckBox checkBox = (CheckBox) viewInflate.findViewById(R.id.jld);
            checkBox.setChecked(false);
            TextView textView2 = (TextView) viewInflate.findViewById(R.id.jle);
            textView2.setText(R.string.bff);
            if (this.f364244e.getSource() == 18) {
                checkBox.setVisibility(0);
                textView2.setVisibility(0);
            } else {
                checkBox.setVisibility(8);
                textView2.setVisibility(8);
            }
            e1.H(mMActivity, false, mMActivity.getString(R.string.bfc), viewInflate, mMActivity.getString(R.string.x1), mMActivity.getString(R.string.sg), new o(this, checkBox), new p(this));
            return;
        }
        d3 d3Var = this.f364244e;
        nh5.a.g(null, d3Var != null);
        d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(d3Var.h1(), true);
        if (d3VarN == null || x8.K0(d3VarN.h1())) {
            d3VarN = d3Var;
        }
        d3VarN.r3();
        if (d3.d4(d3Var.h1())) {
            p3 p3Var = (p3) n0.c(p3.class);
            String strH1 = d3Var.h1();
            ((lo.h) p3Var).getClass();
            mo.c cVar = new mo.c(true);
            cVar.a(new rx0.w(strH1, 2));
            q7VarC = cVar;
        } else {
            q7VarC = lo.b.c(d3VarN);
        }
        if (q7VarC != null) {
            ((ArrayList) ((mo.a) q7VarC).f306017a).add(new lo.a(d3Var));
        }
        if (q7VarC != null) {
            mo.a aVar = (mo.a) q7VarC;
            ((ArrayList) aVar.f306019c).add(new t(this));
            ((mo.c) aVar).b(mMActivity, mMActivity.getString(R.string.yv), mMActivity.getString(R.string.zq), true, false, null);
        }
        l1.fa(mMActivity.getIntent(), 14, 2, this.f364244e.h1());
    }

    public void e() {
        Class cls = ((oy1.e) ((e0) n0.c(e0.class))).sa(iw1.d0.clicfg_set_default_chatonly, 0) == 0 ? PermissionSettingUI.class : PermissionSettingUI2.class;
        MMActivity mMActivity = this.f364243d;
        Intent intent = new Intent(mMActivity, (Class<?>) cls);
        intent.putExtra("sns_permission_userName", this.f364244e.h1());
        intent.putExtra("CONTACT_INFO_UI_SOURCE", mMActivity.getIntent().getIntExtra("CONTACT_INFO_UI_SOURCE", 0));
        intent.putExtra("sns_permission_anim", true);
        intent.putExtra("sns_permission_block_scene", 1);
        intent.putExtra("INTENT_SOURCE_FROM_PROFILE_MENU", true);
        MMActivity mMActivity2 = this.f364243d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(mMActivity2, arrayList.toArray(), "com/tencent/mm/plugin/profile/logic/ProfileMenuManager", "dealSnsPermission", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        mMActivity2.startActivity((Intent) arrayList.get(0));
        ie0.a.f(mMActivity2, "com/tencent/mm/plugin/profile/logic/ProfileMenuManager", "dealSnsPermission", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f(String str, boolean z16) {
        rz0.a aVarG;
        if ((str == null || wk5.n0.K(str)) == false) {
            m2.k();
            if (!d3.E4(str)) {
                ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).lc("delete_contact", c1.k(new oh5.l("chat_name", str), new oh5.l("is_include_chat_history", Integer.valueOf(z16 ? 1 : 0)), new oh5.l("BeDeleteUinType", Integer.valueOf((d3.d4(str) || d3.g4(str)) ? 2 : (d3.G3(str) || d3.z3(str)) ? 0 : 1))), 35602);
            }
        }
        boolean zD4 = d3.d4(str);
        m2.j("MicroMsg.ProfileMenuManager", "deleteContact() called with: ctName:%s, isClearRecord:%s, isOpenIM:%s", str, Boolean.valueOf(z16), Boolean.valueOf(zD4));
        this.f364250n = z16;
        this.f364244e.s3();
        if (!zD4) {
            ((ti1.n) ((op4.g) j1.s(op4.g.class))).a(str, z16);
            return;
        }
        this.f364244e.j3(0);
        ((lo.h) ((p3) n0.c(p3.class))).aa(str);
        if (z16) {
            g9.h(str, new k(this));
            ((q3) n8.b().s()).k(str);
        }
        ((o90.e) ((p90.j) n0.c(p90.j.class))).getClass();
        h1.L(str, 15);
        ((o3) n8.b().r()).o0(str, this.f364244e);
        if (this.f364245f == 13 && (aVarG = nz0.k.aa().g(str)) != null && !x8.K0(aVarG.f350866u)) {
            aVarG.f350860o = 1;
            nz0.k.aa().i(aVarG.e(), aVarG);
        }
        if (this.f364245f == 9) {
            m2.j("MicroMsg.ProfileMenuManager", "add scene unkown, check the contact getsource: " + this.f364244e.getSource(), null);
            int source = this.f364244e.getSource();
            if (source == 10 || source == 13) {
                m2.j("MicroMsg.ProfileMenuManager", "delete the system contact info added by wechat", null);
            }
        }
        MMActivity mMActivity = this.f364243d;
        if (mMActivity.getIntent().getIntExtra("Kdel_from", -1) != 0 || !this.f364250n) {
            mMActivity.setResult(-1, mMActivity.getIntent().putExtra("_delete_ok_", true));
            mMActivity.finish();
        } else {
            Intent intent = new Intent();
            intent.addFlags(67108864);
            ((ur.d) ((v1) n0.c(v1.class))).f375172d.r(intent, mMActivity);
        }
    }

    public final void g(boolean z16) throws Resources.NotFoundException {
        this.f364247h = z16;
        boolean zK = b2.K(this.f364244e.h1());
        boolean z17 = qy1.d.g().c(new RepairerConfigShowCheckBoxDeleteContact()) == 1;
        m2.j("MicroMsg.ProfileMenuManager", "deleteInner() called with: isNeedComplaint = [" + z16 + "] isGroupCard:%s isShowNewDeleteUI:%s", Boolean.valueOf(zK), Boolean.valueOf(z17));
        MMActivity mMActivity = this.f364243d;
        if (zK || !z17) {
            View viewInflate = View.inflate(mMActivity, R.layout.bxs, null);
            viewInflate.setPadding(0, 0, 0, 0);
            TextView textView = (TextView) viewInflate.findViewById(R.id.jlf);
            textView.setPadding(0, 0, 0, 0);
            textView.setText(b2.K(this.f364244e.h1()) ? mMActivity.getString(R.string.bo4, this.f364244e.l2()) : mMActivity.getString(R.string.bo1, this.f364244e.l2()));
            CheckBox checkBox = (CheckBox) viewInflate.findViewById(R.id.jld);
            TextView textView2 = (TextView) viewInflate.findViewById(R.id.jle);
            textView2.setText(R.string.bff);
            checkBox.setVisibility(8);
            textView2.setVisibility(8);
            e1.I(mMActivity, true, mMActivity.getString(R.string.bd5), viewInflate, mMActivity.getString(R.string.t0), mMActivity.getString(R.string.sg), new x(this), null, R.color.ch);
        } else {
            String string = mMActivity.getResources().getString(R.string.nbd, this.f364244e.l2());
            String string2 = mMActivity.getResources().getString(R.string.nbc);
            MMActivity mMActivity2 = this.f364243d;
            ChatroomInfoUI.j7(mMActivity2, string, string2, mMActivity2.getResources().getString(R.string.ayt), mMActivity.getResources().getString(R.string.nbf), new w(this));
        }
        if (d3.G3(this.f364244e.h1())) {
            int intExtra = mMActivity.getIntent().getIntExtra("chat_from_scene", 0);
            HashMap map = new HashMap();
            map.put("chat_name", this.f364244e.h1());
            map.put("enter_type", Integer.valueOf(f0.a(intExtra)));
            map.put("view_id", "yuanbao_addrbook_delete");
            ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).lc("view_clk", map, 34004);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:97:0x00b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void h() {
        /*
            Method dump skipped, instructions count: 308
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tf3.a0.h():void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:105:0x00c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void i() {
        /*
            Method dump skipped, instructions count: 376
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tf3.a0.i():void");
    }

    public void j(int i16) throws Resources.NotFoundException {
        String strReplace = "";
        rz0.a aVarH = null;
        MMActivity mMActivity = this.f364243d;
        switch (i16) {
            case 1:
                if (this.f364244e.u2()) {
                    Intent intent = new Intent();
                    intent.putExtra("Contact_Scene", this.f364245f);
                    intent.putExtra("Contact_User", this.f364244e.h1());
                    intent.putExtra("Contact_RoomNickname", mMActivity.getIntent().getStringExtra("Contact_RoomNickname"));
                    intent.putExtra("key_label_click_source", mMActivity.getIntent().getIntExtra("key_label_click_source", 0));
                    intent.putExtra("contact_phone_number_list", this.f364244e.f248423x1);
                    if (!this.f364244e.s2()) {
                        String stringExtra = mMActivity.getIntent().getStringExtra("Contact_Mobile_MD5");
                        String stringExtra2 = mMActivity.getIntent().getStringExtra("Contact_full_Mobile_MD5");
                        if (x8.K0(stringExtra) && x8.K0(stringExtra2)) {
                            if (!x8.K0(this.f364244e.h1())) {
                                aVarH = nz0.k.aa().g(this.f364244e.h1());
                            }
                        } else if ((!x8.K0(stringExtra) || !x8.K0(stringExtra2)) && ((aVarH = nz0.k.aa().h(stringExtra)) == null || x8.K0(aVarH.e()))) {
                            aVarH = nz0.k.aa().h(stringExtra2);
                        }
                        if (aVarH != null && !x8.K0(aVarH.e())) {
                            String strF = aVarH.f();
                            if (strF == null) {
                                strF = "";
                            }
                            strReplace = strF.replace(" ", "");
                        }
                    }
                    intent.putExtra("contact_phone_number_by_md5", strReplace);
                    ((ur.d) ((v1) n0.c(v1.class))).f375172d.j(intent, mMActivity);
                } else if (x8.K0(this.f364244e.h1())) {
                    m2.s("MicroMsg.ProfileMenuManager", "mod stranger remark, username is null", null);
                } else {
                    Intent intent2 = new Intent();
                    intent2.putExtra("Contact_Scene", this.f364245f);
                    intent2.putExtra("Contact_mode_name_type", 0);
                    intent2.putExtra("Contact_ModStrangerRemark", true);
                    intent2.putExtra("Contact_User", this.f364244e.h1());
                    intent2.putExtra("Contact_Nick", this.f364244e.S0());
                    intent2.putExtra("Contact_RemarkName", this.f364244e.F0());
                    intent2.putExtra("Contact_RoomNickname", mMActivity.getIntent().getStringExtra("Contact_RoomNickname"));
                    ((ur.d) ((v1) n0.c(v1.class))).f375172d.v(intent2, mMActivity);
                }
                l1.fa(mMActivity.getIntent(), 8, 1, this.f364244e.h1());
                break;
            case 2:
                if (this.f364244e.w2()) {
                    b2.u0(this.f364244e);
                    e1.S(mMActivity, mMActivity.getString(R.string.bj5));
                } else {
                    b2.l0(this.f364244e);
                    e1.S(mMActivity, mMActivity.getString(R.string.bdk));
                }
                this.f364244e = ((o3) n8.b().r()).n(this.f364244e.h1(), true);
                l1.fa(mMActivity.getIntent(), 10, 1, this.f364244e.h1());
                break;
            case 3:
                e();
                l1.fa(mMActivity.getIntent(), 11, 1, this.f364244e.h1());
                break;
            case 4:
                c();
                l1.fa(mMActivity.getIntent(), 9, 1, this.f364244e.h1());
                break;
            case 5:
                d();
                l1.fa(mMActivity.getIntent(), 32, this.f364244e.r2() ? 3 : 2, this.f364244e.h1());
                break;
            case 6:
                ((ti1.n) ((op4.g) j1.s(op4.g.class))).c(this);
                ((ArrayList) ((ti1.n) ((op4.g) j1.s(op4.g.class))).f364719d).add(this);
                boolean z16 = this.f364244e.getSource() == 18;
                int i17 = com.tencent.mm.sdk.platformtools.z.f182623h;
                boolean z17 = ((i17 == 788529167 || i17 == 788529166) || vs4.c.a()) && v55.c1.f378898a.g(new RepairerConfigForceLBSDeleteContact()) == 1;
                m2.j("MicroMsg.ProfileMenuManager", "deleteContact() called isLBS:%s forceLBS:%s", Boolean.valueOf(z16), Boolean.valueOf(z17));
                if (!z16 && !z17) {
                    g(false);
                    break;
                } else {
                    i1 i1Var = new i1((Context) mMActivity, false, 1);
                    i1Var.f198461i = new u(this);
                    i1Var.f198469q = new v(this);
                    i1Var.u();
                    break;
                }
                break;
            case 7:
                this.f364244e.getClass();
                m mVar = new m(this);
                m2.j("MicroMsg.ShortcutUtil", "addShortCut()", null);
                boolean z18 = a3.f181960a.getSharedPreferences(a3.e(), 0).getBoolean("no_more_show_add_short_cut_dialog", false);
                Pair pairI = qi1.d.i(mMActivity, null, z18, false, new qi1.h(mMActivity));
                qi1.c.j(mMActivity, this.f364244e.h1());
                x3.h(new qi1.i(mVar, mMActivity, pairI, z18));
                l1.fa(mMActivity.getIntent(), 15, 1, this.f364244e.h1());
                break;
            case 9:
                i();
                l1.fa(mMActivity.getIntent(), 25, 1, this.f364244e.h1());
                break;
            case 10:
                sx0.f.a(this.f364244e.h1(), 12, 0);
                c();
                break;
            case 13:
                m2.j("MicroMsg.ProfileMenuManager", "dealSendCardFromCard", null);
                i8 i8VarS1 = sn0.g0.S1(mMActivity.getIntent().getStringExtra("key_msg_talker"), mMActivity.getIntent().getLongExtra("key_msg_id", -1L));
                if (i8VarS1 != null) {
                    if (!j3.m(i8VarS1)) {
                        if (!j3.n(i8VarS1)) {
                            Intent intent3 = new Intent(mMActivity, (Class<?>) MsgRetransmitUI.class);
                            intent3.putExtra("Retr_Msg_content", i8VarS1.X1());
                            intent3.putExtra("Retr_Msg_Type", 8);
                            intent3.putExtra("Retr_Msg_Id", i8VarS1.getMsgId());
                            intent3.putExtra("Retr_MsgTalker", i8VarS1.V0());
                            MMActivity mMActivity2 = this.f364243d;
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(intent3);
                            Collections.reverse(arrayList);
                            ie0.a.d(mMActivity2, arrayList.toArray(), "com/tencent/mm/plugin/profile/logic/ProfileMenuManager", "dealSendCardFromCard", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                            mMActivity2.startActivity((Intent) arrayList.get(0));
                            ie0.a.f(mMActivity2, "com/tencent/mm/plugin/profile/logic/ProfileMenuManager", "dealSendCardFromCard", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                            break;
                        } else {
                            e1.x(mMActivity, mMActivity.getString(R.string.feg), "", mMActivity.getString(R.string.l_e), null);
                            break;
                        }
                    } else {
                        e1.x(mMActivity, mMActivity.getString(R.string.fef), "", mMActivity.getString(R.string.l_e), null);
                        break;
                    }
                } else {
                    m2.s("MicroMsg.ProfileMenuManager", "SendCardFromCard: msgInfo is null", null);
                    break;
                }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0101  */
    @Override // tw4.o4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreateMMMenu(tw4.g4 r7) {
        /*
            Method dump skipped, instructions count: 408
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tf3.a0.onCreateMMMenu(tw4.g4):void");
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) throws Resources.NotFoundException {
        j(menuItem.getItemId());
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00b2  */
    @Override // android.view.MenuItem.OnMenuItemClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onMenuItemClick(android.view.MenuItem r12) throws java.lang.ClassNotFoundException {
        /*
            Method dump skipped, instructions count: 341
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tf3.a0.onMenuItemClick(android.view.MenuItem):boolean");
    }
}
