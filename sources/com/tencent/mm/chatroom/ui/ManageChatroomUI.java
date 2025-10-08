package com.tencent.mm.chatroom.ui;

import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.OnlyAdminModifyTopicReportStruct;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.newtips.NewTipPreference;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import wq4.kd4;
import wq4.nc4;
import wq4.oh5;
import wq4.wg5;
import wq4.xg5;

/* loaded from: classes4.dex */
public class ManageChatroomUI extends MMPreference {

    /* renamed from: t */
    public static final /* synthetic */ int f60850t = 0;

    /* renamed from: e */
    public com.tencent.mm.ui.base.preference.r f60851e;

    /* renamed from: g */
    public CheckBoxPreference f60853g;

    /* renamed from: h */
    public Preference f60854h;

    /* renamed from: i */
    public NewTipPreference f60855i;

    /* renamed from: m */
    public int f60856m;

    /* renamed from: p */
    public String f60859p;

    /* renamed from: q */
    public int f60860q;

    /* renamed from: r */
    public String f60861r;

    /* renamed from: f */
    public SharedPreferences f60852f = null;

    /* renamed from: n */
    public xg5 f60857n = null;

    /* renamed from: o */
    public CheckBoxPreference f60858o = null;

    /* renamed from: s */
    public com.tencent.mm.ui.widget.dialog.o3 f60862s = null;

    public static void M6(ManageChatroomUI manageChatroomUI) {
        xg5 xg5Var = manageChatroomUI.f60857n;
        if (xg5Var == null || com.tencent.mm.sdk.platformtools.x8.L0(xg5Var.f414321e)) {
            ((com.tencent.mm.ui.base.preference.h0) manageChatroomUI.f60851e).m("room_bind_app_info", true);
        } else {
            wg5 wg5Var = (wg5) manageChatroomUI.f60857n.f414321e.getFirst();
            ((com.tencent.mm.ui.base.preference.h0) manageChatroomUI.f60851e).m("room_bind_app_info", false);
            Preference preference = manageChatroomUI.f60854h;
            String str = wg5Var.f413380e;
            if (str == null) {
                str = "";
            }
            preference.P(str);
        }
        ((com.tencent.mm.ui.base.preference.h0) manageChatroomUI.f60851e).notifyDataSetChanged();
    }

