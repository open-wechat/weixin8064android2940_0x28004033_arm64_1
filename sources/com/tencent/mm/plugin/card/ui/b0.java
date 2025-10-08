package com.tencent.mm.plugin.card.ui;

import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ConsumedCardByOfflinePayEvent;
import com.tencent.mm.plugin.card.model.CardInfo;
import com.tencent.mm.plugin.card.sharecard.model.ShareCardInfo;
import com.tencent.mm.plugin.card.sharecard.ui.CardConsumeCodeUI;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.v9;
import com.tencent.mm.ui.y9;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.ma0;
import wq4.s20;
import wq4.vr;

/* loaded from: classes13.dex */
public class b0 implements v9, s4, fm1.m {
    public tm1.e A;
    public tm1.m B;
    public x3 C;
    public cm1.j E;
    public ArrayList F;
    public fm1.k H;
    public s0 T;
    public p0 U;
    public final IListener Y;

    /* renamed from: d */
    public final View f89557d;

    /* renamed from: e */
    public final MMActivity f89558e;

    /* renamed from: f */
    public qm1.g f89559f;

    /* renamed from: g */
    public tm1.m f89560g;

    /* renamed from: i */
    public tm1.m f89562i;

    /* renamed from: m */
    public tm1.m f89563m;

    /* renamed from: n */
    public vm1.j f89564n;

    /* renamed from: o */
    public LinearLayout f89565o;

    /* renamed from: p */
    public tm1.i f89566p;

    /* renamed from: q */
    public ListView f89567q;

    /* renamed from: r */
    public q4 f89568r;

    /* renamed from: s */
    public tm1.m f89569s;

    /* renamed from: t */
    public tm1.m f89570t;

    /* renamed from: u */
    public tm1.m f89571u;

    /* renamed from: v */
    public tm1.m f89572v;

    /* renamed from: w */
    public tm1.m f89573w;

    /* renamed from: x */
    public tm1.m f89574x;

    /* renamed from: y */
    public tm1.m f89575y;

    /* renamed from: z */
    public tm1.m f89576z;

    /* renamed from: h */
    public boolean f89561h = false;
    public boolean D = true;
    public final List G = new ArrayList();
    public String I = "";

    /* renamed from: J */
    public String f89556J = "";
    public int K = 0;
    public String L = "";
    public String M = "";
    public ArrayList N = new ArrayList();
    public ArrayList P = new ArrayList();
    public final HashMap Q = new HashMap();
    public final HashMap R = new HashMap();
    public final ArrayList S = new ArrayList();
    public boolean V = false;
    public final com.tencent.mm.sdk.platformtools.q3 W = new e0(this);
    public final View.OnClickListener X = new h0(this);

