package com.tencent.mm.ui.bizchat;

import android.app.ProgressDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Looper;
import android.widget.ListView;
import bu0.d2;
import bu0.x2;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.chatroom.ui.preference.SignaturePreference;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.pluginsdk.ui.applet.ContactListExpandPreference;
import com.tencent.mm.pluginsdk.ui.b0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.h0;
import com.tencent.mm.ui.chatting.ChattingUI;
import cu0.a0;
import cu0.d0;
import cu0.g0;
import cu0.q0;
import cu0.y;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import rg0.j1;
import tw4.e1;
import wq4.i60;
import wq4.j60;
import wq4.ji;
import wq4.ni;
import x90.x;
import xp4.t1;
import xw4.a1;
import xw4.s0;
import xw4.t0;
import xw4.w0;
import xw4.x0;
import xw4.y0;
import xw4.z0;

/* loaded from: classes7.dex */
public class BizChatroomInfoUI extends MMPreference implements u0, d2 {
    public static final /* synthetic */ int I = 0;
    public int C;
    public bu0.m D;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.ui.base.preference.r f186346f;

    /* renamed from: g, reason: collision with root package name */
    public SignaturePreference f186347g;

    /* renamed from: h, reason: collision with root package name */
    public ContactListExpandPreference f186348h;

    /* renamed from: i, reason: collision with root package name */
    public CheckBoxPreference f186349i;

    /* renamed from: m, reason: collision with root package name */
    public CheckBoxPreference f186350m;

    /* renamed from: n, reason: collision with root package name */
    public CheckBoxPreference f186351n;

    /* renamed from: p, reason: collision with root package name */
    public String f186353p;

    /* renamed from: q, reason: collision with root package name */
    public long f186354q;

    /* renamed from: r, reason: collision with root package name */
    public String f186355r;

    /* renamed from: t, reason: collision with root package name */
    public int f186357t;

    /* renamed from: v, reason: collision with root package name */
    public boolean f186359v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f186360w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f186361x;

    /* renamed from: y, reason: collision with root package name */
    public int f186362y;

    /* renamed from: e, reason: collision with root package name */
    public ProgressDialog f186345e = null;

    /* renamed from: o, reason: collision with root package name */
    public SharedPreferences f186352o = null;

    /* renamed from: s, reason: collision with root package name */
    public boolean f186356s = false;

    /* renamed from: u, reason: collision with root package name */
    public boolean f186358u = false;

    /* renamed from: z, reason: collision with root package name */
    public cu0.h f186363z = null;
    public a0 A = null;
    public a0 B = null;
    public final b0 E = new b0(new t0(this));
    public boolean F = false;
    public boolean G = false;
    public final cu0.l H = new s0(this);

