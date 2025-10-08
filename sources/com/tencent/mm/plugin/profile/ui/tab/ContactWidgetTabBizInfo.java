package com.tencent.mm.plugin.profile.ui.tab;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import b45.u5;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.BizFinderLineStatusChangedEvent;
import com.tencent.mm.plugin.finder.biz.FinderBizProfileFragment;
import com.tencent.mm.plugin.profile.ui.ContactInfoUI;
import com.tencent.mm.plugin.profile.ui.DialogContactInfoUI;
import com.tencent.mm.plugin.profile.ui.tab.data.BizProfileDataFetcher;
import com.tencent.mm.plugin.profile.ui.tab.observer.BizProfileExtraOperateObserver;
import com.tencent.mm.plugin.profile.ui.tab.observer.BizProfileWidgetOperateObserver;
import com.tencent.mm.plugin.profile.ui.tab.ting.AudioFragmentStub;
import com.tencent.mm.plugin.profile.ui.tab.view.BizProfileTabLayout;
import com.tencent.mm.plugin.profile.ui.widget.BizProfileServiceInfoDrawer;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.xa;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import org.json.JSONException;
import pp2.ba;
import wq4.hk;
import wq4.i70;
import wq4.kl;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u000fB3\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u00a2\u0006\u0004\b\r\u0010\u000e\u00a8\u0006\u0010"}, d2 = {"Lcom/tencent/mm/plugin/profile/ui/tab/ContactWidgetTabBizInfo;", "Lvo4/b;", "Landroidx/lifecycle/x;", "Lcom/tencent/mm/plugin/profile/ui/ContactInfoUI;", "context", "", "brandIconUrl", "Lwq4/i70;", "customizedInfo", "", "enterTime", "", "bizFromScene", "<init>", "(Lcom/tencent/mm/plugin/profile/ui/ContactInfoUI;Ljava/lang/String;Lwq4/i70;JI)V", "com/tencent/mm/plugin/profile/ui/tab/w2", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class ContactWidgetTabBizInfo implements vo4.b, androidx.lifecycle.x {
    public w2 A;
    public BizProfileTabLayout B;
    public boolean C;
    public String D;
    public boolean E;
    public String F;
    public int G;
    public oh5.l H;
    public final oh5.g I;

    /* renamed from: J, reason: collision with root package name */
    public final oh5.g f145140J;
    public final oh5.g K;
    public final oh5.g L;
    public final oh5.g M;
    public final i3 N;
    public View P;
    public String Q;
    public final oh5.g R;
    public Fragment S;
    public BizProfileServiceInfoDrawer T;
    public final int U;
    public final int V;
    public final int W;
    public final int X;
    public final int Y;
    public final int Z;

    /* renamed from: d, reason: collision with root package name */
    public final ContactInfoUI f145141d;

    /* renamed from: e, reason: collision with root package name */
    public String f145142e;

    /* renamed from: f, reason: collision with root package name */
    public i70 f145143f;

    /* renamed from: g, reason: collision with root package name */
    public long f145144g;

    /* renamed from: h, reason: collision with root package name */
    public int f145145h;

    /* renamed from: i, reason: collision with root package name */
    public final List f145146i;

    /* renamed from: l1, reason: collision with root package name */
    public final int f145147l1;

    /* renamed from: m, reason: collision with root package name */
    public com.tencent.mm.storage.d3 f145148m;

    /* renamed from: n, reason: collision with root package name */
    public vj.o f145149n;

    /* renamed from: o, reason: collision with root package name */
    public int f145150o;

    /* renamed from: p, reason: collision with root package name */
    public hk f145151p;

    /* renamed from: p0, reason: collision with root package name */
    public final int f145152p0;

    /* renamed from: p1, reason: collision with root package name */
    public final String f145153p1;

    /* renamed from: q, reason: collision with root package name */
    public vj.n f145154q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f145155r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f145156s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f145157t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f145158u;

    /* renamed from: v, reason: collision with root package name */
    public final String f145159v;

    /* renamed from: w, reason: collision with root package name */
    public v f145160w;

    /* renamed from: x, reason: collision with root package name */
    public final List f145161x;

    /* renamed from: x0, reason: collision with root package name */
    public boolean f145162x0;

    /* renamed from: y, reason: collision with root package name */
    public final oh5.g f145163y;

    /* renamed from: y0, reason: collision with root package name */
    public ViewGroup f145164y0;

    /* renamed from: z, reason: collision with root package name */
    public ViewPager f145165z;

    public ContactWidgetTabBizInfo(ContactInfoUI context, String str, i70 i70Var, long j16, int i16) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f145141d = context;
        this.f145142e = str;
        this.f145143f = i70Var;
        this.f145144g = j16;
        this.f145145h = i16;
        ArrayList arrayList = new ArrayList();
        this.f145146i = arrayList;
        this.f145157t = true;
        this.f145159v = "crashFlag";
        this.f145161x = new ArrayList();
        this.f145163y = oh5.h.a(new q3(this));
        this.C = true;
        this.D = "";
        this.F = "";
        this.I = oh5.h.a(new y3(this));
        this.f145140J = oh5.h.a(new z3(this));
        this.K = oh5.h.a(new x3(this));
        this.L = oh5.h.a(new z2(this));
        this.M = oh5.h.a(new e3(this));
        this.N = new i3(this);
        arrayList.add(new BizProfileExtraOperateObserver());
        arrayList.add(new BizProfileWidgetOperateObserver(context));
        this.R = oh5.h.a(new f3(this));
        this.U = 2;
        this.V = 3;
        this.W = 4;
        this.X = 5;
        this.Y = 6;
        this.Z = 7;
        this.f145152p0 = 8;
        this.f145147l1 = 1;
        this.f145153p1 = "https://mp.weixin.qq.com/mp/infringement?username=%s&from=1#wechat_redirect";
    }

    public static final void a(ContactWidgetTabBizInfo contactWidgetTabBizInfo) {
        contactWidgetTabBizInfo.getClass();
        ContactInfoUI contactInfoUI = contactWidgetTabBizInfo.f145141d;
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) contactInfoUI, 1, false);
        i1Var.f198461i = new b3(contactWidgetTabBizInfo);
        i1Var.f198469q = new c3(contactWidgetTabBizInfo);
        i1Var.u();
        com.tencent.mm.storage.d3 d3Var = contactWidgetTabBizInfo.f145148m;
        fg3.g.b(d3Var != null ? d3Var.h1() : null, 600, contactWidgetTabBizInfo.f145150o, contactWidgetTabBizInfo.f145144g, contactInfoUI.getIntent());
    }

    public static final void d(ContactWidgetTabBizInfo contactWidgetTabBizInfo) {
        v vVar = contactWidgetTabBizInfo.f145160w;
        if (vVar != null) {
            if (!(vVar.f145369e & (!x8.K0(vVar.f145370f)))) {
                vVar = null;
            }
            if (vVar != null) {
                com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(contactWidgetTabBizInfo.f145141d);
                r1Var.g(vVar.f145370f);
                r1Var.n(contactWidgetTabBizInfo.f145141d.getString(R.string.ak7));
                r1Var.l(d3.f145187a);
                r1Var.o();
                return;
            }
        }
        com.tencent.mm.storage.d3 d3Var = contactWidgetTabBizInfo.f145148m;
        String strH1 = d3Var != null ? d3Var.h1() : null;
        ((sb0.e3) ((tb0.u0) bv4.n0.c(tb0.u0.class))).getClass();
        Intent intentA = mh4.l2.a();
        intentA.putExtra("ftsneedkeyboard", true);
        intentA.putExtra("ftsbizscene", 136);
        ((sb0.e3) ((tb0.u0) bv4.n0.c(tb0.u0.class))).getClass();
        Map mapB = mh4.l2.b(136, true, 0);
        HashMap map = (HashMap) mapB;
        map.put("userName", strH1);
        hk hkVar = contactWidgetTabBizInfo.f145151p;
        if (!x8.K0(hkVar != null ? hkVar.f400840q : null)) {
            hk hkVar2 = contactWidgetTabBizInfo.f145151p;
            map.put("thirdExtParam", hkVar2 != null ? hkVar2.f400840q : null);
        }
        intentA.putExtra("rawUrl", mh4.l2.e(mapB, 0));
        intentA.putExtra("key_load_js_without_delay", true);
        intentA.putExtra("ftsbizusername", strH1);
        if (contactWidgetTabBizInfo.h()) {
            intentA.putExtra(com.tencent.mm.ui.x2.f199145n, 33723);
            String str = com.tencent.mm.ui.x2.f199146o;
            byte[] bArrDecode = Base64.decode(m.f145284a.b(), 0);
            kotlin.jvm.internal.o.f(bArrDecode, "decode(...)");
            intentA.putStringArrayListExtra(str, ph5.c0.d(String.valueOf(x8.U(new String(bArrDecode, wk5.c.f393260a), 0L)), String.valueOf((Object) 0L), String.valueOf((Object) 0L), String.valueOf(502L), String.valueOf(0L)));
            intentA.addFlags(67108864);
            ((rd5.t0) rd5.t0.f344539d).j(new xf3.a(0L, "", 0L, 0L, 0L, 501L), 100L);
        } else {
            intentA.putExtra(com.tencent.mm.ui.x2.f199145n, 13307);
            String str2 = com.tencent.mm.ui.x2.f199146o;
            int i16 = contactWidgetTabBizInfo.f145150o;
            eg3.b bVarX0 = com.tencent.mm.plugin.profile.l1.da().x0(strH1);
            intentA.putStringArrayListExtra(str2, new fg3.e(strH1, com.tencent.mm.plugin.appbrand.jsapi.finder.s.CTRL_INDEX, bVarX0 != null ? bVarX0.field_decryptUserName : "", String.valueOf(com.tencent.mm.storage.i1.f183472b), i16));
            intentA.addFlags(67108864);
            fg3.g.e(strH1, com.tencent.mm.plugin.appbrand.jsapi.pay.n.CTRL_INDEX, contactWidgetTabBizInfo.f145144g, contactWidgetTabBizInfo.f145141d.getIntent(), contactWidgetTabBizInfo.i() ? 1 : 0, null);
        }
        intentA.putExtra("ftsInitToSearch", true);
        oq4.l.y(contactWidgetTabBizInfo.f145141d, intentA);
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x048c  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x049f  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x05a0  */
    @Override // vo4.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean R(com.tencent.mm.ui.base.preference.r r22, com.tencent.mm.storage.d3 r23, boolean r24, int r25) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1784
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.profile.ui.tab.ContactWidgetTabBizInfo.R(com.tencent.mm.ui.base.preference.r, com.tencent.mm.storage.d3, boolean, int):boolean");
    }

    @Override // vo4.a
    public boolean b(String str) {
        return true;
    }

    public final void e(hk hkVar) {
        kl klVar;
        if (h()) {
            return;
        }
        String strB = yy0.j1.b((hkVar == null || (klVar = hkVar.f400842s) == null) ? null : klVar.f403217d);
        AudioFragmentStub audioFragmentStub = new AudioFragmentStub();
        ((ArrayList) this.f145161x).add(audioFragmentStub);
        f().f145198p.observe(this.f145141d, new x2(this, audioFragmentStub, strB));
        BizProfileDataFetcher bizProfileDataFetcherF = f();
        kotlin.jvm.internal.o.d(strB);
        bizProfileDataFetcherF.d(strB, null, true);
    }

    public final BizProfileDataFetcher f() {
        return (BizProfileDataFetcher) ((oh5.n) this.K).getValue();
    }

    public final String g() {
        return (String) ((oh5.n) this.I).getValue();
    }

    public final boolean h() {
        return ((Boolean) ((oh5.n) this.f145163y).getValue()).booleanValue();
    }

    public final boolean i() {
        ContactInfoUI contactInfoUI = this.f145141d;
        return contactInfoUI.isFragmentMode() || (contactInfoUI instanceof DialogContactInfoUI);
    }

    public final void j() {
        vj.n nVar;
        com.tencent.mm.storage.d3 d3Var = this.f145148m;
        if (d3Var == null) {
            return;
        }
        vj.o oVarB = bu0.z.b(d3Var != null ? d3Var.h1() : null);
        this.f145154q = null;
        if ((oVarB == null || oVarB.K0(false) == null) && this.f145143f != null) {
            oVarB = new vj.o();
            com.tencent.mm.storage.d3 d3Var2 = this.f145148m;
            oVarB.field_username = d3Var2 != null ? d3Var2.h1() : null;
            i70 i70Var = this.f145143f;
            oVarB.field_brandFlag = i70Var != null ? i70Var.f401386d : 0;
            oVarB.field_brandIconURL = i70Var != null ? i70Var.f401389g : null;
            oVarB.field_brandInfo = i70Var != null ? i70Var.f401388f : null;
            oVarB.field_extInfo = i70Var != null ? i70Var.f401387e : null;
            oVarB.field_type = oVarB.K0(false).i();
        }
        if (oVarB == null) {
            return;
        }
        if (oVarB.field_brandInfo == null && oVarB.field_extInfo == null && this.f145143f != null) {
            com.tencent.mm.storage.d3 d3Var3 = this.f145148m;
            oVarB.field_username = d3Var3 != null ? d3Var3.h1() : null;
            i70 i70Var2 = this.f145143f;
            oVarB.field_brandFlag = i70Var2 != null ? i70Var2.f401386d : 0;
            oVarB.field_brandIconURL = i70Var2 != null ? i70Var2.f401389g : null;
            oVarB.field_brandInfo = i70Var2 != null ? i70Var2.f401388f : null;
            oVarB.field_extInfo = i70Var2 != null ? i70Var2.f401387e : null;
            oVarB.field_type = oVarB.K0(false).i();
        }
        this.f145149n = oVarB;
        oVarB.E0();
        vj.n nVarK0 = oVarB.K0(false);
        this.f145154q = nVarK0;
        if ((nVarK0 != null ? nVarK0.k() : null) != null) {
            vj.n nVar2 = this.f145154q;
            String strK = nVar2 != null ? nVar2.k() : null;
            if (!(strK == null || strK.length() == 0) || (nVar = this.f145154q) == null) {
                return;
            }
            nVar.k();
        }
    }

    public final void k(boolean z16, boolean z17) {
        if (z17 || z16 != this.f145162x0) {
            ContactInfoUI contactInfoUI = this.f145141d;
            contactInfoUI.getClass();
            if (contactInfoUI instanceof DialogContactInfoUI) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactWidgetTabBizInfo", "isDialogStyle", null);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactWidgetTabBizInfo", "updateActionBarMenu  return", null);
            this.f145162x0 = z16;
            contactInfoUI.removeAllOptionMenu();
            if (this.C || z16 || h()) {
                if (!this.f145156s && !h()) {
                    contactInfoUI.addIconOptionMenu(1, R.string.jzr, R.raw.actionbar_icon_dark_search, new c4(this));
                }
                contactInfoUI.addIconOptionMenu(0, R.string.b4l, R.raw.actionbar_icon_dark_more, new e4(this));
                return;
            }
            ContactInfoUI contactInfoUI2 = this.f145141d;
            contactInfoUI2.addTextOptionMenu(2, contactInfoUI2.getString(R.string.bbp), new f4(this), null, xa.GREEN);
            if (i()) {
                View view = this.P;
                if (view != null) {
                    view.post(new g4(this));
                } else {
                    kotlin.jvm.internal.o.o("contentView");
                    throw null;
                }
            }
        }
    }

    public final void l(Fragment fragment, boolean z16) throws Resources.NotFoundException {
        if (fragment == null || ((Number) ((oh5.n) this.L).getValue()).intValue() != 1) {
            return;
        }
        int iIndexOf = (z16 || !((Boolean) ((oh5.n) this.M).getValue()).booleanValue()) ? ((ArrayList) this.f145161x).indexOf(fragment) : 0;
        if (iIndexOf >= 0) {
            ViewPager viewPager = this.f145165z;
            if (viewPager != null) {
                viewPager.setCurrentItem(iIndexOf, false);
            } else {
                kotlin.jvm.internal.o.o("viewPager");
                throw null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m(boolean r17) {
        /*
            Method dump skipped, instructions count: 526
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.profile.ui.tab.ContactWidgetTabBizInfo.m(boolean):void");
    }

    @Override // vo4.a
    public void onActivityResult(int i16, int i17, Intent intent) {
        Fragment fragment;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactWidgetTabBizInfo", "onActivityResult, requestCode = %d, resultCode = %d", Integer.valueOf(i16), Integer.valueOf(i17));
        if (i16 != this.f145147l1) {
            if (i16 != 10010 || (fragment = this.S) == null) {
                return;
            }
            fragment.onActivityResult(i16, i17, intent);
            return;
        }
        if (i17 != -1 || intent == null) {
            return;
        }
        String stringExtra = intent.getStringExtra("be_send_card_name");
        String stringExtra2 = intent.getStringExtra("received_card_name");
        boolean booleanExtra = intent.getBooleanExtra("Is_Chatroom", false);
        String stringExtra3 = intent.getStringExtra("custom_send_text");
        p53.z0 z0VarA = p53.s1.a();
        hk hkVar = this.f145151p;
        ((u5) z0VarA).ga(stringExtra, stringExtra2, booleanExtra, hkVar != null ? hkVar.f400847x : null);
        ((u5) p53.s1.a()).ma(stringExtra3, stringExtra2);
        ContactInfoUI contactInfoUI = this.f145141d;
        com.tencent.mm.ui.widget.snackbar.j.b(contactInfoUI.getString(R.string.f_p), null, contactInfoUI, null, null);
    }

    @Override // vo4.b
    public boolean onBackPress() {
        ContactInfoUI contactInfoUI = this.f145141d;
        if (!contactInfoUI.getIntent().getBooleanExtra("key_is_from_slide", false) || contactInfoUI.getParentActivity() == null) {
            return false;
        }
        Activity parentActivity = contactInfoUI.getParentActivity();
        if (parentActivity == null) {
            return true;
        }
        parentActivity.onBackPressed();
        return true;
    }

    @Override // vo4.b
    public boolean onCreate() {
        if (h()) {
            ((rd5.t0) rd5.t0.f344539d).j(new xf3.a(0L, "", 0L, 0L, 0L, 601L), 100L);
            if (this.F.length() == 0) {
                this.F = ContactWidgetTabBizInfo.class.getName() + hashCode();
            }
            if (!this.E) {
                ((rd5.t0) rd5.t0.f344539d).g(new v3(this));
                this.E = true;
            }
        } else {
            com.tencent.mm.storage.d3 d3Var = this.f145148m;
            if (d3Var == null || this.f145149n == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ContactWidgetTabBizInfo", "reportStart fail, err", null);
            } else {
                String strH1 = d3Var.h1();
                int i16 = this.f145150o;
                vj.o oVar = this.f145149n;
                kotlin.jvm.internal.o.d(oVar);
                int i17 = oVar.field_type;
                long j16 = this.f145144g;
                com.tencent.mm.storage.d3 d3Var2 = this.f145148m;
                kotlin.jvm.internal.o.d(d3Var2);
                boolean zU2 = d3Var2.u2();
                String str = this.D;
                fg3.c.c(strH1, i16, i17 == 0 ? 1 : i17 == 1 ? 2 : 0, 1, j16, 0L, zU2 ? 1 : 0, 0, 0, 0, "", "", "", str != null ? str : "", (String) ((oh5.n) this.f145140J).getValue(), g(), this.f145141d.getIntent(), i() ? 1 : 0);
            }
            if (this.f145141d.getIntent().getBooleanExtra("key_is_from_slide", false)) {
                ViewParent parent = this.f145141d.findViewById(R.id.f39179el).getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                Object layoutParams = viewGroup != null ? viewGroup.getLayoutParams() : null;
                FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
                if (layoutParams2 != null) {
                    layoutParams2.topMargin = nk.h(this.f145141d);
                }
                if (viewGroup != null) {
                    viewGroup.setLayoutParams(layoutParams2);
                }
            }
        }
        final v vVar = this.f145160w;
        if (vVar != null) {
            if (vVar.N == null) {
                ((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).getClass();
                if (((Boolean) ((oh5.n) com.tencent.mm.pluginsdk.model.z.f179192k).getValue()).booleanValue()) {
                    IListener<BizFinderLineStatusChangedEvent> iListener = new IListener<BizFinderLineStatusChangedEvent>(vVar) { // from class: com.tencent.mm.plugin.profile.ui.tab.ContactWidgetTabBizHeaderController$BizFinderLineStatusChangedEventListenerImpl

                        /* renamed from: d, reason: collision with root package name */
                        public final WeakReference f145139d;

                        {
                            super(com.tencent.mm.app.b0.f50648d);
                            this.f145139d = new WeakReference(vVar);
                            this.__eventId = -1230141771;
                        }

                        @Override // com.tencent.mm.sdk.event.IListener
                        public boolean callback(IEvent iEvent) {
                            WeakReference weakReference = this.f145139d;
                            if (weakReference == null || weakReference.get() == null) {
                                return false;
                            }
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactWidgetTabBizHeaderController", "callback", null);
                            v.a((v) weakReference.get());
                            return false;
                        }
                    };
                    vVar.N = iListener;
                    iListener.alive();
                }
            }
            fg3.a aVar = fg3.a.f229200a;
            fg3.a.f229201b = System.currentTimeMillis();
            ((HashMap) fg3.a.f229202c).clear();
            fg3.a.f229203d.clear();
            vVar.f145371g.setRequestedOrientation(1);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0223  */
    @Override // vo4.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onDestroy() {
        /*
            Method dump skipped, instructions count: 608
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.profile.ui.tab.ContactWidgetTabBizInfo.onDestroy():boolean");
    }

    @Override // vo4.a
    public boolean onDetach() {
        return true;
    }

    @Override // vo4.b
    public void onPause() throws JSONException {
        androidx.lifecycle.m1 m1Var;
        sj1.q qVar;
        v vVar = this.f145160w;
        if (vVar != null && (qVar = vVar.M) != null) {
            ((com.tencent.mm.pluginsdk.model.f) qVar).b();
        }
        if (!this.f145141d.isFinishing() || (m1Var = this.S) == null) {
            return;
        }
        ba baVar = m1Var instanceof ba ? (ba) m1Var : null;
        if (baVar != null) {
            ((FinderBizProfileFragment) baVar).t0();
        }
    }

    @Override // vo4.b
    public void onResume() throws Exception {
        v vVar = this.f145160w;
        if (vVar != null) {
            ((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).getClass();
            if (((Boolean) ((oh5.n) com.tencent.mm.pluginsdk.model.z.f179192k).getValue()).booleanValue()) {
                if (vVar.M == null) {
                    ((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).getClass();
                    vVar.M = new com.tencent.mm.pluginsdk.model.f(8);
                }
                ((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).getClass();
                com.tencent.mm.pluginsdk.model.z zVar = com.tencent.mm.pluginsdk.model.z.f179182a;
                if (com.tencent.mm.pluginsdk.model.z.f179197p && com.tencent.mm.pluginsdk.model.z.f179198q != 2) {
                    zVar.s(9L);
                    zVar.a(com.tencent.mm.pluginsdk.model.z.f179186e, true, 5, com.tencent.mm.pluginsdk.model.s.f179144d);
                }
                com.tencent.mm.pluginsdk.model.z.f179197p = false;
                ((com.tencent.mm.pluginsdk.model.f) vVar.M).a(vVar.f145378q);
            }
            vVar.f145381t.d();
            String bizUser = vVar.f145378q;
            Set set = xt.h.f427540a;
            kotlin.jvm.internal.o.g(bizUser, "bizUser");
            Set set2 = xt.h.f427540a;
            if (set2 != null && ((HashSet) set2).contains(bizUser)) {
                vVar.f145379r.a();
            }
        }
    }
}