    public b0(MMActivity mMActivity, View view) {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.Y = new IListener<ConsumedCardByOfflinePayEvent>(b0Var) { // from class: com.tencent.mm.plugin.card.ui.CardDetailUIContoller$9
            {
                this.__eventId = -270499818;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ConsumedCardByOfflinePayEvent consumedCardByOfflinePayEvent = (ConsumedCardByOfflinePayEvent) iEvent;
                if (rg0.j1.a()) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardDetailUIContoller", "deal with card notify event ConsumedCardByOfflinePayEvent", null);
                    if (consumedCardByOfflinePayEvent instanceof ConsumedCardByOfflinePayEvent) {
                        consumedCardByOfflinePayEvent.f51421g.getClass();
                        MMActivity mMActivity2 = this.f89410d.f89558e;
                        um1.r.c(mMActivity2, mMActivity2.getResources().getString(R.string.awb));
                        return true;
                    }
                }
                return false;
            }
        };
        this.f89558e = mMActivity;
        this.f89557d = view;
    }

    public static void b(b0 b0Var) {
        b0Var.getClass();
        Intent intent = new Intent();
        cm1.j jVar = b0Var.E;
        if (jVar instanceof CardInfo) {
            intent.putExtra("key_card_info_data", (CardInfo) jVar);
        } else if (jVar instanceof ShareCardInfo) {
            intent.putExtra("key_card_info_data", (ShareCardInfo) jVar);
        }
        intent.putExtra("key_from_appbrand_type", b0Var.U.f89732h);
        intent.setClass(b0Var.f89558e, CardShopUI.class);
        MMActivity mMActivity = b0Var.f89558e;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(mMActivity, arrayList.toArray(), "com/tencent/mm/plugin/card/ui/CardDetailUIContoller", "goToCardShopUI", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        mMActivity.startActivity((Intent) arrayList.get(0));
        ie0.a.f(mMActivity, "com/tencent/mm/plugin/card/ui/CardDetailUIContoller", "goToCardShopUI", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11324, "UsedStoresView", Integer.valueOf(b0Var.E.x0().f397566i), b0Var.E.f(), b0Var.E.g(), 0, Integer.valueOf(b0Var.U.f89726b), b0Var.U.f89728d, Integer.valueOf(b0Var.E.m() ? 1 : 0), "");
    }

    public static void c(b0 b0Var) {
        b0Var.getClass();
        ((ds2.b0) bv4.n0.c(ds2.b0.class)).getClass();
        ds2.r rVar = new ds2.r();
        rVar.f215823h = false;
        rVar.f215817b = 0;
        rVar.f215818c = b0Var;
        b45.d0 d0Var = (b45.d0) ((ds2.b0) bv4.n0.c(ds2.b0.class));
        d0Var.getClass();
        MMActivity context = b0Var.f89558e;
        kotlin.jvm.internal.o.g(context, "context");
        d0Var.aa(context, null, null, rVar);
    }

    public void a(boolean z16, fm1.b0 b0Var, boolean z17) throws ClassNotFoundException {
        if (!z16) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11324, "CardConsumedCodeUI", Integer.valueOf(this.E.x0().f397566i), this.E.f(), this.E.g(), 0, Integer.valueOf(this.U.f89726b), this.U.f89728d, Integer.valueOf(this.E.m() ? 1 : 0), "");
            h(b0Var.f231645a);
            return;
        }
        s20 s20Var = this.E.q0().f416331x;
        boolean zW0 = this.E.w0();
        MMActivity mMActivity = this.f89558e;
        if (zW0) {
            um1.d.g(mMActivity, b0Var.f231648d, b0Var.f231649e, z17, this.E);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11941, 17, this.E.g(), this.E.f(), "", this.E.q0().f416331x.f409521d);
            return;
        }
        if (s20Var != null && !TextUtils.isEmpty(s20Var.f409530p) && !TextUtils.isEmpty(s20Var.f409531q)) {
            String strG = this.E.g();
            p0 p0Var = this.U;
            um1.d.e(strG, s20Var, p0Var.f89726b, p0Var.f89732h);
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            Object[] objArr = new Object[5];
            objArr[0] = 6;
            objArr[1] = this.E.g();
            objArr[2] = this.E.f();
            objArr[3] = "";
            String str = s20Var.f409521d;
            objArr[4] = str != null ? str : "";
            g0Var.c(11941, objArr);
            return;
        }
        if (s20Var == null || TextUtils.isEmpty(s20Var.f409524g)) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11324, "CardConsumedCodeUI", Integer.valueOf(this.E.x0().f397566i), this.E.f(), this.E.g(), 0, Integer.valueOf(this.U.f89726b), this.U.f89728d, Integer.valueOf(this.E.m() ? 1 : 0), "");
            h(b0Var.f231645a);
            return;
        }
        um1.d.j(mMActivity, um1.a0.k(s20Var.f409524g, s20Var.f409525h), 1);
        com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Object[] objArr2 = new Object[5];
        objArr2[0] = 6;
        objArr2[1] = this.E.g();
        objArr2[2] = this.E.f();
        objArr2[3] = "";
        String str2 = s20Var.f409521d;
        objArr2[4] = str2 != null ? str2 : "";
        g0Var2.c(11941, objArr2);
    }

    public final int d(int i16) {
        LinkedList linkedList = this.E.q0().f416329v;
        if (linkedList == null) {
            return i16;
        }
        HashMap map = this.R;
        map.clear();
        for (int i17 = 0; i17 < linkedList.size(); i17++) {
            wq4.s1 s1Var = (wq4.s1) linkedList.get(i17);
            boolean z16 = (x8.K0(s1Var.f409498e) && x8.K0(s1Var.f409499f)) ? false : true;
            if (!x8.K0(s1Var.f409497d) && z16) {
                this.S.add(s1Var.f409497d);
                this.Q.put(Integer.valueOf(i16), s1Var.f409497d);
                map.put(s1Var.f409497d, new o0(s1Var));
                i16++;
            }
        }
        return i16;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void e() throws Resources.NotFoundException {
        int i16;
        int i17;
        int i18;
        cm1.j jVar = this.E;
        if (jVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardDetailUIContoller", "doUpdate fail, mCardInfo == null", null);
            s0 s0Var = this.T;
            if (s0Var != null) {
                int i19 = CardDetailUI.T;
                ((q) s0Var).f89746a.x();
                return;
            }
            return;
        }
        if (jVar.x0() == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardDetailUIContoller", "doUpdate fail, mCardInfo.getCardTpInfo() == null", null);
            s0 s0Var2 = this.T;
            if (s0Var2 != null) {
                int i26 = CardDetailUI.T;
                ((q) s0Var2).f89746a.x();
                return;
            }
            return;
        }
        if (this.E.q0() == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardDetailUIContoller", "doUpdate fail, mCardInfo.getDataInfo() == null", null);
            s0 s0Var3 = this.T;
            if (s0Var3 != null) {
                int i27 = CardDetailUI.T;
                ((q) s0Var3).f89746a.x();
                return;
            }
            return;
        }
        boolean zC = this.E.c();
        MMActivity mMActivity = this.f89558e;
        if (!zC) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardDetailUIContoller", "doUpdate fail, not support card type :%d", Integer.valueOf(this.E.x0().f397566i));
            if (TextUtils.isEmpty(this.E.x0().A)) {
                tw4.e1.F(mMActivity, g(R.string.auh), null, false, new d0(this));
                return;
            }
            um1.d.j(mMActivity, this.E.x0().A, 0);
            s0 s0Var4 = this.T;
            if (s0Var4 != null) {
                int i28 = CardDetailUI.T;
                ((q) s0Var4).f89746a.x();
                return;
            }
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardDetailUIContoller", "doUpdate()", null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardDetailUIContoller", "doUpdate() showAcceptView:" + this.E.x0().W, null);
        fm1.k kVar = this.H;
        cm1.j jVar2 = this.E;
        ArrayList arrayList = this.F;
        int i29 = this.U.f89725a;
        kVar.f231699b = jVar2;
        kVar.f231703f = arrayList;
        kVar.f231700c = i29;
        if ((this.f89559f != null && (!jVar2.i() ? !(!this.E.o() ? !(!this.E.O() ? !(!this.E.d() ? !(!this.E.W() ? !(!this.E.v0() ? (this.f89559f instanceof qm1.a) : (this.f89559f instanceof qm1.d)) : (this.f89559f instanceof qm1.f)) : (this.f89559f instanceof qm1.c)) : (this.f89559f instanceof qm1.b)) : (this.f89559f instanceof qm1.e)) : (this.f89559f instanceof qm1.h))) != false) {
            qm1.a aVar = (qm1.a) this.f89559f;
            aVar.f338066c = null;
            aVar.f338065b = null;
            aVar.f338064a = null;
            this.f89559f = null;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardDetailUIContoller", "updateShowLogic, need recreate show logic, card_type:%d", Integer.valueOf(this.E.x0().f397566i));
        }
        if (this.f89559f == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardDetailUIContoller", "updateShowLogic, mCardShowLogic == null, card_type:%d", Integer.valueOf(this.E.x0().f397566i));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardDetailUIContoller", "createShowLogic, card_type:%d", Integer.valueOf(this.E.x0().f397566i));
            if (this.E.i()) {
                this.f89559f = new qm1.h(mMActivity);
            } else {
                int i36 = this.E.x0().f397566i;
                if (i36 == 0) {
                    this.f89559f = new qm1.c(mMActivity);
                } else if (i36 == 20) {
                    this.f89559f = new qm1.f(mMActivity);
                } else if (i36 == 30) {
                    this.f89559f = new qm1.d(mMActivity);
                } else if (i36 == 10) {
                    this.f89559f = new qm1.e(mMActivity);
                } else if (i36 != 11) {
                    this.f89559f = new qm1.a(mMActivity);
                } else {
                    this.f89559f = new qm1.b(mMActivity);
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardDetailUIContoller", "updateShowLogic, card_tye:%d", Integer.valueOf(this.E.x0().f397566i));
        qm1.g gVar = this.f89559f;
        cm1.j jVar3 = this.E;
        p0 p0Var = this.U;
        qm1.a aVar2 = (qm1.a) gVar;
        aVar2.f338066c = jVar3;
        aVar2.f338065b = p0Var;
        aVar2.x();
        qm1.a aVar3 = (qm1.a) this.f89559f;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardBaseShowLogic", "printStatus, isValidCode:%d, getUnacceptWording:%s, isAcceptedCard:%d, acceptViewVisible:%d, acceptViewEnabled:%d, isShowConsumedBtn:%d, isConsumedBtnEnabled:%d, enableOptionMenu:%d, isShareLogoVisible:%d, addShareMenu:%d, addMenu:%d, addInvalidCardMenu:%d ", Integer.valueOf(!TextUtils.isEmpty(aVar3.f338066c.q0().f416322o) ? 1 : 0), aVar3.s(), Integer.valueOf(aVar3.f338067d ? 1 : 0), Integer.valueOf(aVar3.m() ? 1 : 0), Integer.valueOf(aVar3.f338069f ? 1 : 0), Integer.valueOf(aVar3.f338070g ? 1 : 0), Integer.valueOf(aVar3.f338071h ? 1 : 0), Integer.valueOf(aVar3.f338072i ? 1 : 0), Integer.valueOf(aVar3.f338073j ? 1 : 0), Integer.valueOf(aVar3.f338074k ? 1 : 0), Integer.valueOf(aVar3.f338075l ? 1 : 0), Integer.valueOf(aVar3.f338076m ? 1 : 0));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardDetailUIContoller", "", null);
        if (this.f89559f.o()) {
            mMActivity.setMMTitle(this.H.d());
        } else {
            mMActivity.setMMTitle("");
        }
        cm1.j jVar4 = this.E;
        if (jVar4 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardDetailUIContoller", "updateWidget, mCardInfo is null", null);
        } else {
            if ((this.f89564n != null && (!jVar4.o() ? !this.E.O() ? !(!this.E.d() ? !(!this.E.W() ? !(!this.E.v0() || (this.f89564n instanceof vm1.g)) : !(this.f89564n instanceof vm1.i)) : !(this.f89564n instanceof vm1.e)) : !(this.f89564n instanceof vm1.f) : (this.f89564n instanceof vm1.h))) != false) {
                View viewF = ((vm1.a) this.f89564n).f();
                if (viewF != null) {
                    this.f89565o.removeView(viewF);
                }
                this.f89565o.removeAllViews();
                this.f89565o.invalidate();
                vm1.a aVar4 = (vm1.a) this.f89564n;
                aVar4.f384586f = null;
                aVar4.f384582b = null;
                this.f89564n = null;
            }
            if (this.f89564n == null) {
                if (this.E.o()) {
                    this.f89564n = new vm1.h(mMActivity);
                } else if (this.E.O()) {
                    this.f89564n = new vm1.f(mMActivity);
                } else if (this.E.d()) {
                    this.f89564n = new vm1.e(mMActivity);
                } else if (this.E.W()) {
                    this.f89564n = new vm1.i(mMActivity);
                } else if (this.E.v0()) {
                    this.f89564n = new vm1.g(mMActivity);
                } else {
                    this.f89564n = new vm1.e(mMActivity);
                }
                vm1.a aVar5 = (vm1.a) this.f89564n;
                aVar5.f384581a = this.E;
                View viewF2 = aVar5.f();
                if (viewF2 != null) {
                    LinearLayout linearLayout = this.f89565o;
                    viewF2.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
                    linearLayout.addView(viewF2);
                }
                this.f89565o.invalidate();
                this.f89564n.setOnClickListener(this.X);
                vm1.j jVar5 = this.f89564n;
                if (jVar5 != null) {
                    jVar5.d(false, false);
                }
            }
            if (this.f89564n != null) {
                if (this.E.W()) {
                    ((vm1.i) this.f89564n).f384637q = this.F;
                }
                vm1.a aVar6 = (vm1.a) this.f89564n;
                aVar6.f384581a = this.E;
                aVar6.i();
            }
        }
        if (this.f89559f.r()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardDetailUIContoller", "updateShareUsersInfoLayout()", null);
            this.f89560g.e();
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardDetailUIContoller", "don't updateShareUsersInfoLayout()", null);
            this.f89560g.d(8);
        }
        if (this.f89559f.m()) {
            if (this.B == null) {
                tm1.c cVar = new tm1.c();
                this.B = cVar;
                cVar.a(this);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardDetailUIContoller", "update CardAcceptView()", null);
            this.B.e();
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardDetailUIContoller", "don't update CardAcceptView()", null);
            tm1.m mVar = this.B;
            if (mVar != null) {
                mVar.d(8);
            }
        }
        mMActivity.showOptionMenu(((qm1.a) this.f89559f).f338072i);
        boolean z16 = ((qm1.a) this.f89559f).f338074k;
        ArrayList arrayList2 = this.S;
        HashMap map = this.Q;
        if (z16) {
            map.clear();
            arrayList2.clear();
            if (this.E.p()) {
                arrayList2.add(g(R.string.awa));
                map.put(0, "menu_func_share_friend");
                arrayList2.add(g(R.string.aw_));
                map.put(1, "menu_func_share_timeline");
                i18 = 2;
            } else {
                i18 = 0;
            }
            if (!TextUtils.isEmpty(this.E.q0().f416327t)) {
                arrayList2.add(g(R.string.aua));
                map.put(Integer.valueOf(i18), "menu_func_report");
                i18++;
            }
            d(i18);
            if (arrayList2.size() > 0) {
                mMActivity.showOptionMenu(true);
            }
        }
        if (((qm1.a) this.f89559f).f338075l) {
            map.clear();
            arrayList2.clear();
            if (this.E.z() && this.E.t()) {
                if (!x8.K0(this.E.x0().f397579s1)) {
                    arrayList2.add(this.E.x0().f397579s1);
                } else if (this.E.v0()) {
                    arrayList2.add(g(R.string.au_));
                } else {
                    arrayList2.add(g(R.string.au9));
                }
                map.put(0, "menu_func_gift");
                i17 = 1;
            } else {
                i17 = 0;
            }
            int iD = d(i17);
            if (!TextUtils.isEmpty(this.E.q0().f416327t)) {
                arrayList2.add(g(R.string.aua));
                map.put(Integer.valueOf(iD), "menu_func_report");
                iD++;
            }
            if (this.E.z()) {
                arrayList2.add(g(R.string.t0));
                map.put(Integer.valueOf(iD), "menu_func_delete");
            } else if (this.E.i()) {
                String strS = nt0.w1.s();
                String strA = this.E.a();
                if (strS == null || !strS.equals(strA)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardDetailUIContoller", "the card is not belong mine", null);
                } else {
                    arrayList2.add(g(R.string.t0));
                    map.put(Integer.valueOf(iD), "menu_func_delete_share_card");
                }
            }
            if (arrayList2.size() > 0) {
                mMActivity.showOptionMenu(true);
            }
        }
        if (((qm1.a) this.f89559f).f338076m) {
            map.clear();
            arrayList2.clear();
            if (TextUtils.isEmpty(this.E.q0().f416327t)) {
                i16 = 0;
            } else {
                arrayList2.add(g(R.string.aua));
                map.put(0, "menu_func_report");
                i16 = 1;
            }
            d(i16);
            if (arrayList2.size() > 0) {
                mMActivity.showOptionMenu(true);
            }
        }
        qm1.a aVar7 = (qm1.a) this.f89559f;
        boolean z17 = aVar7.f338073j;
        vm1.j jVar6 = this.f89564n;
        if (jVar6 != null && (jVar6 instanceof vm1.e)) {
        }
        boolean z18 = aVar7.f338070g;
        boolean z19 = aVar7.f338071h;
        if (jVar6 != null) {
            jVar6.d(z18, z19);
        }
        if (!this.E.o() && this.f89559f.i()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardDetailUIContoller", "update mFromUserView", null);
            this.f89562i.e();
        } else if (this.E.o() && this.f89559f.i()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardDetailUIContoller", "update mAcceptHeaderLayout for username", null);
            this.f89563m.e();
        } else if (this.f89559f.j()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardDetailUIContoller", "update mAcceptHeaderLayout", null);
            this.f89563m.e();
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardDetailUIContoller", "don't update mFromUserView and mAcceptHeaderLayout", null);
            this.f89563m.d(8);
            this.f89562i.d(8);
        }
        vm1.j jVar7 = this.f89564n;
        if (jVar7 != null) {
            jVar7.c(((qm1.a) this.f89559f).f338067d);
        }
        j();
        if (this.f89559f.k()) {
            if (this.f89570t == null) {
                tm1.h0 h0Var = new tm1.h0();
                this.f89570t = h0Var;
                h0Var.a(this);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardDetailUIContoller", "update CardStatusView", null);
            this.f89570t.e();
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardDetailUIContoller", "don't update CardStatusView", null);
            tm1.m mVar2 = this.f89570t;
            if (mVar2 != null) {
                mVar2.d(8);
            }
        }
        if (this.f89559f.d()) {
            if (this.f89569s == null) {
                tm1.d dVar = new tm1.d();
                this.f89569s = dVar;
                dVar.a(this);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardDetailUIContoller", "update mAdtitleView()", null);
            this.f89569s.e();
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardDetailUIContoller", "don't update AdTitleView()", null);
            tm1.m mVar3 = this.f89569s;
            if (mVar3 != null) {
                mVar3.d(8);
            }
        }
        if (this.f89559f.q()) {
            if (this.f89571u == null) {
                tm1.o oVar = new tm1.o();
                this.f89571u = oVar;
                oVar.a(this);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardDetailUIContoller", "update mCardDetailFieldView()", null);
            this.f89571u.e();
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardDetailUIContoller", "don't update mCardDetailFieldView()", null);
            tm1.m mVar4 = this.f89571u;
            if (mVar4 != null) {
                mVar4.d(8);
            }
        }
        if (this.f89559f.h()) {
            if (this.f89572v == null) {
                tm1.e0 e0Var = new tm1.e0();
                this.f89572v = e0Var;
                e0Var.a(this);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardDetailUIContoller", "update CardSecondaryFieldView", null);
            this.f89572v.e();
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardDetailUIContoller", "don't update CardSecondaryFieldView", null);
            tm1.m mVar5 = this.f89572v;
            if (mVar5 != null) {
                mVar5.d(8);
            }
        }
        if (this.f89559f.b()) {
            if (this.f89573w == null) {
                tm1.q qVar = new tm1.q();
                this.f89573w = qVar;
                qVar.a(this);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardDetailUIContoller", "update CardDetailTableView", null);
            this.f89573w.e();
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardDetailUIContoller", "don't update CardDetailTableView", null);
            tm1.m mVar6 = this.f89573w;
            if (mVar6 != null) {
                mVar6.d(8);
            }
        }
        qm1.a aVar8 = (qm1.a) this.f89559f;
        if (((aVar8.f338066c.q0().f416328u == null || TextUtils.isEmpty(aVar8.f338066c.q0().f416328u.f409521d)) ? false : true) == true) {
            if (this.f89574x == null) {
                tm1.i0 i0Var = new tm1.i0();
                this.f89574x = i0Var;
                i0Var.a(this);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardDetailUIContoller", "update CardThirdFieldView", null);
            this.f89574x.e();
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardDetailUIContoller", "don't update CardThirdFieldView", null);
            tm1.m mVar7 = this.f89574x;
            if (mVar7 != null) {
                mVar7.d(8);
            }
        }
        if (this.f89559f.c()) {
            if (this.f89575y == null) {
                tm1.f fVar = new tm1.f();
                this.f89575y = fVar;
                fVar.a(this);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardDetailUIContoller", "updateCardAnnoucementView", null);
            this.f89575y.e();
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardDetailUIContoller", "don't updateCardAnnoucementView", null);
            tm1.m mVar8 = this.f89575y;
            if (mVar8 != null) {
                mVar8.d(8);
            }
        }
        if (this.f89559f.e()) {
            if (this.f89576z == null) {
                tm1.c0 c0Var = new tm1.c0();
                this.f89576z = c0Var;
                c0Var.a(this);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardDetailUIContoller", "updateCardOperateFieldView", null);
            this.f89576z.e();
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardDetailUIContoller", "don't updateCardOperateFieldView", null);
            tm1.m mVar9 = this.f89576z;
            if (mVar9 != null) {
                mVar9.d(8);
            }
        }
        i();
        if (this.f89559f.a()) {
            this.E.s0(this.E.q0());
            um1.a0.M(this.E);
            if (this.f89559f.l()) {
                tm1.i iVar = this.f89566p;
                if (iVar == null) {
                    if (this.E.x0().f397572p0 != null && this.E.x0().f397572p0.f401475d) {
                        this.f89566p = new tm1.r();
                        fm1.n nVarMa = gm1.t0.ma();
                        if (nVarMa.f231706d == null) {
                            nVarMa.f231706d = new ArrayList();
                        }
                        ((ArrayList) nVarMa.f231706d).add(new WeakReference(this));
                    } else if (this.E.x0().f397566i == 10) {
                        this.f89566p = new tm1.y();
                    } else {
                        this.f89566p = new tm1.n();
                    }
                    this.f89566p.a(this);
                    this.f89566p.e();
                } else if (iVar.k(this.E)) {
                    tm1.i iVar2 = this.f89566p;
                    cm1.j jVar8 = this.E;
                    if (jVar8 == null) {
                        iVar2.getClass();
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardBaseCodeView", "updateCardInfo failure! mCardInfo is null!", null);
                    } else {
                        iVar2.f365789d = jVar8;
                    }
                    this.f89566p.e();
                }
            } else {
                tm1.i iVar3 = this.f89566p;
                if (iVar3 != null) {
                    iVar3.d(8);
                }
            }
            vm1.j jVar9 = this.f89564n;
            if (jVar9 != null) {
                jVar9.b(true);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardDetailUIContoller", "don't update CardCodeView", null);
            tm1.i iVar4 = this.f89566p;
            if (iVar4 != null) {
                iVar4.d(8);
            }
            vm1.j jVar10 = this.f89564n;
            if (jVar10 != null) {
                jVar10.b(false);
            }
        }
        if (this.f89559f.g()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardDetailUIContoller", "update CardAdvertiseView", null);
            this.A.e();
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardDetailUIContoller", "don't update CardAdvertiseView", null);
            this.A.d(8);
        }
        this.C.f90072q = this.E;
    }

    public final String f() {
        if (TextUtils.isEmpty(this.L) || TextUtils.isEmpty(this.M)) {
            return !TextUtils.isEmpty(this.L) ? this.L : !TextUtils.isEmpty(this.M) ? um1.a0.j(this.M) : "";
        }
        return this.L + "," + um1.a0.j(this.M);
    }

    public String g(int i16) {
        return this.f89558e.getString(i16);
    }

    public void h(String str) throws ClassNotFoundException {
        Intent intent = new Intent();
        cm1.j jVar = this.E;
        if (jVar instanceof CardInfo) {
            intent.putExtra("key_card_info_data", (CardInfo) jVar);
        } else if (jVar instanceof ShareCardInfo) {
            intent.putExtra("key_card_info_data", (ShareCardInfo) jVar);
        }
        MMActivity mMActivity = this.f89558e;
        intent.setClass(mMActivity, CardConsumeCodeUI.class);
        intent.putExtra("key_from_scene", this.U.f89725a);
        intent.putExtra("key_previous_scene", this.U.f89726b);
        intent.putExtra("key_mark_user", str);
        intent.putExtra("key_from_appbrand_type", this.U.f89732h);
        mMActivity.startActivityForResult(intent, 3);
        mMActivity.mmSetOnActivityResultCallback(this);
    }

    public final void i() {
        ArrayList arrayList;
        LinkedList linkedList;
        List listC;
        if (!this.f89559f.p()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardDetailUIContoller", "card is membership or share card or general coupon, not accept, don't updateCellData()", null);
            return;
        }
        ((ArrayList) this.G).clear();
        List list = this.G;
        fm1.k kVar = this.H;
        ((ArrayList) kVar.f231701d).clear();
        if (kVar.f231699b.q0().B != null && !x8.K0(kVar.f231699b.q0().B.f409521d)) {
            gm1.b bVar = new gm1.b();
            bVar.f254380t = 1;
            bVar.f410998d = kVar.f231699b.q0().B.f409521d;
            bVar.f411000f = "";
            bVar.f411001g = "card://jump_card_gift";
            bVar.f411005n = kVar.f231699b.q0().B.f409528n;
            ((ArrayList) kVar.f231701d).add(bVar);
        }
        if (kVar.f231699b.q0().f416317g != null && kVar.f231699b.q0().f416317g.size() > 0 && (listC = um1.a0.c(kVar.f231699b.q0().f416317g)) != null) {
            ((gm1.b) ((ArrayList) listC).get(0)).f254381u = false;
            ((ArrayList) kVar.f231701d).addAll(listC);
        }
        if (((kVar.f231700c == 6 && kVar.f231699b.q0().f416321n <= 0) || um1.a0.v(kVar.f231700c)) && kVar.f231699b.C() && kVar.f231699b.z() && kVar.f231699b.t()) {
            gm1.b bVar2 = new gm1.b();
            bVar2.f254380t = 1;
            if (!x8.K0(kVar.f231699b.x0().f397579s1)) {
                bVar2.f410998d = kVar.f231699b.x0().f397579s1;
            } else if (kVar.f231699b.v0()) {
                bVar2.f410998d = com.tencent.mm.sdk.platformtools.a3.f181964e.getString(R.string.au_);
            } else {
                bVar2.f410998d = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.au9);
            }
            bVar2.f411000f = "";
            bVar2.f411001g = "card://jump_gift";
            ((ArrayList) kVar.f231701d).add(bVar2);
        }
        if (kVar.f231699b.q0().f416314d != 0 && kVar.f231699b.q0().f416314d != 1) {
            int i16 = kVar.f231699b.q0().f416314d;
        }
        int i17 = kVar.f231700c;
        if (i17 != 3 && i17 == 6) {
            int i18 = kVar.f231699b.q0().f416321n;
        }
        ma0 ma0Var = kVar.f231699b.x0().M;
        if (kVar.f231699b.q0().f416328u != null) {
            TextUtils.isEmpty(kVar.f231699b.q0().f416328u.f409521d);
        }
        gm1.b bVar3 = new gm1.b();
        boolean z16 = !kVar.f231699b.v0() && (ma0Var == null || (linkedList = ma0Var.f404797g) == null || linkedList.size() <= 0 || TextUtils.isEmpty((CharSequence) ma0Var.f404797g.get(0))) && ma0Var != null;
        bVar3.f254381u = false;
        bVar3.f254380t = 1;
        bVar3.f410998d = kVar.d() + kVar.c(R.string.as7);
        bVar3.f410999e = "";
        bVar3.f411000f = "";
        bVar3.f411001g = "card://jump_detail";
        if (z16) {
            ((ArrayList) kVar.f231701d).add(bVar3);
        }
        if (!kVar.f231699b.W() || kVar.f231699b.x0().f397587x <= 0) {
            if (kVar.f231699b.o() && kVar.f231699b.x0().f397587x > 0) {
                kVar.a();
            } else if (kVar.f231699b.x0().f397587x > 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardDetailDataMgr", "shop_count:" + kVar.f231699b.x0().f397587x, null);
                if (kVar.f231699b.x0().f397587x >= 1 && (arrayList = kVar.f231703f) != null && arrayList.size() >= 1) {
                    vr vrVar = (vr) kVar.f231703f.get(0);
                    if (vrVar != null && vrVar.f412752n < 50000.0f) {
                        gm1.b bVar4 = new gm1.b();
                        bVar4.f254380t = 2;
                        bVar4.f410998d = vrVar.f412745d;
                        float f16 = vrVar.f412752n;
                        MMActivity mMActivity = kVar.f231698a;
                        bVar4.f410999e = mMActivity.getString(R.string.avi, um1.a0.D(mMActivity, f16), vrVar.f412751m);
                        bVar4.f411000f = "";
                        bVar4.f411001g = "card://jump_shop";
                        bVar4.f254385y = vrVar.f412747f;
                        bVar4.f254386z = kVar.f231699b.x0().f397571p;
                        ((ArrayList) kVar.f231701d).add(bVar4);
                    } else if (vrVar != null) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardDetailDataMgr", "distance:" + vrVar.f412752n, null);
                    }
                }
                kVar.a();
            }
        }
        if ((!kVar.f231699b.v0() || kVar.f231699b.q0().f416314d != 3) && !TextUtils.isEmpty(kVar.f231699b.x0().f397564g)) {
            ((ArrayList) kVar.f231701d).add(kVar.b());
        }
        if (kVar.f231699b.o()) {
            Iterator it = ((ArrayList) kVar.f231701d).iterator();
            while (it.hasNext()) {
                ((gm1.b) it.next()).f254384x = true;
            }
        }
        ((ArrayList) list).addAll(kVar.f231701d);
        q4 q4Var = this.f89568r;
        List list2 = this.G;
        ArrayList arrayList2 = (ArrayList) q4Var.f89759d;
        arrayList2.clear();
        arrayList2.addAll(list2);
        this.f89568r.f89761f = this.E.v0();
        this.f89568r.notifyDataSetChanged();
    }

    public final void j() throws Resources.NotFoundException {
        if (this.V) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardDetailUIContoller", "updateUIBackground onPause return", null);
            return;
        }
        boolean z16 = this.E.z();
        View view = this.f89557d;
        MMActivity mMActivity = this.f89558e;
        if (z16 && this.E.o()) {
            view.findViewById(R.id.b9p).setBackgroundColor(mMActivity.getResources().getColor(R.color.aaw));
            mMActivity.setActionbarColor(mMActivity.getResources().getColor(R.color.aaw));
        } else {
            int iD = um1.a0.d(this.E.x0().f397571p);
            view.findViewById(R.id.b9p).setBackgroundColor(iD);
            mMActivity.setActionbarColor(iD);
        }
        View viewFindViewById = view.findViewById(R.id.cw2);
        View viewFindViewById2 = view.findViewById(R.id.gzh);
        View viewFindViewById3 = view.findViewById(R.id.cvy);
        if (this.E.z() && this.f89559f.i()) {
            if (this.E.d()) {
                viewFindViewById.setClipToOutline(true);
                viewFindViewById.setOutlineProvider(new f0(this));
                viewFindViewById3.setBackgroundColor(mMActivity.getResources().getColor(R.color.UN_BW_97));
            } else if (this.E.o()) {
                view.findViewById(R.id.gfa).setBackgroundResource(0);
                viewFindViewById3.setBackgroundColor(mMActivity.getResources().getColor(R.color.aaw));
            } else if (this.E.W()) {
                viewFindViewById.setBackgroundResource(R.drawable.bz_);
                view.findViewById(R.id.gfa).setBackgroundResource(R.drawable.ky);
                viewFindViewById3.setBackgroundResource(0);
            } else if (!this.E.O() && this.E.v0()) {
                viewFindViewById3.setBackgroundColor(mMActivity.getResources().getColor(R.color.aaw));
            }
        } else if (this.E.i()) {
            if (this.f89559f.r() && this.f89561h) {
                viewFindViewById.setBackgroundResource(R.drawable.bz_);
                viewFindViewById3.setBackgroundResource(0);
            } else if (!this.f89559f.r() || this.f89561h) {
                viewFindViewById.setBackgroundResource(0);
                if (((qm1.a) this.f89559f).f338067d) {
                    viewFindViewById3.setBackgroundResource(R.drawable.bz9);
                } else {
                    viewFindViewById3.setBackgroundResource(R.drawable.bz_);
                }
            } else {
                viewFindViewById.setBackgroundResource(R.drawable.bz9);
                viewFindViewById3.setBackgroundResource(0);
            }
        } else if (this.E.d()) {
            viewFindViewById.setClipToOutline(true);
            viewFindViewById.setOutlineProvider(new g0(this));
            viewFindViewById3.setBackgroundColor(mMActivity.getResources().getColor(R.color.UN_BW_97));
        } else if (this.E.W()) {
            viewFindViewById.setBackgroundResource(R.drawable.lm);
            viewFindViewById3.setBackgroundResource(0);
        } else {
            viewFindViewById.setBackgroundResource(0);
            viewFindViewById3.setBackgroundColor(mMActivity.getResources().getColor(R.color.aaw));
        }
        if (this.E.v0()) {
            TextView textView = (TextView) view.findViewById(R.id.aw3);
            BitmapDrawable bitmapDrawable = new BitmapDrawable(com.tencent.mm.sdk.platformtools.x.X(R.drawable.bz8));
            bitmapDrawable.setTileModeX(Shader.TileMode.REPEAT);
            textView.setBackgroundDrawable(bitmapDrawable);
            textView.setVisibility(0);
        }
        Rect rect = new Rect(0, 0, 0, 0);
        viewFindViewById.setPadding(rect.left, rect.top, rect.right, rect.bottom);
        viewFindViewById.invalidate();
        viewFindViewById3.setPadding(rect.left, rect.top, rect.right, rect.bottom);
        viewFindViewById3.invalidate();
        if (this.E.i() && this.f89559f.r() && this.f89561h) {
            View viewFindViewById4 = view.findViewById(R.id.mtt);
            viewFindViewById4.setPadding(rect.left, rect.top, rect.right, rect.bottom);
            viewFindViewById4.invalidate();
        }
        if (this.E.z() && this.f89559f.i()) {
            View viewFindViewById5 = view.findViewById(R.id.gfa);
            rect.left = mMActivity.getResources().getDimensionPixelOffset(R.dimen.hf);
            int dimensionPixelOffset = mMActivity.getResources().getDimensionPixelOffset(R.dimen.hf);
            rect.right = dimensionPixelOffset;
            viewFindViewById5.setPadding(rect.left, rect.top, dimensionPixelOffset, rect.bottom);
            viewFindViewById5.invalidate();
            if (this.E.W()) {
                View viewFindViewById6 = view.findViewById(R.id.gfb);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) viewFindViewById6.getLayoutParams();
                int dimensionPixelSize = mMActivity.getResources().getDimensionPixelSize(R.dimen.j3);
                layoutParams.rightMargin = dimensionPixelSize;
                layoutParams.leftMargin = dimensionPixelSize;
                viewFindViewById6.setLayoutParams(layoutParams);
            }
        }
        if (this.f89559f.i() || this.f89559f.r()) {
            if (this.f89564n != null && ((this.E.z() && this.E.d()) || this.E.i())) {
                this.f89564n.e(0);
            }
        } else if (this.f89564n != null && ((this.E.z() && this.E.d()) || this.E.i())) {
            if (((qm1.a) this.f89559f).f338067d) {
                this.f89564n.e(R.drawable.bza);
            } else {
                this.f89564n.e(R.drawable.lk);
            }
        }
        if (this.f89564n != null && this.E.z() && this.E.o()) {
            this.f89564n.a(um1.a0.n(mMActivity, um1.a0.d(this.E.x0().f397571p), mMActivity.getResources().getDimensionPixelOffset(R.dimen.qv)));
        }
        if (this.E.z() && this.E.o()) {
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) viewFindViewById.getLayoutParams();
            layoutParams2.bottomMargin = 0;
            layoutParams2.topMargin = 0;
            layoutParams2.rightMargin = 0;
            layoutParams2.leftMargin = 0;
            if (TextUtils.isEmpty(this.E.x0().F)) {
                layoutParams2.height = 0;
                layoutParams2.weight = 1.0f;
            } else {
                layoutParams2.weight = 0.0f;
                layoutParams2.height = -2;
            }
            viewFindViewById.setLayoutParams(layoutParams2);
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) viewFindViewById2.getLayoutParams();
            int dimensionPixelSize2 = mMActivity.getResources().getDimensionPixelSize(R.dimen.hx);
            layoutParams3.rightMargin = dimensionPixelSize2;
            layoutParams3.leftMargin = dimensionPixelSize2;
            if (this.E.o()) {
                layoutParams3.topMargin = mMActivity.getResources().getDimensionPixelSize(R.dimen.hp);
                layoutParams3.bottomMargin = mMActivity.getResources().getDimensionPixelSize(R.dimen.hq);
                int dimensionPixelSize3 = mMActivity.getResources().getDimensionPixelSize(R.dimen.hi);
                layoutParams3.rightMargin = dimensionPixelSize3;
                layoutParams3.leftMargin = dimensionPixelSize3;
            } else {
                int dimensionPixelSize4 = mMActivity.getResources().getDimensionPixelSize(R.dimen.p);
                layoutParams3.bottomMargin = dimensionPixelSize4;
                layoutParams3.topMargin = dimensionPixelSize4;
            }
            viewFindViewById2.setLayoutParams(layoutParams3);
            LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) viewFindViewById3.getLayoutParams();
            layoutParams4.bottomMargin = 0;
            layoutParams4.topMargin = 0;
            layoutParams4.rightMargin = 0;
            layoutParams4.leftMargin = 0;
            if (this.E.o()) {
                layoutParams4.bottomMargin = mMActivity.getResources().getDimensionPixelSize(R.dimen.hi);
            }
            if (TextUtils.isEmpty(this.E.x0().F)) {
                layoutParams4.height = 0;
                layoutParams4.weight = 1.0f;
            } else {
                layoutParams4.weight = 0.0f;
                layoutParams4.height = -2;
            }
            viewFindViewById3.setLayoutParams(layoutParams4);
            if (!TextUtils.isEmpty(this.E.x0().F)) {
                View viewFindViewById7 = view.findViewById(R.id.ng);
                LinearLayout.LayoutParams layoutParams5 = (LinearLayout.LayoutParams) viewFindViewById7.getLayoutParams();
                layoutParams5.height = 0;
                layoutParams5.weight = 1.0f;
                viewFindViewById7.setLayoutParams(layoutParams5);
            }
        }
        view.invalidate();
    }

    @Override // com.tencent.mm.ui.qc
    public void mmOnActivityResult(int i16, int i17, Intent intent) throws Resources.NotFoundException {
        boolean z16;
        MMActivity mMActivity = this.f89558e;
        if (i16 == 0) {
            ((ds2.b0) bv4.n0.c(ds2.b0.class)).getClass();
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardDetailUIContoller", "tryNewForwardIntercept handle REQUEST_CODE_GIFT", null);
            if (i17 == -1 && intent != null) {
                this.I = intent.getStringExtra("Select_Conv_User");
                cm1.j jVar = this.E;
                if (jVar == null || jVar.x0() == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardDetailUIContoller", "showGiftConfirmDialog mCardInfo.getCardTpInfo() == null", null);
                } else {
                    String strT = rn0.q.t(um1.u.b(this.E, this.U.f89730f, 2), null, null);
                    bn4.b bVar = new bn4.b();
                    bVar.fromXml(strT);
                    ty4.a aVar = new ty4.a();
                    aVar.m(bVar);
                    ((b45.b0) ((ds2.a0) bv4.n0.c(ds2.a0.class))).aa(mMActivity, aVar, this.I, ds2.t.a(new com.tencent.mm.ui.widget.dialog.g() { // from class: com.tencent.mm.plugin.card.ui.b0$$a
                        @Override // com.tencent.mm.ui.widget.dialog.g
                        public final void a(boolean z17, String str, int i18) {
                            b0 b0Var = this.f89577a;
                            if (!z17) {
                                b0Var.getClass();
                                return;
                            }
                            b0Var.f89556J = str;
                            s0 s0Var = b0Var.T;
                            if (s0Var != null) {
                                ((q) s0Var).b(b0Var.I);
                            }
                            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11582, "OperGift", 1, Integer.valueOf(b0Var.E.x0().f397566i), b0Var.E.f(), b0Var.E.g(), b0Var.I);
                            MMActivity mMActivity2 = b0Var.f89558e;
                            tw4.e1.S(mMActivity2, mMActivity2.getResources().getString(R.string.asp));
                        }
                    }));
                }
            }
            z16 = true;
        } else {
            z16 = false;
        }
        if (z16) {
            return;
        }
        if (i16 != 0 && i16 != 1) {
            if (i16 == 2) {
                if (i17 != -1) {
                    return;
                }
                int intExtra = intent.getIntExtra("Ktag_range_index", 0);
                this.K = intExtra;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardDetailUIContoller", "mPrivateSelelct : %d", Integer.valueOf(intExtra));
                if (this.K < 2) {
                    this.A.f365768d.setText(mMActivity.getString(R.string.av6));
                    return;
                }
                this.L = intent.getStringExtra("Klabel_name_list");
                this.M = intent.getStringExtra("Kother_user_name_list");
                if (TextUtils.isEmpty(this.L) && TextUtils.isEmpty(this.M)) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardDetailUIContoller", "mLabelNameList by getIntent is empty", null);
                    return;
                }
                List listAsList = Arrays.asList(this.L.split(","));
                this.P = um1.a0.h(listAsList);
                this.N = um1.a0.i(listAsList);
                String str = this.M;
                if (str != null && str.length() > 0) {
                    this.N.addAll(Arrays.asList(this.M.split(",")));
                }
                if (this.P != null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardDetailUIContoller", "mPrivateIdsList size is " + this.P.size(), null);
                }
                if (this.N != null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardDetailUIContoller", "mPrivateNamesList size is " + this.N.size(), null);
                    Iterator it = this.N.iterator();
                    while (it.hasNext()) {
                    }
                }
                int i18 = this.K;
                if (i18 == 2) {
                    this.A.f365768d.setText(mMActivity.getString(R.string.av8, f()));
                    return;
                } else if (i18 == 3) {
                    this.A.f365768d.setText(mMActivity.getString(R.string.av7, f()));
                    return;
                } else {
                    this.A.f365768d.setText(mMActivity.getString(R.string.av6));
                    return;
                }
            }
            if (i16 == 3) {
                if (this.T != null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardDetailUI", "onConsumeCodeUIResult()", null);
                    return;
                }
                return;
            } else if (i16 != 4) {
                return;
            }
        }
        if (i17 != -1 || intent == null) {
            return;
        }
        String stringExtra = intent.getStringExtra("Select_Conv_User");
        this.I = stringExtra;
        cm1.j jVar2 = this.E;
        if (jVar2 == null || jVar2.x0() == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardDetailUIContoller", "showGiftConfirmDialog mCardInfo.getCardTpInfo() == null", null);
            return;
        }
        StringBuilder sb6 = new StringBuilder();
        if (i16 == 0) {
            if (TextUtils.isEmpty(this.E.Z().f409245d) || this.E.v0()) {
                sb6.append(g(R.string.jdx));
            } else {
                sb6.append(this.E.Z().f409245d);
            }
        } else if (i16 == 1) {
            sb6.append(g(R.string.avh) + this.H.d());
        } else if (i16 == 4) {
            sb6.append(g(R.string.aum) + this.H.d());
        }
        String str2 = this.E.x0().f397569n + "\n" + this.E.x0().f397568m;
        xp4.t3 t3Var = xp4.s3.f426108a;
        y9 controller = mMActivity.getController();
        String string = sb6.toString();
        String str3 = this.E.x0().f397562e;
        String string2 = mMActivity.getResources().getString(R.string.ya);
        n0 n0Var = new n0(this, i16, stringExtra);
        ((ww.z0) t3Var).getClass();
        xp4.i1.j(controller, string, str3, str2, null, true, string2, n0Var);
    }
}
