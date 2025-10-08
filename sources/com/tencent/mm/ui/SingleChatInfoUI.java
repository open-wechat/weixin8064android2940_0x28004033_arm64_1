package com.tencent.mm.ui;

import android.app.ProgressDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.FinderChatProfileStruct;
import com.tencent.mm.autogen.mmdata.rpt.GameLifeSessionStruct;
import com.tencent.mm.plugin.finder.storage.rc0;
import com.tencent.mm.plugin.finder.viewmodel.component.uv;
import com.tencent.mm.pluginsdk.ui.applet.ContactListExpandPreference;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import com.tencent.mm.ui.base.preference.MMPreference;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.Objects;
import wq4.al2;
import wq4.wa2;

@rg0.a2
/* loaded from: classes7.dex */
public class SingleChatInfoUI extends MMPreference implements wv0.a {

    /* renamed from: y, reason: collision with root package name */
    public static boolean f185479y;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.ui.base.preference.r f185480e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.storage.d3 f185481f;

    /* renamed from: h, reason: collision with root package name */
    public ContactListExpandPreference f185483h;

    /* renamed from: i, reason: collision with root package name */
    public CheckBoxPreference f185484i;

    /* renamed from: m, reason: collision with root package name */
    public CheckBoxPreference f185485m;

    /* renamed from: o, reason: collision with root package name */
    public String f185487o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f185488p;

    /* renamed from: g, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.q3 f185482g = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());

    /* renamed from: n, reason: collision with root package name */
    public SharedPreferences f185486n = null;

    /* renamed from: q, reason: collision with root package name */
    public final zc1.e0 f185489q = new zc1.e0();

    /* renamed from: r, reason: collision with root package name */
    public final zc1.e0 f185490r = new zc1.e0();

    /* renamed from: s, reason: collision with root package name */
    public boolean f185491s = false;

    /* renamed from: t, reason: collision with root package name */
    public pp2.s9 f185492t = null;

    /* renamed from: u, reason: collision with root package name */
    public final com.tencent.mm.pluginsdk.ui.b0 f185493u = new com.tencent.mm.pluginsdk.ui.b0(new zh(this));

    /* renamed from: v, reason: collision with root package name */
    public s44.v0 f185494v = null;

    /* renamed from: w, reason: collision with root package name */
    public final ht4.o0 f185495w = new ji(this);

    /* renamed from: x, reason: collision with root package name */
    public boolean f185496x = false;

