package com.tencent.mm.plugin.profile.ui.tab;

import android.content.Intent;
import android.os.Bundle;
import android.util.ArrayMap;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.tencent.mm.R;
import com.tencent.mm.app.f7;
import com.tencent.mm.autogen.events.ExDeviceCheckDeviceIsBoundEvent;
import com.tencent.mm.autogen.events.ReportAdClickEvent;
import com.tencent.mm.modelsns.SnsAdClick;
import com.tencent.mm.plugin.profile.ui.ContactInfoUI;
import com.tencent.mm.plugin.profile.ui.DialogContactInfoUI;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.qqmusic.mediaplayer.PlayerException;
import com.tencent.thumbplayer.core.common.TPCodecParamers;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import dl.h5;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import nt0.n8;
import vj.r6;
import vj.w6;
import wq4.el;
import wq4.fl;
import wq4.hk;

/* loaded from: classes7.dex */
public class v implements com.tencent.mm.modelbase.u0 {
    public static long Q;
    public String A;
    public String B;
    public int C;
    public long D;
    public vj.n E;
    public AppBarLayout F;
    public ContactWidgetActionLiveBar G;
    public k0 H;
    public Bundle I;

    /* renamed from: J */
    public View f145367J;
    public com.tencent.mm.storage.d3 K;
    public sj1.q M;
    public IListener N;
    public long P;

    /* renamed from: g */
    public final MMActivity f145371g;

    /* renamed from: h */
    public final View f145372h;

    /* renamed from: i */
    public final k4 f145373i;

    /* renamed from: m */
    public com.tencent.mm.storage.d3 f145374m;

    /* renamed from: n */
    public String f145375n;

    /* renamed from: o */
    public vj.o f145376o;

    /* renamed from: p */
    public hk f145377p;

    /* renamed from: r */
    public v2 f145379r;

    /* renamed from: s */
    public SnsAdClick f145380s;

    /* renamed from: t */
    public u f145381t;

    /* renamed from: u */
    public com.tencent.mm.ui.widget.dialog.r3 f145382u;

    /* renamed from: v */
    public int f145383v;

    /* renamed from: w */
    public boolean f145384w;

    /* renamed from: y */
    public String f145386y;

    /* renamed from: z */
    public String f145387z;

    /* renamed from: d */
    public boolean f145368d = false;

    /* renamed from: e */
    public boolean f145369e = false;

    /* renamed from: f */
    public String f145370f = "";

    /* renamed from: q */
    public String f145378q = null;

    /* renamed from: x */
    public boolean f145385x = false;
    public int L = 0;