    @Override // bu0.d2
    public void I1(int i16, n1 n1Var) {
        com.tencent.mm.protobuf.f fVar;
        ProgressDialog progressDialog = this.f186345e;
        if (progressDialog != null) {
            progressDialog.dismiss();
            this.f186345e = null;
        }
        if (n1Var.getType() != 1355) {
            if (n1Var.getType() == 1356) {
                if (i16 != 0) {
                    M6();
                    return;
                }
                return;
            } else {
                if (n1Var.getType() != 1353 || i16 < 0 || this.A == null) {
                    return;
                }
                this.A = x2.Ba().x0(this.A.field_userId);
                onDataChanged();
                return;
            }
        }
        g0 g0Var = (g0) n1Var;
        j60 j60VarK = g0Var.K();
        com.tencent.mm.modelbase.o oVar = g0Var.f206037e;
        i60 i60Var = (oVar == null || (fVar = oVar.f66620a.f66594a) == null) ? null : (i60) fVar;
        cu0.h hVarO0 = x2.ya().O0(j60VarK.f402114e.f402720d.f402388d);
        if (hVarO0 == null) {
            co.a.makeText(a3.f181960a, getString(R.string.i3x), 0).show();
            return;
        }
        if (this.C == 2) {
            Intent intent = new Intent();
            intent.addFlags(67108864);
            intent.putExtra("biz_chat_need_to_jump_to_chatting_ui", true);
            intent.putExtra("Contact_User", i60Var.f401352d);
            intent.putExtra("biz_chat_chat_id", hVarO0.field_bizChatLocalId);
            oq4.l.u(this, ".ui.bizchat.BizChatConversationUI", intent, null);
            return;
        }
        Intent intent2 = new Intent();
        intent2.addFlags(67108864);
        intent2.putExtra("Chat_User", i60Var.f401352d);
        intent2.putExtra("key_biz_chat_id", hVarO0.field_bizChatLocalId);
        intent2.putExtra("finish_direct", true);
        intent2.putExtra("key_need_send_video", false);
        intent2.putExtra("key_is_biz_chat", true);
        intent2.setClass(this, ChattingUI.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent2);
        Collections.reverse(arrayList);
        ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/ui/bizchat/BizChatroomInfoUI", "onBizChatSceneEnd", "(ILcom/tencent/mm/modelbase/NetSceneBase;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        startActivity((Intent) arrayList.get(0));
        ie0.a.f(this, "com/tencent/mm/ui/bizchat/BizChatroomInfoUI", "onBizChatSceneEnd", "(ILcom/tencent/mm/modelbase/NetSceneBase;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void M6() {
        m2.j("MicroMsg.BizChatroomInfoUI", "dealModChatNameFail reset bizChatName", null);
        cu0.h hVar = this.f186363z;
        hVar.field_chatName = this.f186355r;
        hVar.field_bitFlag = this.f186362y;
        this.f186359v = hVar.y0(1);
        this.f186360w = this.f186363z.y0(8);
        this.f186361x = this.f186363z.y0(16);
        x2.ya().d1(this.f186363z);
        boolean z16 = this.f186361x;
        if (z16) {
            x2.Fa().v1(this.f186363z.field_bizChatLocalId);
        } else if (!z16) {
            x2.Fa().G1(this.f186363z.field_bizChatLocalId);
        }
        SharedPreferences.Editor editorEdit = this.f186352o.edit();
        cu0.g gVarFa = x2.Fa();
        editorEdit.putBoolean("room_placed_to_the_top", gVarFa.r1(gVarFa.R0(this.f186363z.field_bizChatLocalId))).commit();
        R6();
        P6();
        Q6();
        T6();
        co.a.makeText(this, getString(R.string.i3y), 0).show();
    }

    public final void N6(boolean z16, int i16) {
        cu0.h hVar = this.f186363z;
        int i17 = hVar.field_bitFlag;
        this.f186362y = i17;
        this.f186355r = hVar.field_chatName;
        if (this.f186358u) {
            if (z16) {
                hVar.field_bitFlag = i17 | i16;
            } else {
                hVar.field_bitFlag = (~i16) & i17;
            }
            m2.j("MicroMsg.BizChatroomInfoUI", "dealSetMute:bitFlag %s", Integer.valueOf(hVar.field_bitFlag));
            x2.ya().d1(this.f186363z);
        } else {
            if (z16) {
                a0 a0Var = this.A;
                a0Var.field_bitFlag = i16 | a0Var.field_bitFlag;
            } else {
                a0 a0Var2 = this.A;
                a0Var2.field_bitFlag = (~i16) & a0Var2.field_bitFlag;
            }
            x2.Ba().R0(this.A);
            this.f186363z.field_bitFlag = this.A.field_bitFlag;
            x2.ya().d1(this.f186363z);
        }
        ji jiVar = new ji();
        cu0.h hVar2 = this.f186363z;
        jiVar.f402388d = hVar2.field_bizChatServId;
        jiVar.f402393i = hVar2.field_bitFlag;
        x2.ma().m(this.f186363z.field_brandUserName, jiVar, this);
    }

    public final void O6(ni niVar, ni niVar2) {
        m2.j("MicroMsg.BizChatroomInfoUI", "updateBizChatMemberList()", null);
        String string = getString(niVar == null ? R.string.i4_ : R.string.f45827dm);
        y yVarMa = x2.ma();
        cu0.h hVar = this.f186363z;
        String str = hVar.field_brandUserName;
        String str2 = hVar.field_bizChatServId;
        yVarMa.getClass();
        q0 q0Var = new q0(str, str2, niVar, niVar2, this);
        j1.n().f345592b.g(q0Var);
        this.f186345e = e1.P(this, getString(R.string.f46545yv), string, true, true, new w0(this, q0Var));
    }

    public final void P6() {
        if (this.f186352o == null) {
            this.f186352o = getSharedPreferences(getPackageName() + "_preferences", 0);
        }
        if (this.f186358u) {
            this.f186359v = this.f186363z.y0(1);
            this.f186362y = this.f186363z.field_bitFlag;
        } else {
            this.f186359v = this.A.y0(1);
            this.f186362y = this.A.field_bitFlag;
        }
        if (this.f186359v) {
            setTitleMuteIconVisibility(0);
            if (this.f186349i != null) {
                this.f186352o.edit().putBoolean("room_notify_new_msg", true).commit();
            }
        } else {
            setTitleMuteIconVisibility(8);
            if (this.f186349i != null) {
                this.f186352o.edit().putBoolean("room_notify_new_msg", false).commit();
            }
        }
        ((h0) this.f186346f).notifyDataSetChanged();
    }

    public final void Q6() {
        if (this.f186352o == null) {
            this.f186352o = getSharedPreferences(getPackageName() + "_preferences", 0);
        }
        if (this.f186358u) {
            this.f186361x = this.f186363z.y0(16);
            this.f186362y = this.f186363z.field_bitFlag;
        } else {
            this.f186361x = this.A.y0(16);
            this.f186362y = this.A.field_bitFlag;
        }
        if (this.f186350m != null) {
            this.f186352o.edit().putBoolean("room_placed_to_the_top", this.f186361x).commit();
        }
        ((h0) this.f186346f).notifyDataSetChanged();
    }

    public final void R6() {
        if (this.f186347g != null) {
            if (!(!x8.K0(this.f186358u ? this.f186363z.field_chatName : this.A.field_userName))) {
                this.f186347g.P(getString(R.string.i4x));
                return;
            }
            String string = this.f186363z.field_chatName;
            if (string != null && string.length() > 50) {
                string = string.substring(0, 32);
            }
            m2.j("MicroMsg.BizChatroomInfoUI", "updateRoomName chatName:%s", string);
            SignaturePreference signaturePreference = this.f186347g;
            x xVar = (x) n0.c(x.class);
            if (string == null || string.length() <= 0) {
                string = getString(R.string.iy8);
            }
            ((w90.e) xVar).getClass();
            signaturePreference.P(com.tencent.mm.pluginsdk.ui.span.a0.i(this, string));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.List] */
    public final void S6() {
        LinkedList linkedListF0;
        if (this.f186348h != null) {
            if (this.f186358u) {
                long j16 = this.f186354q;
                String str = cu0.r.f206087a;
                linkedListF0 = x2.ya().G0(j16).F0();
            } else {
                LinkedList linkedList = new LinkedList();
                linkedList.add(this.f186363z.field_bizChatServId);
                linkedListF0 = linkedList;
            }
            if (linkedListF0 != null) {
                this.f186357t = linkedListF0.size();
            } else {
                this.f186357t = 0;
            }
            if (this.f186357t <= 1) {
                ContactListExpandPreference contactListExpandPreference = this.f186348h;
                contactListExpandPreference.a0(true);
                contactListExpandPreference.b0(false);
            } else {
                ContactListExpandPreference contactListExpandPreference2 = this.f186348h;
                contactListExpandPreference2.a0(true);
                contactListExpandPreference2.b0(this.f186356s);
            }
            bu0.m mVar = this.D;
            if (mVar != null && mVar.field_hide_mod_chat_member) {
                ContactListExpandPreference contactListExpandPreference3 = this.f186348h;
                contactListExpandPreference3.a0(false);
                contactListExpandPreference3.b0(false);
            }
            this.f186348h.W(this.f186353p, linkedListF0, true);
        }
    }

    public final void T6() {
        if (this.f186352o == null) {
            this.f186352o = getSharedPreferences(getPackageName() + "_preferences", 0);
        }
        if (this.f186358u) {
            this.f186360w = this.f186363z.y0(8);
            this.f186362y = this.f186363z.field_bitFlag;
        } else {
            this.f186360w = this.A.y0(8);
            this.f186362y = this.A.field_bitFlag;
        }
        if (this.f186360w) {
            if (this.f186351n != null) {
                this.f186352o.edit().putBoolean("room_save_to_contact", true).commit();
            }
        } else if (this.f186351n != null) {
            this.f186352o.edit().putBoolean("room_save_to_contact", false).commit();
        }
        ((h0) this.f186346f).notifyDataSetChanged();
    }

    public final void U6() {
        if (!this.f186358u) {
            setMMTitle(getString(R.string.i78));
            return;
        }
        int iH = cu0.r.h(this.f186354q);
        this.f186357t = iH;
        if (iH == 0) {
            setMMTitle(getString(R.string.i78));
        } else {
            setMMTitle(getString(R.string.f47980fc0, getString(R.string.i78), Integer.valueOf(this.f186357t)));
        }
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public h0 createAdapter(SharedPreferences sharedPreferences) {
        return new com.tencent.mm.ui.base.preference.b(this, getListView(), sharedPreferences);
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.f50359j;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f186346f = getPreferenceScreen();
        cu0.h hVar = this.f186363z;
        String str = hVar.field_ownerUserId;
        this.f186357t = hVar.F0().size();
        if (x8.K0(str)) {
            this.f186356s = false;
        } else {
            this.f186356s = str.equals(x2.Ba().G0(this.f186353p));
        }
        vj.o oVarG1 = x2.Ka().g1(this.f186353p);
        this.D = x2.Ia().x0(oVarG1.G0());
        m2.j("MicroMsg.BizChatroomInfoUI", "getMainBrandAttr father %s", oVarG1.G0());
        ContactListExpandPreference contactListExpandPreference = (ContactListExpandPreference) ((h0) this.f186346f).h("roominfo_contact_anchor");
        this.f186348h = contactListExpandPreference;
        contactListExpandPreference.Y(this.f186346f, contactListExpandPreference.f186190q);
        this.f186347g = (SignaturePreference) ((h0) this.f186346f).h("room_name");
        this.f186349i = (CheckBoxPreference) ((h0) this.f186346f).h("room_notify_new_msg");
        this.f186350m = (CheckBoxPreference) ((h0) this.f186346f).h("room_placed_to_the_top");
        this.f186351n = (CheckBoxPreference) ((h0) this.f186346f).h("room_save_to_contact");
        ContactListExpandPreference contactListExpandPreference2 = this.f186348h;
        boolean z16 = this.f186358u;
        zw.f fVar = contactListExpandPreference2.L;
        if (fVar != null) {
            ((t1) fVar).f426119f.f426142p = z16;
        }
        boolean z17 = this.f186356s;
        if (fVar != null) {
            ((t1) fVar).f426119f.f426141o = z17;
        }
        if (z17) {
            contactListExpandPreference2.a0(true);
            contactListExpandPreference2.b0(true);
        } else {
            contactListExpandPreference2.a0(true);
            contactListExpandPreference2.b0(false);
        }
        bu0.m mVar = this.D;
        if (mVar != null && mVar.field_hide_mod_chat_member) {
            ContactListExpandPreference contactListExpandPreference3 = this.f186348h;
            contactListExpandPreference3.a0(false);
            contactListExpandPreference3.b0(false);
        }
        ContactListExpandPreference contactListExpandPreference4 = this.f186348h;
        String str2 = this.f186363z.field_ownerUserId;
        zw.f fVar2 = contactListExpandPreference4.L;
        if (fVar2 != null) {
            ((t1) fVar2).f426119f.D = str2;
        }
        if (fVar2 != null) {
            ((t1) fVar2).f426119f.getClass();
        }
        zw.f fVar3 = this.f186348h.L;
        if (fVar3 != null) {
            ((t1) fVar3).f426118e = false;
        }
        if (!this.f186358u) {
            ((h0) this.f186346f).m("room_save_to_contact", true);
            ((h0) this.f186346f).m("room_name", true);
            ((h0) this.f186346f).m("room_del_quit", true);
        }
        T6();
        Q6();
        P6();
        if (this.f186348h != null) {
            ListView listView = getListView();
            b0 b0Var = this.E;
            listView.setOnScrollListener(b0Var);
            ContactListExpandPreference contactListExpandPreference5 = this.f186348h;
            zw.f fVar4 = contactListExpandPreference5.L;
            if (fVar4 != null) {
                ((t1) fVar4).f426119f.f426148v = b0Var;
            }
            contactListExpandPreference5.f0(new x0(this));
        }
        setBackBtn(new y0(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x010f  */
    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onActivityResult(int r8, int r9, android.content.Intent r10) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 289
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.bizchat.BizChatroomInfoUI.onActivityResult(int, int, android.content.Intent):void");
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        cu0.m mVarYa = x2.ya();
        mVarYa.f206064e.a(this.H, Looper.getMainLooper());
        this.C = getIntent().getIntExtra("key_biz_chat_info_from_scene", -1);
        this.f186353p = getIntent().getStringExtra("Chat_User");
        this.f186354q = getIntent().getLongExtra("key_biz_chat_id", -1L);
        cu0.h hVarG0 = x2.ya().G0(this.f186354q);
        this.f186363z = hVarG0;
        this.f186355r = hVarG0.field_chatName;
        boolean zO = cu0.r.o(hVarG0.field_bizChatServId);
        this.f186358u = zO;
        if (!zO) {
            this.A = x2.Ba().x0(this.f186363z.field_bizChatServId);
        }
        d0 d0VarBa = x2.Ba();
        String str = this.f186353p;
        a0 a0VarX0 = null;
        if (str == null) {
            d0VarBa.getClass();
            m2.j("MicroMsg.BizChatUserInfoStorage", "getMyUserInfo brandUserName is null", null);
        } else {
            String strG0 = d0VarBa.G0(str);
            if (strG0 == null) {
                m2.j("MicroMsg.BizChatUserInfoStorage", "getMyUserInfo myUserIdString is null", null);
            } else {
                a0VarX0 = d0VarBa.x0(strG0);
            }
        }
        this.B = a0VarX0;
        initView();
        cu0.h hVar = this.f186363z;
        if (hVar == null || hVar.field_bizChatServId == null || this.f186353p == null) {
            return;
        }
        if (!hVar.G0()) {
            x2.ma().i(this.f186363z.field_bizChatServId, this.f186353p, this);
            return;
        }
        y yVarMa = x2.ma();
        String str2 = this.f186363z.field_bizChatServId;
        String str3 = this.f186353p;
        yVarMa.getClass();
        j1.n().f345592b.g(new cu0.h0(str2, str3, true));
    }

    public final void onDataChanged() {
        if (this.f186348h != null) {
            R6();
            U6();
            P6();
            S6();
            T6();
            Q6();
            this.f186348h.E();
        }
        ((h0) this.f186346f).notifyDataSetChanged();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        h15.a.b();
        h15.a.b();
        cu0.m mVarYa = x2.ya();
        cu0.l lVar = this.H;
        ht4.t0 t0Var = mVarYa.f206064e;
        if (t0Var != null) {
            t0Var.j(lVar);
        }
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) {
        String str = preference.f186190q;
        if (str.equals("room_name")) {
            String str2 = x8.K0(this.f186358u ? this.f186363z.field_chatName : this.A.field_userName) ^ true ? this.f186363z.field_chatName : "";
            e1.M(getContext(), getString(R.string.i5m), str2, "", 32, new z0(this, str2));
            return false;
        }
        if (str.equals("room_notify_new_msg")) {
            boolean z16 = !this.f186359v;
            this.f186359v = z16;
            N6(z16, 1);
            P6();
            return false;
        }
        if (!str.equals("room_placed_to_the_top")) {
            if (str.equals("room_del_quit")) {
                e1.t(getContext(), getString(R.string.bo8), "", new a1(this), null);
                return false;
            }
            if (!str.equals("room_save_to_contact")) {
                return false;
            }
            boolean z17 = !this.f186360w;
            this.f186360w = z17;
            N6(z17, 8);
            T6();
            return false;
        }
        boolean z18 = !this.f186361x;
        this.f186361x = z18;
        N6(z18, 16);
        if (this.f186361x) {
            x2.Fa().v1(this.f186363z.field_bizChatLocalId);
        } else {
            x2.Fa().G1(this.f186363z.field_bizChatLocalId);
        }
        boolean z19 = this.f186361x;
        qm.e eVar = qm.e.f338061a;
        if (z19) {
            eVar.b(this.f186355r, qm.d.f338058f, qm.b.f338048e);
            return false;
        }
        eVar.b(this.f186355r, qm.d.f338057e, qm.b.f338048e);
        return false;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        R6();
        U6();
        P6();
        Q6();
        T6();
        S6();
        ((h0) this.f186346f).notifyDataSetChanged();
        super.onResume();
        if (this.F) {
            return;
        }
        String stringExtra = getIntent().getStringExtra("need_matte_high_light_item");
        if (!x8.K0(stringExtra)) {
            int iO = ((h0) this.f186346f).o(stringExtra);
            setSelection(iO - 3);
            new q3().postDelayed(new xw4.u0(this, iO), 10L);
        }
        this.F = true;
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (n1Var == null) {
            m2.e("MicroMsg.BizChatroomInfoUI", "onSceneEnd: [%d], [%d], [%s], scene is null", Integer.valueOf(i16), Integer.valueOf(i17), str);
            return;
        }
        m2.j("MicroMsg.BizChatroomInfoUI", "onSceneEnd: [%d], [%d], [%s], sceneType[%d]", Integer.valueOf(i16), Integer.valueOf(i17), str, Integer.valueOf(n1Var.getType()));
        this.f186357t = cu0.r.h(this.f186354q);
        ProgressDialog progressDialog = this.f186345e;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
        tl.a aVarB = tl.a.b(str);
        if (aVarB != null) {
            aVarB.c(this, null, null);
        } else if (i16 == 0 && i17 == 0) {
            n1Var.getType();
        } else {
            m2.s("MicroMsg.BizChatroomInfoUI", "willen onSceneEnd err:Network not ok", null);
            M6();
        }
    }
}