    public static void M6(SingleChatInfoUI singleChatInfoUI) throws Throwable {
        singleChatInfoUI.getClass();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14553, 6, 2, singleChatInfoUI.f185487o);
        f185479y = false;
        String strAa = null;
        com.tencent.mm.ui.widget.dialog.r3 r3VarP = tw4.e1.P(singleChatInfoUI, singleChatInfoUI.getString(R.string.f46545yv), singleChatInfoUI.getString(R.string.f46576zq), true, true, new pi(null));
        if (!f185479y) {
            strAa = ((nb0.o) ((ob0.n) bv4.n0.c(ob0.n.class))).aa(singleChatInfoUI.f185481f.h1());
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(strAa)) {
            singleChatInfoUI.O6(r3VarP);
        } else {
            r3VarP.dismiss();
            tw4.e1.K(singleChatInfoUI, false, singleChatInfoUI.getString(R.string.kk_, strAa), null, singleChatInfoUI.getString(R.string.fs8), singleChatInfoUI.getString(R.string.b96), new oi(singleChatInfoUI), new ph(singleChatInfoUI, r3VarP), -1, R.color.f35461ch);
        }
    }

    public final void N6(String str, Map map) {
        int intExtra = getIntent().getIntExtra("chat_from_scene", 0);
        String stringExtra = getIntent().getStringExtra("chat_session");
        HashMap map2 = new HashMap();
        map2.put("chat_name", this.f185481f.h1());
        map2.put("enter_sessionid", stringExtra);
        map2.put("enter_type", Integer.valueOf(bw.f0.a(intExtra)));
        map2.put("view_id", str);
        if (map != null) {
            map2.putAll(map);
        }
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).lc("view_clk", map2, 34004);
    }

    public final void O6(final ProgressDialog progressDialog) {
        if (!com.tencent.mm.storage.d3.O3(this.f185487o)) {
            nt0.g9.h(this.f185481f.h1(), new qh(this, progressDialog));
            this.f185482g.post(new xh(this));
            return;
        }
        ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).getClass();
        String strF = com.tencent.mm.plugin.finder.service.m4.f118706a.f(this.f185487o);
        if (!com.tencent.mm.storage.d3.L3(strF)) {
            strF = "";
        }
        pp2.f5 f5Var = (pp2.f5) bv4.n0.c(pp2.f5.class);
        String sessionId = this.f185487o;
        LayoutInflater.Factory context = getContext();
        di5.l lVar = new di5.l() { // from class: com.tencent.mm.ui.SingleChatInfoUI$$a
            @Override // di5.l
            public final Object invoke(Object obj) {
                boolean z16 = SingleChatInfoUI.f185479y;
                SingleChatInfoUI singleChatInfoUI = this.f185497d;
                singleChatInfoUI.getClass();
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                ProgressDialog progressDialog2 = progressDialog;
                if (zBooleanValue) {
                    nt0.g9.h(singleChatInfoUI.f185481f.h1(), new qh(singleChatInfoUI, progressDialog2));
                    singleChatInfoUI.f185482g.post(new xh(singleChatInfoUI));
                    return null;
                }
                progressDialog2.dismiss();
                tw4.u7.i(singleChatInfoUI, singleChatInfoUI.getResources().getString(R.string.hen), R.raw.ic_filled_loading_fail);
                return null;
            }
        };
        ((dz0.w6) f5Var).getClass();
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        kotlin.jvm.internal.o.g(context, "context");
        ma5.g gVarJ = new g32.g(strF, sessionId).j();
        gVarJ.K(new dz0.u5(lVar));
        if (context instanceof MMActivity) {
            gVarJ.m((c65.b) context);
        }
    }

    public final void P6() {
        Intent intent = new Intent();
        intent.putExtra("showShare", false);
        if (!com.tencent.mm.storage.d3.T3(this.f185487o)) {
            if (com.tencent.mm.storage.d3.O3(this.f185487o)) {
                intent.putExtra("rawUrl", String.format(p2.f196340a, 61));
            } else if (com.tencent.mm.storage.d3.x4(this.f185487o)) {
                ((b54.x) ((s44.w0) bv4.n0.c(s44.w0.class))).sa(this.f185487o, com.tencent.mm.plugin.appbrand.jsapi.audio.e0.CTRL_INDEX);
                intent.putExtra("rawUrl", String.format(p2.f196340a, 76));
            } else {
                intent.putExtra("rawUrl", String.format(p2.f196340a, 39));
            }
            intent.putExtra("k_username", this.f185487o);
            oq4.l.j(this, "webview", ".ui.tools.WebViewUI", intent, null);
            return;
        }
        cw2.m0 m0Var = (cw2.m0) bv4.n0.c(cw2.m0.class);
        AppCompatActivity context = getContext();
        String sessionId = this.f185487o;
        m0Var.getClass();
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        ow2.e eVar = (ow2.e) ((ow2.h) ((dw2.e0) bv4.n0.c(dw2.e0.class))).da(sessionId);
        String strE0 = eVar.E0();
        intent.putExtra("k_username", strE0);
        String KExposeGameLifeUrl = p2.f196342c;
        kotlin.jvm.internal.o.f(KExposeGameLifeUrl, "KExposeGameLifeUrl");
        String str = String.format(KExposeGameLifeUrl, Arrays.copyOf(new Object[]{39}, 1));
        kotlin.jvm.internal.o.f(str, "format(...)");
        intent.putExtra("rawUrl", str);
        oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
        cw2.m0.Ma(m0Var, 8, 40L, eVar.D0(), eVar.y0(), strE0, null, null, null, 224, null);
    }

    public final void Q6(boolean z16) {
        boolean zO3 = com.tencent.mm.storage.d3.O3(this.f185487o);
        boolean zX4 = com.tencent.mm.storage.d3.x4(this.f185487o);
        ((com.tencent.mm.ui.base.preference.h0) this.f185480e).m("room_accept_message", true ^ (zO3 || zX4));
        if (zO3 || zX4) {
            CheckBoxPreference checkBoxPreference = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) this.f185480e).h("room_accept_message");
            checkBoxPreference.R(R.string.axr);
            checkBoxPreference.W(z16);
            checkBoxPreference.f186195v = false;
            ((com.tencent.mm.ui.base.preference.h0) this.f185480e).notifyDataSetChanged();
        }
    }

    public void R6() {
        this.f185481f = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(this.f185487o, true);
        ((um.z0) component(um.z0.class)).f374181d = this.f185481f;
    }

    public final void S6() throws Resources.NotFoundException {
        boolean zMa;
        this.f185485m = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) this.f185480e).h("force_notify");
        if (com.tencent.mm.storage.d3.d4(this.f185481f.h1()) || nt0.w1.K(this.f185481f.h1()) || com.tencent.mm.storage.d3.g4(this.f185481f.h1())) {
            ((com.tencent.mm.ui.base.preference.h0) this.f185480e).m("force_notify", true);
            return;
        }
        long jDa = ((xr2.l0) ((vr2.e) bv4.n0.c(vr2.e.class))).da(this.f185481f.h1());
        vr2.e eVar = (vr2.e) bv4.n0.c(vr2.e.class);
        String username = this.f185481f.h1();
        xr2.l0 l0Var = (xr2.l0) eVar;
        l0Var.getClass();
        kotlin.jvm.internal.o.g(username, "username");
        try {
            zMa = l0Var.ma(username.concat("@wxcontact"));
        } catch (Exception unused) {
            zMa = false;
        }
        this.f185485m.W(zMa);
        this.f185485m.Z(zMa);
        if (this.f185485m.V()) {
            this.f185485m.P(getResources().getString(R.string.feu, new SimpleDateFormat("HH:mm").format(new Date(jDa))));
        } else {
            this.f185485m.P(null);
            setTitleMuteIconVisibility(nt0.b2.N(this.f185481f) ? 0 : 8);
        }
        if (this.f185486n == null) {
            this.f185486n = getSharedPreferences(getPackageName() + "_preferences", 0);
        }
        this.f185486n.edit().putBoolean("force_notify", this.f185485m.V()).commit();
        ((com.tencent.mm.ui.base.preference.h0) this.f185480e).notifyDataSetChanged();
    }

    public final void T6() {
        if (com.tencent.mm.storage.d3.O3(this.f185487o) || com.tencent.mm.storage.d3.T3(this.f185487o) || com.tencent.mm.storage.d3.x4(this.f185487o)) {
            ((com.tencent.mm.ui.base.preference.h0) this.f185480e).m(this.f185484i.f186190q, true);
            return;
        }
        if (this.f185486n == null) {
            this.f185486n = getSharedPreferences(getPackageName() + "_preferences", 0);
        }
        boolean zN = nt0.b2.N(this.f185481f);
        this.f185488p = zN;
        String string = zN ? getResources().getString(R.string.blb) : "";
        AppCompatActivity activity = getContext();
        kotlin.jvm.internal.o.g(activity, "activity");
        ((dw4.e1) d05.z.f207384a.a(activity).a(dw4.e1.class)).setValue("is_mute", string);
        if (this.f185488p) {
            setTitleMuteIconVisibility(0);
            if (this.f185484i != null) {
                this.f185486n.edit().putBoolean("room_notify_new_msg", true).commit();
            }
        } else {
            setTitleMuteIconVisibility(8);
            if (this.f185484i != null) {
                this.f185486n.edit().putBoolean("room_notify_new_msg", false).commit();
            }
        }
        if (!com.tencent.mm.storage.d3.G3(this.f185487o)) {
            ((um.z0) component(um.z0.class)).M3(true ^ this.f185488p);
        }
        ((um.z0) component(um.z0.class)).P3(this.f185488p);
        ((com.tencent.mm.ui.base.preference.h0) this.f185480e).notifyDataSetChanged();
    }

    public final void U6() {
        String str;
        this.f185494v = new hi(this);
        LinkedList<String> linkedList = new LinkedList();
        linkedList.add(this.f185487o);
        s44.w0 w0Var = (s44.w0) bv4.n0.c(s44.w0.class);
        s44.v0 v0Var = this.f185494v;
        b54.x xVar = (b54.x) w0Var;
        xVar.getClass();
        Objects.toString(linkedList);
        Objects.toString(v0Var);
        LinkedList linkedList2 = new LinkedList();
        for (String str2 : linkedList) {
            b64.r rVarDa = xVar.da(str2);
            if (rVarDa != null && (str = rVarDa.field_userName) != null) {
                linkedList2.add(new oh5.l(str2, str));
            }
        }
        w44.a aVar = new w44.a(linkedList2, true);
        com.tencent.mm.modelbase.s1 s1VarD = rg0.j1.d();
        kotlin.jvm.internal.o.f(s1VarD, "getNetSceneQueue(...)");
        z44.a.a(s1VarD, aVar, this, new b54.t(aVar, v0Var));
    }

    @Override // wv0.a
    public void V1(String str, String str2, String str3) {
        ContactListExpandPreference contactListExpandPreference;
        if (!str.equals(this.f185487o) || (contactListExpandPreference = this.f185483h) == null) {
            return;
        }
        contactListExpandPreference.E();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public com.tencent.mm.ui.base.preference.h0 createAdapter(SharedPreferences sharedPreferences) {
        return new com.tencent.mm.ui.base.preference.b(this, getListView(), sharedPreferences);
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public View getBottomView() {
        if (!com.tencent.mm.storage.d3.O3(getIntent().getStringExtra("Single_Chat_Talker"))) {
            return null;
        }
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        View viewInflate = ad.b(context).inflate(R.layout.e6n, (ViewGroup) null);
        viewInflate.findViewById(R.id.t4j).setOnClickListener(new uv(context));
        return viewInflate;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.f50437bk;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        if (this.f185481f == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SingleChatInfoUI", "[initView] contact is null!", null);
            finish();
        }
        this.f185480e = getPreferenceScreen();
        if (com.tencent.mm.storage.d3.O3(this.f185487o)) {
            setMMTitle(getString(R.string.i79));
        } else {
            setMMTitle(getString(R.string.i78));
        }
        ContactListExpandPreference contactListExpandPreference = (ContactListExpandPreference) ((com.tencent.mm.ui.base.preference.h0) this.f185480e).h("roominfo_contact_anchor");
        this.f185483h = contactListExpandPreference;
        contactListExpandPreference.Y(this.f185480e, contactListExpandPreference.f186190q);
        ContactListExpandPreference contactListExpandPreference2 = this.f185483h;
        contactListExpandPreference2.a0(true);
        contactListExpandPreference2.b0(false);
        if (this.f185483h != null) {
            LinkedList linkedList = new LinkedList();
            linkedList.add(this.f185487o);
            this.f185483h.W(this.f185487o, linkedList, true);
            ListView listView = getListView();
            com.tencent.mm.pluginsdk.ui.b0 b0Var = this.f185493u;
            listView.setOnScrollListener(b0Var);
            ContactListExpandPreference contactListExpandPreference3 = this.f185483h;
            zw.f fVar = contactListExpandPreference3.L;
            if (fVar != null) {
                ((xp4.t1) fVar).f426119f.f426148v = b0Var;
            }
            contactListExpandPreference3.f0(new li(this));
        }
        setBackBtn(new mi(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i17 == -1 && i16 == 2 && i17 == -1) {
            finish();
        }
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ((xr2.l0) ((vr2.e) bv4.n0.c(vr2.e.class))).getClass();
        zr2.a.f447209d.add(this.f185495w);
        if (wv0.l.a() != null) {
            ((u34.t) wv0.l.a()).a(this);
        }
        this.f185487o = getIntent().getStringExtra("Single_Chat_Talker");
        this.f185491s = getIntent().getBooleanExtra("fromChatting", false);
        R6();
        if (this.f185481f == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SingleChatInfoUI", "contact is null! talker:%s", this.f185487o);
            finish();
            return;
        }
        getPackageName();
        initView();
        ((xr2.c0) ((e10.q) bv4.n0.c(e10.q.class))).fa(this.f185481f.h1(), 3, nt0.kc.c() / 1000);
        if (com.tencent.mm.storage.d3.T3(this.f185487o)) {
            cw2.m0 m0Var = (cw2.m0) bv4.n0.c(cw2.m0.class);
            AppCompatActivity context = getContext();
            String str = this.f185487o;
            bi biVar = new bi(this);
            m0Var.getClass();
            if (context != null) {
                GameLifeSessionStruct gameLifeSessionStruct = new GameLifeSessionStruct();
                gameLifeSessionStruct.f55504d = 4L;
                gameLifeSessionStruct.f55505e = 0L;
                gameLifeSessionStruct.f55506f = 0L;
                gameLifeSessionStruct.f55507g = 1L;
                gameLifeSessionStruct.f55508h = 301L;
                gameLifeSessionStruct.k();
                com.tencent.mm.ui.widget.dialog.r3 r3VarG = com.tencent.mm.ui.widget.dialog.r3.g(context, context.getResources().getString(R.string.f46576zq), true, 3, null);
                r3VarG.show();
                hw2.m mVarGa = ((hw2.x) ((dw2.y) bv4.n0.c(dw2.y.class))).ga(((ow2.h) ((dw2.e0) bv4.n0.c(dw2.e0.class))).fa(str));
                String strY0 = mVarGa.y0();
                if (mVarGa.field_accountType <= 0) {
                    co.a.makeText(context, R.string.fq9, 0).show();
                } else {
                    ((hw2.x) ((dw2.y) bv4.n0.c(dw2.y.class))).ma(strY0, new cw2.y(r3VarG, biVar, context));
                }
            }
        }
        if (com.tencent.mm.storage.d3.O3(this.f185487o)) {
            ((com.tencent.mm.ui.base.preference.h0) this.f185480e).m("room_placed_to_the_top", true);
            this.f185492t = new ii(this);
            LinkedList linkedList = new LinkedList();
            wa2 wa2Var = new wa2();
            ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).getClass();
            com.tencent.mm.plugin.finder.service.m4 m4Var = com.tencent.mm.plugin.finder.service.m4.f118706a;
            String strH = m4Var.h(this.f185487o);
            ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).getClass();
            String strF = m4Var.f(this.f185487o);
            if (com.tencent.mm.storage.d3.L3(strF)) {
                wa2Var.set(0, 1);
            } else if (com.tencent.mm.storage.d3.M3(strF)) {
                wa2Var.set(0, 3);
            } else {
                wa2Var.set(0, 2);
            }
            wa2Var.set(2, this.f185487o);
            wa2Var.set(1, strH);
            linkedList.add(wa2Var);
            ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).getClass();
            pp2.s9 s9Var = this.f185492t;
            com.tencent.mm.plugin.finder.service.n4 n4Var = com.tencent.mm.plugin.finder.service.n4.f118716d;
            com.tencent.mm.plugin.finder.service.n4.f118717e = s9Var;
            rg0.j1.d().a(6218, n4Var);
            rg0.j1.d().g(new g32.i6(linkedList));
            ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).getClass();
            String strH2 = m4Var.h(this.f185487o);
            pp2.i9 i9Var = (pp2.i9) bv4.n0.c(pp2.i9.class);
            long j16 = com.tencent.mm.storage.d3.L3(strH2) ? 1L : 2L;
            String talkUserName = this.f185487o;
            if (talkUserName == null) {
                talkUserName = "";
            }
            ((dz0.a8) i9Var).getClass();
            kotlin.jvm.internal.o.g(talkUserName, "talkUserName");
            fk2.o oVar = fk2.p.f230537d;
            oVar.getClass();
            oVar.f230505a = j16;
            oVar.f230506b = talkUserName;
            oVar.f230507c = strH2;
            oVar.f230508d = String.valueOf(nt0.kc.c());
            ((com.tencent.mm.ui.base.preference.h0) this.f185480e).h("room_clear_chatting_history").R(R.string.i47);
        }
        if (com.tencent.mm.storage.d3.x4(this.f185487o)) {
            U6();
        }
        if (com.tencent.mm.storage.d3.K3(this.f185481f.h1())) {
            U6();
        }
        if (com.tencent.mm.storage.d3.G3(this.f185481f.h1())) {
            int intExtra = getIntent().getIntExtra("chat_from_scene", 0);
            String stringExtra = getIntent().getStringExtra("chat_session");
            HashMap map = new HashMap();
            qq1.c cVar = qq1.c.MainUI;
            map.put("page_id", 50180);
            map.put("page_name", "yuanbao_chat_setting");
            map.put("chat_name", this.f185481f.h1());
            map.put("enter_sessionid", stringExtra);
            map.put("enter_type", Integer.valueOf(bw.f0.a(intExtra)));
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).lc("session_in", map, 34004);
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        ((xr2.l0) ((vr2.e) bv4.n0.c(vr2.e.class))).getClass();
        zr2.a.f447209d.remove(this.f185495w);
        h15.a.b();
        if (wv0.l.a() != null) {
            ((u34.t) wv0.l.a()).f(this);
        }
        super.onDestroy();
        ((dz0.a8) ((pp2.i9) bv4.n0.c(pp2.i9.class))).da(getContext(), 0, 0);
        al2 al2VarAa = ((dz0.a8) ((pp2.i9) bv4.n0.c(pp2.i9.class))).aa(getContext());
        ((dz0.a8) ((pp2.i9) bv4.n0.c(pp2.i9.class))).getClass();
        fk2.p pVar = fk2.p.f230534a;
        fk2.o oVar = fk2.p.f230537d;
        oVar.getClass();
        FinderChatProfileStruct finderChatProfileStruct = new FinderChatProfileStruct();
        if (al2VarAa != null) {
            String string = al2VarAa.getString(0);
            if (string == null) {
                string = "";
            }
            finderChatProfileStruct.f53770d = finderChatProfileStruct.b("sessionid", string, true);
            String string2 = al2VarAa.getString(2);
            if (string2 == null) {
                string2 = "";
            }
            finderChatProfileStruct.f53771e = finderChatProfileStruct.b("clicktabcontextid", string2, true);
        }
        String str = finderChatProfileStruct.f53770d;
        if (str == null) {
            str = "";
        }
        finderChatProfileStruct.f53770d = finderChatProfileStruct.b("sessionid", str, true);
        String str2 = finderChatProfileStruct.f53771e;
        if (str2 == null) {
            str2 = "";
        }
        finderChatProfileStruct.f53771e = finderChatProfileStruct.b("clicktabcontextid", str2, true);
        finderChatProfileStruct.f53772f = finderChatProfileStruct.b("chatSessionid", oVar.f230508d, true);
        finderChatProfileStruct.f53773g = oVar.f230505a;
        finderChatProfileStruct.f53774h = finderChatProfileStruct.b("chatName", oVar.f230506b, true);
        finderChatProfileStruct.f53775i = finderChatProfileStruct.b("talkerUsername", oVar.f230507c, true);
        finderChatProfileStruct.f53776j = oVar.f230512h;
        finderChatProfileStruct.f53777k = oVar.f230509e;
        finderChatProfileStruct.f53778l = oVar.f230511g;
        finderChatProfileStruct.f53779m = oVar.f230510f;
        finderChatProfileStruct.k();
        fk2.p.a(pVar, "RecordFinderChatProfile", finderChatProfileStruct);
        oVar.f230505a = 0L;
        oVar.f230506b = "";
        oVar.f230507c = "";
        oVar.f230509e = 0L;
        oVar.f230510f = 0L;
        oVar.f230511g = 0L;
        oVar.f230512h = 0L;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x048d  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x048f  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x04b4  */
    @Override // com.tencent.mm.ui.base.preference.MMPreference
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r r26, com.tencent.mm.ui.base.preference.Preference r27) throws java.lang.ClassNotFoundException {
        /*
            Method dump skipped, instructions count: 2010
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.SingleChatInfoUI.onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r, com.tencent.mm.ui.base.preference.Preference):boolean");
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() throws Resources.NotFoundException {
        com.tencent.mm.storage.d3 d3Var;
        R6();
        com.tencent.mm.storage.d3 d3Var2 = this.f185481f;
        boolean z16 = false;
        if (d3Var2 != null && d3Var2.L0() == 1) {
            this.f185483h.a0(false);
        }
        if (!com.tencent.mm.ui.contact.h5.f() && (d3Var = this.f185481f) != null && com.tencent.mm.storage.d3.d4(d3Var.h1())) {
            this.f185483h.a0(false);
        }
        this.f185484i = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) this.f185480e).h("room_notify_new_msg");
        ((um.z0) component(um.z0.class)).M3(true);
        if (this.f185486n == null) {
            this.f185486n = getSharedPreferences(getPackageName() + "_preferences", 0);
        }
        if (this.f185481f != null) {
            ((com.tencent.mm.ui.base.preference.h0) this.f185480e).m("force_notify", !r4.u2());
            ((com.tencent.mm.ui.base.preference.h0) this.f185480e).m("room_del_chatting", this.f185481f.u2());
            this.f185488p = nt0.b2.N(this.f185481f);
            this.f185486n.edit().putBoolean("room_notify_new_msg", this.f185488p).commit();
        } else {
            ((com.tencent.mm.ui.base.preference.h0) this.f185480e).m("force_notify", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f185480e).m("room_del_chatting", true);
            this.f185486n.edit().putBoolean("room_notify_new_msg", false).commit();
            this.f185488p = false;
        }
        ((um.z0) component(um.z0.class)).N3();
        if (com.tencent.mm.storage.d3.O3(this.f185487o)) {
            ((com.tencent.mm.ui.base.preference.h0) this.f185480e).m("room_search_chatting_content", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f185480e).m("force_notify", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f185480e).m("room_set_chatting_background", true);
        }
        if (com.tencent.mm.storage.d3.x4(this.f185487o)) {
            ((com.tencent.mm.ui.base.preference.h0) this.f185480e).m("room_search_chatting_content", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f185480e).m("force_notify", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f185480e).m("room_set_chatting_background", true);
        }
        if (com.tencent.mm.storage.d3.G3(this.f185487o)) {
            ((com.tencent.mm.ui.base.preference.h0) this.f185480e).m("room_set_to_conv_box", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f185480e).m("room_accept_message", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f185480e).m("force_notify", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f185480e).m("room_set_chatting_background", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f185480e).m("room_add_blacklist", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f185480e).m("room_expose", true);
            ContactListExpandPreference contactListExpandPreference = this.f185483h;
            contactListExpandPreference.a0(false);
            contactListExpandPreference.b0(false);
        }
        ((com.tencent.mm.storage.k8) nt0.n8.b().v()).F4(this.f185487o);
        boolean zU2 = this.f185481f.u2();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SingleChatInfoUI", "initSingleView() called isContact:%s", Boolean.valueOf(zU2));
        if (!zU2) {
            this.f185483h.a0(false);
        }
        ((com.tencent.mm.ui.base.preference.h0) this.f185480e).notifyDataSetChanged();
        if (com.tencent.mm.storage.d3.T3(this.f185487o)) {
            ((com.tencent.mm.ui.base.preference.h0) this.f185480e).m("room_search_chatting_content", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f185480e).m("room_set_chatting_background", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f185480e).m("room_placed_to_the_top", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f185480e).m("force_notify", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f185480e).m("seperate_line_between_force_notify_and_background", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f185480e).m("seperate_line_between_background_and_clear_history", true);
        } else {
            ((com.tencent.mm.ui.base.preference.h0) this.f185480e).m("room_add_blacklist", true);
        }
        com.tencent.mm.storage.d3 d3Var3 = this.f185481f;
        if (d3Var3 == null || !com.tencent.mm.storage.d3.g4(d3Var3.h1())) {
            ((com.tencent.mm.ui.base.preference.h0) this.f185480e).m("close_chat", true);
            com.tencent.mm.ui.base.preference.r rVar = this.f185480e;
            com.tencent.mm.storage.d3 d3Var4 = this.f185481f;
            ((com.tencent.mm.ui.base.preference.h0) rVar).m("room_del_chatting", d3Var4 == null || d3Var4.u2());
        } else {
            ((com.tencent.mm.ui.base.preference.h0) this.f185480e).m("room_placed_to_the_top", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f185480e).m("force_notify", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f185480e).m("seperate_line_between_force_notify_and_background", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f185480e).m("room_set_chatting_background", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f185480e).m("room_notify_new_msg", false);
            ((com.tencent.mm.ui.base.preference.h0) this.f185480e).m("close_chat", false);
            ((com.tencent.mm.ui.base.preference.h0) this.f185480e).m("room_del_chatting", true);
        }
        if (com.tencent.mm.storage.d3.x4(this.f185487o)) {
            ((com.tencent.mm.ui.base.preference.h0) this.f185480e).m("room_placed_to_the_top", true);
        }
        if (com.tencent.mm.storage.d3.K3(this.f185481f.h1())) {
            ((com.tencent.mm.ui.base.preference.h0) this.f185480e).m("room_expose", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f185480e).m("force_notify", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f185480e).m("room_notify_new_msg", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f185480e).m("room_set_to_conv_box", true);
            this.f185483h.a0(false);
        }
        T6();
        if (this.f185483h != null) {
            LinkedList linkedList = new LinkedList();
            linkedList.add(this.f185487o);
            this.f185483h.W(this.f185487o, linkedList, true);
            if (com.tencent.mm.storage.d3.O3(this.f185487o)) {
                this.f185483h.a0(false);
                this.f185483h.b0(false);
            }
            if (com.tencent.mm.storage.d3.x4(this.f185487o)) {
                this.f185483h.a0(false);
                this.f185483h.b0(false);
            }
            if (com.tencent.mm.storage.d3.T3(this.f185487o)) {
                this.f185483h.a0(false);
                this.f185483h.b0(false);
            }
            this.f185483h.c0(true);
            if (com.tencent.mm.storage.d3.g4(this.f185487o)) {
                this.f185483h.a0(false);
                this.f185483h.b0(false);
                this.f185483h.c0(false);
            }
        }
        boolean zO3 = com.tencent.mm.storage.d3.O3(this.f185487o);
        boolean zX4 = com.tencent.mm.storage.d3.x4(this.f185487o);
        ((com.tencent.mm.ui.base.preference.h0) this.f185480e).m("room_accept_message", !(zO3 || zX4));
        if (zO3) {
            Q6(((rc0) ((oh5.n) ((com.tencent.mm.plugin.finder.service.t1) ((pp2.i5) bv4.n0.c(pp2.i5.class))).f118765d).getValue()).R0(this.f185487o).field_rejectMsg == 1);
        }
        if (zX4) {
            b64.r rVarDa = ((b54.x) ((s44.w0) bv4.n0.c(s44.w0.class))).da(this.f185487o);
            if (rVarDa != null && rVarDa.field_block == 1) {
                z16 = true;
            }
            Q6(z16);
        }
        S6();
        ((com.tencent.mm.ui.base.preference.h0) this.f185480e).notifyDataSetChanged();
        super.onResume();
        if (this.f185496x) {
            return;
        }
        String stringExtra = getIntent().getStringExtra("need_matte_high_light_item");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
            int iO = ((com.tencent.mm.ui.base.preference.h0) this.f185480e).o(stringExtra);
            setSelection(iO - 3);
            new com.tencent.mm.sdk.platformtools.q3().postDelayed(new ki(this, iO), 10L);
        }
        this.f185496x = true;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(dw4.e1.class);
        hashSet.add(um.z0.class);
    }
}