    public v(MMActivity mMActivity, View view, k4 k4Var) {
        this.f145380s = null;
        this.B = "";
        this.C = 0;
        d0 d0Var = new d0(this);
        this.M = null;
        this.N = null;
        this.P = 0L;
        this.f145372h = view;
        this.f145371g = mMActivity;
        this.f145373i = k4Var;
        this.f145379r = new v2(view, mMActivity, d0Var, this);
        if (this.G == null) {
            this.G = new ContactWidgetActionLiveBar(mMActivity);
            View viewJ = mMActivity.getController().F.j();
            if (viewJ instanceof LinearLayout) {
                ((LinearLayout) viewJ).addView(this.G);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.G.getLayoutParams();
                layoutParams.width = -2;
                layoutParams.weight = 1.0f;
                layoutParams.gravity = 17;
                this.G.setLayoutParams(layoutParams);
            } else if (viewJ instanceof RelativeLayout) {
                ((RelativeLayout) viewJ).addView(this.G);
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.G.getLayoutParams();
                layoutParams2.width = -2;
                layoutParams2.addRule(13);
                this.G.setLayoutParams(layoutParams2);
            }
        }
        this.F = (AppBarLayout) view.findViewById(R.id.am8);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(this.G, "living_label_profile_header_view");
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(this.G, 40, 26236);
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put("live_id", "");
        arrayMap.put("finder_username", "");
        arrayMap.put("feed_id", "");
        ((mz.m) ((nz.q) bv4.n0.c(nz.q.class))).getClass();
        arrayMap.put("comment_scene", ex1.a.f224471n);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Xd(this.G, arrayMap);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).da(this.G, new z(this));
        this.F.a(new y(this));
        this.f145380s = (SnsAdClick) mMActivity.getIntent().getParcelableExtra("KSnsAdTag");
        this.A = mMActivity.getIntent().getStringExtra("key_add_contact_report_info");
        this.C = mMActivity.getIntent().getIntExtra("add_more_friend_search_scene", 0);
        Bundle bundleExtra = mMActivity.getIntent().getBundleExtra("Contact_Ext_Args");
        this.I = bundleExtra;
        if (bundleExtra != null) {
            this.B = bundleExtra.getString("Contact_Ext_Args_Search_Click_Id", "");
        }
        this.D = System.currentTimeMillis();
        mMActivity.getIntent().getIntExtra("KOpenArticleSceneFromScene", 10000);
        mMActivity.getIntent().getIntExtra("biz_profile_tab_type", 0);
    }

    public static void a(v vVar) {
        vVar.getClass();
        String strH = ((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).h(vVar.f145378q);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - vVar.P >= 1000) {
            vVar.P = jCurrentTimeMillis;
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(23044, 1, vVar.f145378q, Integer.valueOf(vVar.f145383v), Integer.valueOf(com.tencent.mm.storage.i1.f183472b), strH, Integer.valueOf(((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).i(vVar.f145378q)), 1, "");
        }
        vVar.G.setOnClickListener(new a0(vVar, strH));
        if (!(!x8.K0(strH))) {
            vVar.G.setVisibility(8);
        } else {
            vVar.G.setVisibility(0);
            vVar.f145371g.setMMTitle("");
        }
    }

    public boolean b() {
        MMActivity mMActivity = this.f145371g;
        if (mMActivity.getIntent() == null) {
            return false;
        }
        String stringExtra = mMActivity.getIntent().getStringExtra(TPDownloadProxyEnum.USER_DEVICE_ID);
        String stringExtra2 = mMActivity.getIntent().getStringExtra("device_type");
        ExDeviceCheckDeviceIsBoundEvent exDeviceCheckDeviceIsBoundEvent = new ExDeviceCheckDeviceIsBoundEvent();
        h5 h5Var = exDeviceCheckDeviceIsBoundEvent.f51467g;
        h5Var.f212995b = stringExtra;
        h5Var.f212994a = stringExtra2;
        exDeviceCheckDeviceIsBoundEvent.e();
        return exDeviceCheckDeviceIsBoundEvent.f51468h.f213129a;
    }

    /* JADX WARN: Removed duplicated region for block: B:160:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0295  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c() throws java.io.UnsupportedEncodingException {
        /*
            Method dump skipped, instructions count: 728
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.profile.ui.tab.v.c():void");
    }

    public void d(oh5.l lVar) {
        if (this.f145380s != null) {
            ReportAdClickEvent reportAdClickEvent = new ReportAdClickEvent();
            SnsAdClick snsAdClick = this.f145380s;
            snsAdClick.f67323g = 5;
            reportAdClickEvent.f52027g.f214493a = snsAdClick;
            reportAdClickEvent.e();
        }
        Intent intent = new Intent();
        MMActivity mMActivity = this.f145371g;
        if (mMActivity.getIntent().getBooleanExtra("key_start_biz_profile_from_app_brand_profile", false)) {
            intent.setFlags(268435456);
        }
        intent.putExtra("chat_from_scene", mMActivity.getIntent().getIntExtra("chat_from_scene", 0));
        intent.putExtra("KOpenArticleSceneFromScene", 126);
        intent.putExtra("specific_chat_from_scene", 5);
        intent.putExtra("uinserve_search_click_id", mMActivity.getIntent().getBundleExtra("Contact_Ext_Args") != null ? mMActivity.getIntent().getBundleExtra("Contact_Ext_Args").getString("Contact_Ext_Args_Search_Click_Id", "") : "");
        if (this.f145384w) {
            intent.putExtra("Chat_User", this.f145374m.h1());
            intent.putExtra("Chat_Mode", 1);
            mMActivity.setResult(-1, intent);
        } else {
            intent.putExtra("Chat_User", this.f145374m.h1());
            intent.putExtra("Chat_Mode", 1);
            intent.putExtra("finish_direct", true);
            if (lVar != null) {
                intent.putExtra("extras_key_parent_index", ((Integer) lVar.f319907d).intValue());
                intent.putExtra("extras_key_sub_index", ((Integer) lVar.f319908e).intValue());
            }
            ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.h(intent, mMActivity);
        }
        h(5, null);
        fg3.g.b(this.f145374m.h1(), 300, this.f145383v, this.D, mMActivity.getIntent());
    }

    public void e() throws UnsupportedEncodingException {
        boolean z16 = this.f145385x;
        MMActivity mMActivity = this.f145371g;
        if (z16) {
            ((l44.a0) bv4.n0.c(l44.a0.class)).b8(mMActivity);
            com.tencent.mm.storage.d3 d3Var = this.f145374m;
            if (d3Var == null || d3Var.h1() == null) {
                return;
            }
            ((w6) rg0.j1.s(w6.class)).r3(7, this.f145374m.h1(), this.f145374m.S0());
            return;
        }
        if (((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).p()) {
            c();
        } else {
            ((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).L(mMActivity, new i0(this));
        }
        int i16 = this.C;
        if (i16 != 0) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11263, Integer.valueOf(i16), this.f145374m.h1());
        }
        fg3.g.b(this.f145374m.h1(), 200, this.f145383v, this.D, mMActivity.getIntent());
    }

    public void f() {
        r6 r6Var = (r6) bv4.n0.c(r6.class);
        vj.o oVar = this.f145376o;
        MMActivity mMActivity = this.f145371g;
        com.tencent.mm.storage.d3 d3Var = this.f145374m;
        g0 g0Var = new g0(this);
        int i16 = g() ? 4 : 0;
        ((f7) r6Var).getClass();
        com.tencent.mm.ui.tools.u0.b(oVar, mMActivity, d3Var, true, g0Var, i16);
        fg3.g.b(this.f145374m.h1(), 1000, this.f145383v, this.D, this.f145371g.getIntent());
    }

    public boolean g() {
        k0 k0Var = this.H;
        if (k0Var != null) {
            ContactInfoUI contactInfoUI = ((o3) k0Var).f145302a.f145141d;
            contactInfoUI.getClass();
            if (contactInfoUI instanceof DialogContactInfoUI) {
                return true;
            }
        }
        return false;
    }

    public final void h(int i16, String str) {
        int i17;
        String str2;
        Bundle bundle = this.I;
        if (bundle != null) {
            int i18 = this.f145383v;
            if (i18 == 39 || i18 == 56 || i18 == 35 || i18 == 87 || i18 == 88 || i18 == 89 || i18 == 85) {
                if (this.f145374m == null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactWidgetTabBizHeaderController", "contact is null.", null);
                    return;
                }
                String string = bundle.getString("Contact_Ext_Args_Search_Id");
                String string2 = this.I.getString("Contact_Ext_Args_Query_String");
                boolean z16 = x8.f182599a;
                if (string2 == null) {
                    string2 = "";
                }
                int i19 = this.I.getInt("Contact_Ext_Args_Index");
                int i26 = this.f145383v;
                if (i26 == 35) {
                    i17 = 1;
                } else if (i26 != 85) {
                    switch (i26) {
                        case 87:
                            i17 = 2;
                            break;
                        case TPCodecParamers.TP_PROFILE_H264_EXTENDED /* 88 */:
                            i17 = 3;
                            break;
                        case PlayerException.EXCEPTION_IN_CHECK_STATE /* 89 */:
                            i17 = 4;
                            break;
                        default:
                            i17 = 0;
                            break;
                    }
                } else {
                    i17 = 5;
                }
                String string3 = this.I.getString("Contact_Ext_Extra_Params");
                if (string3 == null) {
                    string3 = "";
                }
                StringBuilder sb6 = new StringBuilder();
                sb6.append(string2);
                sb6.append(",");
                sb6.append(i16);
                sb6.append(",");
                String strH1 = this.f145374m.h1();
                sb6.append(strH1 != null ? strH1 : "");
                sb6.append(",");
                sb6.append(i19);
                sb6.append(",");
                sb6.append(System.currentTimeMillis() / 1000);
                sb6.append(",");
                sb6.append(string);
                sb6.append(",");
                sb6.append(i17);
                String string4 = sb6.toString();
                if (x8.K0(str)) {
                    str2 = string4 + ",," + string3;
                } else {
                    str2 = string4 + "," + str.replaceAll(",", ".") + "," + string3;
                }
                com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(10866, str2 + "," + this.B + "," + System.currentTimeMillis());
            }
        }
    }

    public final void i(String str) {
        if (this.f145371g.getMMTitle().toString().equals(str)) {
            return;
        }
        ((rd5.t0) rd5.t0.f344539d).B(new e0(this, str));
    }

    public final void j() {
        com.tencent.mm.storage.d3 d3Var = this.f145374m;
        LinkedList linkedList = null;
        if (d3Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ContactWidgetTabBizHeaderController", "initView contact is null, return", null);
            return;
        }
        if (this.f145376o == null) {
            this.f145376o = bu0.z.b(d3Var.h1());
        }
        vj.o oVar = this.f145376o;
        if (oVar != null && !x8.K0(oVar.field_brandIconURL)) {
            this.f145375n = this.f145376o.field_brandIconURL;
        }
        v2 v2Var = this.f145379r;
        v2Var.f145398f = this.f145374m;
        v2Var.f145399g = this.f145376o;
        v2Var.f145401i = this.f145375n;
        v2Var.f145400h = this.f145377p;
        v2Var.getClass();
        v2 v2Var2 = this.f145379r;
        v2Var2.f145402j = this.K;
        v2Var2.s();
        this.f145372h.getViewTreeObserver().addOnPreDrawListener(new h0(this));
        hk hkVar = this.f145377p;
        synchronized (this) {
            if (hkVar != null) {
                fl flVar = hkVar.f400841r;
                if (flVar != null) {
                    linkedList = flVar.f399141e;
                }
            }
        }
        if (linkedList == null || linkedList.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            el elVar = (el) it.next();
            sj1.b0 b0Var = new sj1.b0();
            vj.o oVar2 = this.f145376o;
            b0Var.f356754e = oVar2 != null ? oVar2.field_appId : "";
            b0Var.f356750a = elVar.f398253f;
            b0Var.f356755f = elVar.f398251d;
            b0Var.f356756g = elVar.f398252e;
            b0Var.f356752c = 126;
            b0Var.f356753d = 6;
            arrayList.add(b0Var);
        }
        ((rj1.c1) ((sj1.f0) rg0.j1.s(sj1.f0.class))).f(arrayList, 32);
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f145382u;
        if (r3Var != null && r3Var.isShowing()) {
            this.f145382u.dismiss();
        }
        if (n1Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ContactWidgetTabBizHeaderController", "scene == null", null);
            return;
        }
        n8.e().s(n1Var.getType(), this);
        if (i16 != 0 || i17 != 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ContactWidgetTabBizHeaderController", "scene.getType() = %s", Integer.valueOf(n1Var.getType()));
            return;
        }
        n1Var.getType();
        if (n1Var.getType() == 536) {
            n8.e().s(536, this);
            j();
        }
    }
}