    public void N6(long j16, long j17) {
        ((rd5.t0) rd5.t0.f344539d).g(new p3(this, j16, j17));
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.b4;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 != 1) {
            if (i16 != 2) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ManageChatroomUI", "[onActivityResult] requestCode:%s", 2);
        } else {
            if (intent == null) {
                return;
            }
            int intExtra = intent.getIntExtra("into_room_type", -1);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ManageChatroomUI", "[openVerify] roomId:%s, type:%s", this.f60859p, Integer.valueOf(intExtra));
            nc4 nc4Var = new nc4();
            String str = this.f60859p;
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (str == null) {
                str = "";
            }
            nc4Var.f405582d = str;
            nc4Var.f405583e = intExtra;
            ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).f(new s53.h0(66, nc4Var));
        }
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ManageChatroomUI", "[onCreate]", null);
        this.f60859p = getIntent().getStringExtra("RoomInfo_Id");
        this.f60861r = getIntent().getStringExtra("room_owner_name");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) {
        com.tencent.mm.ui.widget.dialog.o3 o3Var;
        String str = preference.f186190q;
        if (str.equals("room_transfer_room_ower")) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ManageChatroomUI", "[selectNewRoomOwner] roomId:%s", this.f60859p);
            iw.i iVar = (iw.i) bv4.n0.c(iw.i.class);
            String str2 = this.f60859p;
            ((hw.a) iVar).getClass();
            String strC1 = com.tencent.mm.sdk.platformtools.x8.c1(nt0.s1.m(str2), ",");
            Intent intent = new Intent();
            intent.putExtra("Block_list", nt0.w1.s());
            intent.putExtra("Chatroom_member_list", strC1);
            intent.putExtra("from_scene", 2);
            intent.putExtra("RoomInfo_Id", this.f60859p);
            intent.putExtra("is_show_owner", false);
            intent.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, getString(R.string.i6c));
            intent.setClass(this, TransferRoomOwnerUI.class);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/chatroom/ui/ManageChatroomUI", "enterSelectNewRoomOwnerUI", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList.get(0));
            ie0.a.f(this, "com/tencent/mm/chatroom/ui/ManageChatroomUI", "enterSelectNewRoomOwnerUI", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } else {
            wg5 wg5Var = null;
            if (str.equals("allow_by_identity")) {
                boolean zV = this.f60853g.V();
                xg5 xg5Var = this.f60857n;
                if (xg5Var != null && !com.tencent.mm.sdk.platformtools.x8.L0(xg5Var.f414321e)) {
                    wg5Var = (wg5) this.f60857n.f414321e.getFirst();
                }
                if (wg5Var == null || !zV) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(219L, 22L, 1L, true);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ManageChatroomUI", "[selectAllowByIdentity] roomId:%s isOpen:%s", this.f60859p, Boolean.valueOf(zV));
                    if (com.tencent.mm.storage.d3.h4(this.f60859p)) {
                        s53.g0 g0VarMa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma();
                        o60.y yVar = (o60.y) bv4.n0.c(o60.y.class);
                        String str3 = this.f60859p;
                        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                        String str4 = str3 != null ? str3 : "";
                        int i16 = zV ? 1 : 0;
                        ((n60.i) yVar).getClass();
                        ((lv0.b0) g0VarMa).f(new rx0.y(str4, i16));
                    } else {
                        nc4 nc4Var = new nc4();
                        String str5 = this.f60859p;
                        boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                        nc4Var.f405582d = str5 != null ? str5 : "";
                        nc4Var.f405583e = !zV ? 0 : 2;
                        ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).f(new s53.h0(66, nc4Var));
                    }
                    this.f60853g.f186195v = false;
                    ((com.tencent.mm.ui.base.preference.h0) this.f60851e).m("room_access_verify_application", !r0.V());
                } else {
                    this.f60853g.W(false);
                    com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(getContext());
                    r1Var.t(getString(R.string.ay9));
                    r1Var.g(com.tencent.mm.sdk.platformtools.x8.z1(getString(R.string.ay8), wg5Var.f413380e));
                    r1Var.m(R.string.vi);
                    r1Var.o();
                }
            } else if (str.equals("room_access_verify_application")) {
                Intent intent2 = new Intent(getContext(), (Class<?>) RoomAccessVerifyApplicationUI.class);
                intent2.putExtra("intent_chatroom_username", this.f60859p);
                intent2.putExtra("intent_from_chattingui", false);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(intent2);
                Collections.reverse(arrayList2);
                ie0.a.d(this, arrayList2.toArray(), "com/tencent/mm/chatroom/ui/ManageChatroomUI", "onPreferenceTreeClick", "(Lcom/tencent/mm/ui/base/preference/IPreferenceScreen;Lcom/tencent/mm/ui/base/preference/Preference;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                startActivity((Intent) arrayList2.get(0));
                ie0.a.f(this, "com/tencent/mm/chatroom/ui/ManageChatroomUI", "onPreferenceTreeClick", "(Lcom/tencent/mm/ui/base/preference/IPreferenceScreen;Lcom/tencent/mm/ui/base/preference/Preference;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            } else if (str.equals("room_manager")) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ManageChatroomUI", "[selectRoomManager] roomId:%s", this.f60859p);
                ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().G0(this.f60859p);
                Intent intent3 = new Intent();
                intent3.setClass(this, GroupAdminManagerUI.class);
                intent3.putExtra("RoomInfo_Id", this.f60859p);
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(intent3);
                Collections.reverse(arrayList3);
                ie0.a.d(this, arrayList3.toArray(), "com/tencent/mm/chatroom/ui/ManageChatroomUI", "enterSeeRoomManagerUI", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                startActivity((Intent) arrayList3.get(0));
                ie0.a.f(this, "com/tencent/mm/chatroom/ui/ManageChatroomUI", "enterSeeRoomManagerUI", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            } else {
                if (str.equals("use_wework_manager_room")) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ManageChatroomUI", "[useWeworkManagerRoom] roomId:%s", this.f60859p);
                    com.tencent.mm.storage.e2 e2VarG0 = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().G0(this.f60859p);
                    if (e2VarG0 == null) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ManageChatroomUI", "enterUseWeworkManagerRoomUI member is null", null);
                    } else {
                        boolean z18 = e2VarG0.field_memberCount >= nt0.s1.q();
                        if (!e2VarG0.R0(nt0.w1.s())) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ManageChatroomUI", "enterUseWeworkManagerRoomUI\uff1ano owner", null);
                            tw4.e1.D(getContext(), getString(R.string.b0e), "", getString(R.string.vi), false, null);
                            ManagerRoomByWeworkUI.K6(this.f60859p, 1, 2, z18 ? 3 : 1);
                        } else if (z18) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ManageChatroomUI", "enterUseWeworkManagerRoomUI\uff1aexceed maxnum", null);
                            tw4.e1.D(getContext(), getString(R.string.b0c), "", getString(R.string.vi), false, null);
                            ManagerRoomByWeworkUI.K6(this.f60859p, 1, 2, 2);
                        } else {
                            ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
                            jc3.i.ga().a(27);
                            Intent intent4 = new Intent();
                            intent4.setClass(this, ManagerRoomByWeworkUI.class);
                            intent4.putExtra("RoomInfo_Id", this.f60859p);
                            intent4.putExtra("upgrade_openim_room_from_scene", 1);
                            ArrayList arrayList4 = new ArrayList();
                            arrayList4.add(intent4);
                            Collections.reverse(arrayList4);
                            ie0.a.d(this, arrayList4.toArray(), "com/tencent/mm/chatroom/ui/ManageChatroomUI", "enterUseWeworkManagerRoomUI", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                            startActivity((Intent) arrayList4.get(0));
                            ie0.a.f(this, "com/tencent/mm/chatroom/ui/ManageChatroomUI", "enterUseWeworkManagerRoomUI", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        }
                    }
                } else if (str.equals("room_bind_app_info")) {
                    xg5 xg5Var2 = this.f60857n;
                    wg5 wg5Var2 = (xg5Var2 == null || com.tencent.mm.sdk.platformtools.x8.L0(xg5Var2.f414321e)) ? null : (wg5) this.f60857n.f414321e.getFirst();
                    if (wg5Var2 != null && ((o3Var = this.f60862s) == null || !o3Var.h())) {
                        this.f60862s = new com.tencent.mm.ui.widget.dialog.o3(getContext(), 0, 3);
                        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.a4b, (ViewGroup) null, false);
                        vu0.a.b().g(wg5Var2.f413381f, (ImageView) viewInflate.findViewById(R.id.hk8));
                        ((TextView) viewInflate.findViewById(R.id.okx)).setText(wg5Var2.f413380e);
                        ((TextView) viewInflate.findViewById(R.id.ol7)).setText(com.tencent.mm.sdk.platformtools.x8.z1(getString(R.string.ay5), wg5Var2.f413380e));
                        TextView textView = (TextView) viewInflate.findViewById(R.id.oqq);
                        textView.setText(com.tencent.mm.sdk.platformtools.x8.z1(getString(R.string.ayc), wg5Var2.f413380e));
                        textView.setOnClickListener(new t3(this, wg5Var2));
                        this.f60862s.j(viewInflate);
                        this.f60862s.A();
                    }
                } else if (str.equals("dismiss_chatroom_quit")) {
                    N6(1L, -1L);
                    com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) this, 1, true);
                    i1Var.f198461i = new x3(this);
                    i1Var.q(getString(R.string.bqb), 17, is4.a.b(this, 14));
                    i1Var.f198469q = new j3(this);
                    i1Var.f198453d = new k3(this);
                    i1Var.u();
                } else if (str.equals("room_topic_mod_only_admin")) {
                    if (com.tencent.mm.storage.d3.h4(this.f60859p)) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ManageChatroomUI", "dealModOnlyAdmin mRoomId:%s", this.f60859p);
                    } else {
                        kd4 kd4Var = new kd4();
                        oh5 oh5Var = new oh5();
                        String str6 = this.f60859p;
                        boolean z19 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                        oh5Var.f406577d = str6 != null ? str6 : "";
                        oh5Var.f406578e = true;
                        kd4Var.f403057d = oh5Var;
                        final boolean zV2 = this.f60858o.V();
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ManageChatroomUI", "dealModOnlyAdmin mRoomId:%s isChecked:%s", this.f60859p, Boolean.valueOf(zV2));
                        if (zV2) {
                            kd4Var.f403058e = 1;
                        } else {
                            kd4Var.f403058e = 0;
                        }
                        ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).f(new s53.h0(76, kd4Var));
                        OnlyAdminModifyTopicReportStruct onlyAdminModifyTopicReportStruct = new OnlyAdminModifyTopicReportStruct();
                        if (zV2) {
                            onlyAdminModifyTopicReportStruct.f56865g = 1L;
                        } else {
                            onlyAdminModifyTopicReportStruct.f56865g = 2L;
                        }
                        onlyAdminModifyTopicReportStruct.f56862d = onlyAdminModifyTopicReportStruct.b("ChatName", this.f60859p, true);
                        onlyAdminModifyTopicReportStruct.f56864f = this.f60860q;
                        onlyAdminModifyTopicReportStruct.f56863e = this.f60856m;
                        onlyAdminModifyTopicReportStruct.k();
                        onlyAdminModifyTopicReportStruct.o();
                        ((rd5.t0) rd5.t0.f344539d).h(new Runnable() { // from class: com.tencent.mm.chatroom.ui.ManageChatroomUI$$a
                            @Override // java.lang.Runnable
                            public final void run() {
                                ManageChatroomUI manageChatroomUI = this.f60863d;
                                String str7 = manageChatroomUI.f60859p;
                                lt4.i0 i0Var = gl.v1.M;
                                LinkedList linkedList = new LinkedList();
                                LinkedList linkedList2 = new LinkedList();
                                LinkedList linkedList3 = new LinkedList();
                                linkedList.add(gl.v1.S);
                                lt4.a aVar = gl.v1.P;
                                lt4.h0 h0VarJ = aVar.j(str7);
                                lt4.i0 i0Var2 = gl.v1.M;
                                lt4.d0 d0VarG = i0Var2.g(linkedList);
                                d0VarG.f300465d = h0VarJ;
                                d0VarG.d(linkedList2);
                                d0VarG.b(linkedList3);
                                lt4.g0 g0VarA = d0VarG.a();
                                ug0.l lVar = gl.v1.P1;
                                gl.v1 v1Var = (gl.v1) g0VarA.o(lVar.L2(), gl.v1.class);
                                int i17 = (v1Var != null ? v1Var.field_chatroomStatus : 0) | Integer.MIN_VALUE;
                                boolean z26 = zV2;
                                int i18 = z26 ? i17 | 4 : i17 & (-5);
                                ContentValues contentValues = new ContentValues();
                                contentValues.put("chatroomStatus", Integer.valueOf(i18));
                                lt4.h0 h0VarJ2 = aVar.j(manageChatroomUI.f60859p);
                                lt4.c1 c1VarJ = i0Var2.j(contentValues);
                                c1VarJ.b(h0VarJ2);
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ManageChatroomUI", "dealModOnlyAdmin updateStatus mRoomId:%s isChecked:%s status:%s updateResult:%s", manageChatroomUI.f60859p, Boolean.valueOf(z26), Integer.toBinaryString(i18), Integer.valueOf(c1VarJ.a().f(lVar.L2())));
                            }
                        }, "MicroMsg.ManageChatroomUI");
                    }
                }
            }
        }
        return false;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        com.tencent.mm.storage.e2 e2VarG0 = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().G0(this.f60859p);
        if (e2VarG0 != null) {
            if (this.f60852f == null) {
                SharedPreferences sharedPreferences = getSharedPreferences(getPackageName() + "_preferences", 0);
                this.f60852f = sharedPreferences;
                sharedPreferences.edit().putBoolean("allow_by_identity", e2VarG0.G0() == 2).commit();
            }
            this.f60860q = e2VarG0.field_memberCount;
        }
        super.onResume();
        com.tencent.mm.ui.base.preference.r preferenceScreen = getPreferenceScreen();
        this.f60851e = preferenceScreen;
        if (preferenceScreen != null) {
            setMMTitle(R.string.gt0);
            this.f60853g = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) this.f60851e).h("allow_by_identity");
            ((com.tencent.mm.ui.base.preference.h0) this.f60851e).h("room_manager");
            this.f60854h = ((com.tencent.mm.ui.base.preference.h0) this.f60851e).h("room_bind_app_info");
            this.f60858o = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) this.f60851e).h("room_topic_mod_only_admin");
            if (!nt0.b2.C(this.f60859p) || (nt0.w1.e() & 16) != 0) {
                ((com.tencent.mm.ui.base.preference.h0) this.f60851e).m("room_manager", !((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).b(this.f60859p));
            }
            ((com.tencent.mm.ui.base.preference.h0) this.f60851e).m("select_enable_qrcode", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f60851e).m("select_into_room_type", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f60851e).m("use_wework_manager_room", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f60851e).m("room_bind_app_info", true);
            boolean zEquals = nt0.w1.s().equals(this.f60861r);
            if (!zEquals) {
                ((com.tencent.mm.ui.base.preference.h0) this.f60851e).m("room_transfer_room_ower", true);
                ((com.tencent.mm.ui.base.preference.h0) this.f60851e).w("dismiss_chatroom_quit");
            }
            if (zEquals) {
                ma5.h.c(this.f60859p).i(new r3(this)).s(new q3(this));
            }
            com.tencent.mm.storage.e2 e2VarG02 = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().G0(this.f60859p);
            if (e2VarG02 != null) {
                if (com.tencent.mm.storage.d3.h4(this.f60859p)) {
                    Object[] objArr = new Object[1];
                    objArr[0] = Boolean.valueOf(e2VarG02.G0() == 1);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ManageChatroomUI", "isChecked = %s", objArr);
                    this.f60853g.W((e2VarG02.G0() & 1) == 1);
                } else {
                    this.f60853g.W(e2VarG02.G0() == 2);
                }
                if (!com.tencent.mm.storage.d3.h4(this.f60859p) && nt0.s1.w()) {
                    long j16 = e2VarG02.field_chatroomStatus;
                    if ((j16 & 131072) != 131072 && (j16 & 65536) == 65536 && com.tencent.mm.sdk.platformtools.r4.H("room_upgrade_to_wework").getBoolean("enter_show", false)) {
                        ((com.tencent.mm.ui.base.preference.h0) this.f60851e).m("use_wework_manager_room", false);
                        NewTipPreference newTipPreference = (NewTipPreference) ((com.tencent.mm.ui.base.preference.h0) this.f60851e).h("use_wework_manager_room");
                        this.f60855i = newTipPreference;
                        com.tencent.mm.ui.base.preference.r rVar = this.f60851e;
                        newTipPreference.getClass();
                        newTipPreference.Q = new WeakReference(rVar);
                        ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
                        jc3.i.ga().k(this.f60855i);
                        NewTipPreference newTipPreference2 = this.f60855i;
                        newTipPreference2.getClass();
                        ((i60.q) ((j60.o) bv4.n0.c(j60.o.class))).getClass();
                        com.tencent.mm.plugin.newtips.model.i.a(newTipPreference2);
                    }
                }
            }
            this.f60853g.f186195v = false;
            ((com.tencent.mm.ui.base.preference.h0) this.f60851e).m("room_access_verify_application", !r1.V());
            setBackBtn(new s3(this));
            if (com.tencent.mm.storage.d3.h4(this.f60859p)) {
                ((com.tencent.mm.ui.base.preference.h0) this.f60851e).m("room_topic_mod_only_admin", true);
            } else {
                ((com.tencent.mm.ui.base.preference.h0) this.f60851e).m("room_topic_mod_only_admin", false);
                if (e2VarG02 != null) {
                    int i16 = e2VarG02.field_chatroomStatus;
                    if ((i16 & Integer.MIN_VALUE) == Integer.MIN_VALUE) {
                        if ((i16 & 4) != 0) {
                            this.f60858o.W(true);
                        } else {
                            this.f60858o.W(false);
                        }
                    } else {
                        String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("ChatRoomOwnerModTopic");
                        int iD1 = !com.tencent.mm.sdk.platformtools.x8.K0(strD) ? com.tencent.mm.sdk.platformtools.x8.D1(strD, 0) : 0;
                        if (e2VarG02.field_memberCount >= iD1 && iD1 > 0) {
                            this.f60858o.W(true);
                        } else {
                            this.f60858o.W(false);
                        }
                    }
                }
            }
            if (e2VarG02 != null) {
                if (e2VarG02.R0(nt0.w1.s())) {
                    this.f60856m = 1;
                } else if (e2VarG02.O0(nt0.w1.s())) {
                    this.f60856m = 2;
                } else {
                    this.f60856m = 3;
                }
            }
        }
        ((com.tencent.mm.ui.base.preference.h0) this.f60851e).notifyDataSetChanged();
    }
}
