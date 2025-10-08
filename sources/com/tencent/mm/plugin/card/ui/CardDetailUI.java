package com.tencent.mm.plugin.card.ui;

import android.content.BroadcastReceiver;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Vibrator;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.AcceptCouponCardEvent;
import com.tencent.mm.plugin.card.model.CardInfo;
import com.tencent.mm.plugin.card.sharecard.model.ShareCardInfo;
import com.tencent.mm.sdk.platformtools.i7;
import com.tencent.mm.ui.MMActivity;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import tw4.d5;
import wq4.o06;
import wq4.sv3;

/* loaded from: classes13.dex */
public class CardDetailUI extends MMActivity implements com.tencent.mm.modelbase.u0, fm1.h, fm1.a0, fm1.f, i7 {
    public static final /* synthetic */ int T = 0;
    public p0 A;
    public ArrayList B;
    public Vibrator G;
    public ru0.e M;

    /* renamed from: f */
    public b0 f89392f;

    /* renamed from: g */
    public cm1.j f89393g;

    /* renamed from: x */
    public View f89407x;

    /* renamed from: e */
    public com.tencent.mm.ui.widget.dialog.r3 f89391e = null;

    /* renamed from: h */
    public String f89394h = "";

    /* renamed from: i */
    public String f89395i = "";

    /* renamed from: m */
    public String f89396m = "";

    /* renamed from: n */
    public String f89397n = "";

    /* renamed from: o */
    public String f89398o = "";

    /* renamed from: p */
    public String f89399p = "";

    /* renamed from: q */
    public String f89400q = "";

    /* renamed from: r */
    public boolean f89401r = false;

    /* renamed from: s */
    public boolean f89402s = false;

    /* renamed from: t */
    public boolean f89403t = false;

    /* renamed from: u */
    public boolean f89404u = false;

    /* renamed from: v */
    public String f89405v = "";

    /* renamed from: w */
    public String f89406w = "";

    /* renamed from: y */
    public boolean f89408y = false;

    /* renamed from: z */
    public final com.tencent.mm.sdk.platformtools.q3 f89409z = new com.tencent.mm.sdk.platformtools.q3();
    public int C = 3;
    public int D = 0;
    public int E = -1;
    public boolean F = false;
    public boolean H = true;
    public long I = 0;

    /* renamed from: J */
    public boolean f89390J = false;
    public boolean K = false;
    public boolean L = false;
    public float N = -85.0f;
    public float P = -1000.0f;
    public String Q = "";
    public final fm1.p R = new fm1.p();
    public final ru0.c S = new o(this);

    @Override // fm1.f
    public void C1() throws Resources.NotFoundException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardDetailUI", "code change", null);
        tm1.i iVar = this.f89392f.f89566p;
        if (iVar instanceof tm1.y) {
            ((tm1.y) iVar).f365851l = gm1.t0.da().b();
            this.f89392f.e();
        }
    }

    public final void K6() throws Resources.NotFoundException {
        String strF;
        if (!TextUtils.isEmpty(this.f89393g.f())) {
            strF = this.f89393g.f();
        } else {
            if (TextUtils.isEmpty(this.f89394h)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardDetailUI", "doNetSceneCardShopLBS card id is null, return", null);
                return;
            }
            strF = this.f89394h;
        }
        cm1.j jVar = this.f89393g;
        if (jVar != null && jVar.x0().f397587x == 1) {
            float f16 = this.N;
            float f17 = this.P;
            if (f16 == -85.0f || f17 == -1000.0f) {
                f16 = gm1.t0.Pa().f231676d;
                f17 = gm1.t0.Pa().f231677e;
            }
            rg0.j1.n().f345592b.g(new gm1.d0(strF, f17, f16, this.f89393g.g()));
            return;
        }
        cm1.j jVar2 = this.f89393g;
        if (jVar2 != null && jVar2.x0().f397587x > 1) {
            float f18 = this.N;
            if (f18 != -85.0f) {
                float f19 = this.P;
                if (f19 != -1000.0f) {
                    this.L = false;
                    rg0.j1.n().f345592b.g(new gm1.d0(strF, f19, f18, this.f89393g.g()));
                    return;
                }
            }
            if (this.L) {
                return;
            }
            this.L = true;
            if (this.K) {
                if (this.M == null) {
                    Q6();
                }
                T6();
                return;
            }
            return;
        }
        cm1.j jVar3 = this.f89393g;
        if (jVar3 != null) {
            jVar3.f0(null);
            M6();
            if (this.f89393g.i()) {
                ShareCardInfo shareCardInfoX0 = gm1.t0.Sa().x0(this.f89394h);
                if (shareCardInfoX0 != null) {
                    shareCardInfoX0.f0(null);
                    gm1.t0.Sa().update(shareCardInfoX0, this.f89394h);
                    return;
                }
                return;
            }
            CardInfo cardInfoG0 = gm1.t0.Ka().G0(this.f89394h);
            if (cardInfoG0 != null) {
                cardInfoG0.f0(null);
                gm1.t0.Ka().update(cardInfoG0, this.f89394h);
            }
        }
    }

    @Override // fm1.h
    public void L4(cm1.j jVar) throws Resources.NotFoundException {
        if (jVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardDetailUI", "cardInfo is empty, not to do onDataChange", null);
            return;
        }
        cm1.j jVar2 = this.f89393g;
        if (jVar2 == null || !jVar2.g().equals(jVar.g())) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardDetailUI", "is not the same card, not to do onDataChange", null);
            return;
        }
        qm1.g gVar = this.f89392f.f89559f;
        if (!(gVar == null ? false : ((qm1.a) gVar).f338067d)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardDetailUI", "because the card is not accept, not to do onDataChange", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardDetailUI", "onDataChange", null);
        this.f89393g = jVar;
        this.f89394h = jVar.g();
        if (this.f89393g.K() && gm1.t0.da().c()) {
            gm1.t0.da().a(this.f89393g.g());
        }
        M6();
    }

    public final void L6() {
        o06 o06Var = new o06();
        String str = this.f89405v;
        o06Var.f406176d = str;
        o06Var.f406177e = this.f89406w;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardDetailUI", "GetCardItemInfo templateId:%s", str);
        rg0.j1.n().f345592b.g(new gm1.h0(this.f89394h, this.C, this.f89395i, this.f89397n, this.f89398o, this.f89399p, this.D, this.f89400q, o06Var));
    }

    public final void M6() throws Resources.NotFoundException {
        p0 p0Var = this.A;
        p0Var.f89725a = this.C;
        p0Var.f89726b = this.E;
        p0Var.f89727c = this.f89394h;
        b0 b0Var = this.f89392f;
        cm1.j jVar = this.f89393g;
        ArrayList arrayList = this.B;
        b0Var.E = jVar;
        b0Var.U = p0Var;
        b0Var.F = arrayList;
        if (jVar != null && jVar.d()) {
            b0Var.f89568r.f89762g = true;
        }
        this.f89392f.e();
        gm1.t0.fa().f231688i = this.f89393g;
    }

    @Override // fm1.a0
    public void N2(String str, fm1.b0 b0Var, String str2) {
        if (!TextUtils.isEmpty(str) && !str.equals(this.f89394h)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardDetailUI", "onMarkFail(), the mark card id is diff from current id!", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardDetailUI", "onMarkFail()", null);
        this.f89402s = false;
        this.f89403t = false;
        V6(false);
        if (TextUtils.isEmpty(str2)) {
            str2 = getString(R.string.atz);
        }
        um1.r.c(this, str2);
    }

    public final void N6(boolean z16, int i16) {
        if (i16 == 1) {
            Intent intent = new Intent();
            intent.putExtra("key_code", this.Q);
            intent.putExtra("key_card_id", this.f89394h);
            intent.putExtra("key_finish_action", i16);
            setResult(-1, intent);
            if (z16) {
                finish();
                return;
            }
            return;
        }
        int i17 = this.E;
        if ((i17 == 7 || i17 == 8 || i17 == 16 || i17 == 26) && this.C == 3) {
            Intent intent2 = new Intent();
            intent2.putExtra("key_code", this.Q);
            if (i16 > 0) {
                intent2.putExtra("key_card_id", this.f89394h);
                intent2.putExtra("key_finish_action", i16);
            }
            setResult(-1, intent2);
            if (z16) {
                finish();
                return;
            }
            return;
        }
        if ((i17 != 7 || this.C != 7) && ((i17 != 16 || this.C != 16) && ((i17 != 8 || this.C != 8) && (i17 != 26 || this.C != 26)))) {
            if (z16) {
                finish();
            }
        } else {
            setResult(0);
            if (z16) {
                finish();
            }
        }
    }

    public final void O6(int i16, String str, int i17, String str2) throws Resources.NotFoundException {
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardDetailUI", "handleAcceptError, errCode = " + i16 + " errMsg = " + str + " ret_code:" + i17 + " ret_msg:" + str2, null);
        if (i17 == 10000) {
            if (TextUtils.isEmpty(str2)) {
                str2 = getString(R.string.ar_);
            }
            this.f89393g.q0().f416314d = 4;
            M6();
        } else if (i17 == 10001) {
            if (TextUtils.isEmpty(str2)) {
                str2 = getString(R.string.ard);
            }
            this.f89393g.q0().f416314d = 5;
            M6();
        } else if (i17 == 10002) {
            if (TextUtils.isEmpty(str2)) {
                str2 = getString(R.string.aug);
            }
        } else if (TextUtils.isEmpty(str2)) {
            str2 = getString(R.string.ar8);
        }
        um1.r.c(this, str2);
    }

    public final void P6() {
        int i16 = this.C;
        this.E = i16;
        p0 p0Var = new p0();
        this.A = p0Var;
        p0Var.f89725a = i16;
        p0Var.f89726b = i16;
        p0Var.f89727c = this.f89394h;
        p0Var.f89728d = this.f89395i;
        p0Var.f89730f = this.f89397n;
        p0Var.f89729e = this.f89396m;
        this.A.getClass();
        p0 p0Var2 = this.A;
        p0Var2.f89731g = this.f89401r;
        p0Var2.f89732h = getIntent().getIntExtra("key_from_appbrand_type", 0);
    }

    public final void Q6() {
        ((n20.e) ((o20.g) bv4.n0.c(o20.g.class))).getClass();
        this.M = ru0.p.d();
    }

    public final void R6(fm1.b0 b0Var) throws ClassNotFoundException {
        if (this.f89392f.V) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardDetailUI", "UI is pause, not to jumpMarkUI()", null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardDetailUI", "jumpMarkUI()", null);
            this.f89392f.a(this.f89404u, b0Var, true);
        }
    }

    public final void S6(int i16) {
        int i17 = this.E;
        if (i17 != 7 && i17 != 16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardDetailUI", "mPreviousScene != ConstantsProtocal.MM_CARD_ITEM_FROM_SCENE_JSAPI and mPreviousScene != ConstantsProtocal.MM_CARD_ITEM_FROM_SCENE_NEARBY_PEOPLE_JSAPI ,don't push accept event", null);
            return;
        }
        LinkedList linkedList = new LinkedList();
        gm1.g gVar = new gm1.g();
        gVar.f407578d = this.f89393g.f();
        gVar.f407579e = this.f89397n;
        gVar.f254414f = this.Q;
        linkedList.add(gVar);
        AcceptCouponCardEvent acceptCouponCardEvent = new AcceptCouponCardEvent();
        dl.b bVar = acceptCouponCardEvent.f51308g;
        bVar.f212355b = i16;
        if (i16 == -1) {
            bVar.f212354a = um1.v.b(linkedList, true, this.E);
        } else {
            bVar.f212354a = um1.v.b(linkedList, false, this.E);
        }
        acceptCouponCardEvent.e();
    }

    public final void T6() {
        ((sb0.e3) ((tb0.u0) bv4.n0.c(tb0.u0.class))).getClass();
        sv3 sv3VarI = mh4.l2.i();
        if (this.N == -85.0f && this.P == -1000.0f) {
            if (sv3VarI != null) {
                this.N = sv3VarI.f410223e;
                this.P = sv3VarI.f410222d;
            } else {
                this.N = 0.0f;
                this.P = 0.0f;
            }
            fm1.g0 g0VarPa = gm1.t0.Pa();
            float f16 = this.N;
            float f17 = this.P;
            g0VarPa.f231676d = f16;
            g0VarPa.f231677e = f17;
            g0VarPa.f231678f = System.currentTimeMillis() / 1000;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardDetailUI", "refreshLbs lbsLatitude:%s\uff0clbsLongitude\uff1a%s", Float.valueOf(this.N), Float.valueOf(this.P));
        float f18 = this.P;
        float f19 = this.N;
        fm1.p pVar = this.R;
        synchronized (pVar.f231720i) {
            pVar.f231723o = f19;
            pVar.f231724p = f18;
        }
        if (this.L) {
            K6();
            this.L = false;
        }
        ru0.e eVar = this.M;
        if (eVar != null) {
            ((ru0.p) eVar).k(this.S);
        }
    }

    public final void U6() {
        rg0.j1.n().f345592b.a(1057, this);
        rg0.j1.n().f345592b.a(1037, this);
        rg0.j1.n().f345592b.a(1058, this);
        rg0.j1.n().f345592b.a(1045, this);
        rg0.j1.n().f345592b.a(i51.l.CTRL_INDEX, this);
        rg0.j1.n().f345592b.a(1099, this);
        rg0.j1.n().f345592b.a(com.tencent.mm.plugin.appbrand.jsapi.lbs.r0.CTRL_INDEX, this);
        rg0.j1.n().f345592b.a(1051, this);
        rg0.j1.n().f345592b.a(com.tencent.mm.plugin.appbrand.jsapi.webview.s.CTRL_INDEX, this);
    }

    public final void V6(boolean z16) {
        if (z16) {
            this.f89391e = com.tencent.mm.ui.widget.dialog.r3.g(this, getString(R.string.ggc), true, 0, null);
            return;
        }
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f89391e;
        if (r3Var == null || !r3Var.isShowing()) {
            return;
        }
        this.f89391e.dismiss();
        this.f89391e = null;
    }

    public final void W6() {
        cm1.j jVar;
        if (this.f89390J || (jVar = this.f89393g) == null) {
            return;
        }
        this.f89390J = true;
        if (this.f89401r) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11324, "ShareCardDetailUI", Integer.valueOf(jVar.x0().f397566i), this.f89393g.f(), this.f89393g.g(), 0, Integer.valueOf(this.E), this.f89395i, Integer.valueOf(this.f89393g.m() ? 1 : 0), "");
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11324, "CardDetailView", Integer.valueOf(jVar.x0().f397566i), this.f89393g.f(), this.f89393g.g(), 0, Integer.valueOf(this.E), this.f89395i, Integer.valueOf(this.f89393g.m() ? 1 : 0), "");
        }
    }

    public final void X6() {
        rg0.j1.n().f345592b.s(1057, this);
        rg0.j1.n().f345592b.s(1037, this);
        rg0.j1.n().f345592b.s(1058, this);
        rg0.j1.n().f345592b.s(1045, this);
        rg0.j1.n().f345592b.s(i51.l.CTRL_INDEX, this);
        rg0.j1.n().f345592b.s(1099, this);
        rg0.j1.n().f345592b.s(com.tencent.mm.plugin.appbrand.jsapi.lbs.r0.CTRL_INDEX, this);
        rg0.j1.n().f345592b.s(1051, this);
        rg0.j1.n().f345592b.s(com.tencent.mm.plugin.appbrand.jsapi.webview.s.CTRL_INDEX, this);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.pc;
    }

    @Override // fm1.a0
    public void i4(String str, fm1.b0 b0Var) throws Resources.NotFoundException, ClassNotFoundException {
        if (!TextUtils.isEmpty(str) && !str.equals(this.f89394h)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardDetailUI", "onMarkSuccess(), the mark card id is diff from current id!", null);
            return;
        }
        V6(false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardDetailUI", "onMarkSuccess()", null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardDetailUI", "markSucc:" + b0Var.f231646b + " markCardId: " + b0Var.f231647c, null);
        this.f89403t = false;
        if (b0Var.f231646b != 1) {
            this.f89402s = false;
            um1.r.c(this, getString(R.string.au0));
            return;
        }
        if (TextUtils.isEmpty(b0Var.f231647c) || this.f89393g.g().equals(b0Var.f231647c)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardDetailUI", "markCardId is same as now id!", null);
            this.f89402s = true;
            R6(b0Var);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardDetailUI", "markCardId is diff as now id!", null);
        if (this.f89393g.i()) {
            ShareCardInfo shareCardInfoX0 = gm1.t0.Sa().x0(b0Var.f231647c);
            if (shareCardInfoX0 == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardDetailUI", "The mark card id not exist the card info in DB!\uff0c mark failed!", null);
                um1.r.c(this, getString(R.string.atz));
                this.f89402s = false;
                return;
            }
            this.f89393g = shareCardInfoX0;
            this.f89394h = b0Var.f231647c;
            M6();
            fm1.i iVarFa = gm1.t0.fa();
            cm1.j jVar = this.f89393g;
            iVarFa.f231688i = jVar;
            if (iVarFa.f231689m && jVar != null && jVar.g() != null && !jVar.g().equals(iVarFa.f231688i.g())) {
                iVarFa.f231689m = false;
            }
            if (iVarFa.f231684e != null) {
                for (int i16 = 0; i16 < ((ArrayList) iVarFa.f231684e).size(); i16++) {
                    WeakReference weakReference = (WeakReference) ((ArrayList) iVarFa.f231684e).get(i16);
                    if (weakReference != null) {
                        fm1.h hVar = (fm1.h) weakReference.get();
                        Boolean bool = (Boolean) iVarFa.f231685f.get(hVar);
                        if (hVar != null && bool != null && !bool.booleanValue()) {
                            hVar.L4(jVar);
                        }
                    }
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardDetailUI", "update the mCardInfo", null);
            this.f89402s = true;
            R6(b0Var);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:388:0x054b  */
    /* JADX WARN: Removed duplicated region for block: B:411:0x05b1  */
    /* JADX WARN: Removed duplicated region for block: B:415:0x05d5  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x05dc  */
    /* JADX WARN: Removed duplicated region for block: B:420:0x0648  */
    /* JADX WARN: Removed duplicated region for block: B:426:0x0667  */
    /* JADX WARN: Removed duplicated region for block: B:429:0x067a  */
    @Override // com.tencent.mm.ui.MMActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void initView() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1665
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.card.ui.CardDetailUI.initView():void");
    }

    @Override // fm1.f
    public void j1(int i16, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        um1.r.e(this, str, true);
    }

    @Override // fm1.h
    public void o5(String str) {
        qm1.g gVar = this.f89392f.f89559f;
        if (!(gVar == null ? false : ((qm1.a) gVar).f338067d)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardDetailUI", "because the card is not accept, not to do onStartConsumedSuccUI", null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardDetailUI", "onStartConsumedSuccUI", null);
            this.f89409z.post(new s(this, str));
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        this.I = System.currentTimeMillis();
        U6();
        fm1.i iVarFa = gm1.t0.fa();
        AppCompatActivity context = getContext();
        iVarFa.getClass();
        rg0.j1.n().f345592b.a(k51.e.CTRL_INDEX, iVarFa);
        gm1.t0.Ra().c(iVarFa);
        fm1.c cVarAa = gm1.t0.aa();
        if (cVarAa.f231654h == null) {
            cVarAa.f231654h = new ArrayList();
        }
        ((ArrayList) cVarAa.f231654h).add(new WeakReference(iVarFa));
        iVarFa.f231683d = new WeakReference(context);
        fm1.i iVarFa2 = gm1.t0.fa();
        if (iVarFa2.f231684e == null) {
            iVarFa2.f231684e = new ArrayList();
        }
        ((ArrayList) iVarFa2.f231684e).add(new WeakReference(this));
        fm1.c0 c0VarSa = gm1.t0.sa();
        if (c0VarSa.f231655d == null) {
            c0VarSa.f231655d = new ArrayList();
        }
        ((ArrayList) c0VarSa.f231655d).add(new WeakReference(this));
        fm1.g gVarDa = gm1.t0.da();
        gVarDa.getClass();
        rg0.j1.n().f345592b.a(j61.y1.CTRL_INDEX, gVarDa);
        gVarDa.f231667f.clear();
        gVarDa.f231668g = 0;
        fm1.g gVarDa2 = gm1.t0.da();
        if (gVarDa2.f231665d == null) {
            gVarDa2.f231665d = new ArrayList();
        }
        ((ArrayList) gVarDa2.f231665d).add(new WeakReference(this));
        initView();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        cm1.j jVar;
        fm1.m mVar;
        cm1.l lVar;
        fm1.i iVarFa = gm1.t0.fa();
        if (iVarFa.f231685f == null) {
            iVarFa.f231685f = new HashMap();
        }
        iVarFa.f231685f.remove(this);
        X6();
        gm1.t0.fa().f(this);
        fm1.i iVarFa2 = gm1.t0.fa();
        iVarFa2.getClass();
        rg0.j1.n().f345592b.s(k51.e.CTRL_INDEX, iVarFa2);
        gm1.t0.Ra().d(iVarFa2);
        fm1.c cVarAa = gm1.t0.aa();
        if (cVarAa.f231654h != null) {
            int i16 = 0;
            while (true) {
                if (i16 < ((ArrayList) cVarAa.f231654h).size()) {
                    WeakReference weakReference = (WeakReference) ((ArrayList) cVarAa.f231654h).get(i16);
                    if (weakReference != null && (lVar = (cm1.l) weakReference.get()) != null && lVar.equals(iVarFa2)) {
                        ((ArrayList) cVarAa.f231654h).remove(weakReference);
                        break;
                    }
                    i16++;
                } else {
                    break;
                }
            }
        }
        ((ArrayList) iVarFa2.f231684e).clear();
        iVarFa2.f231685f.clear();
        iVarFa2.f231687h.clear();
        iVarFa2.f231689m = false;
        gm1.t0.sa().f(this);
        gm1.t0.da().g(this);
        fm1.g gVarDa = gm1.t0.da();
        gVarDa.getClass();
        rg0.j1.n().f345592b.s(j61.y1.CTRL_INDEX, gVarDa);
        gVarDa.f231667f.clear();
        gVarDa.f231673o = false;
        gVarDa.f231666e = "";
        gVarDa.f231668g = 0;
        gVarDa.f231669h = 0;
        gVarDa.f231670i = 0;
        gVarDa.f231671m = 0;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardCodeMgr", "stopRequestCodeTimer!", null);
        com.tencent.mm.sdk.platformtools.e4 e4Var = gVarDa.f231674p;
        if (!e4Var.e()) {
            e4Var.d();
        }
        gVarDa.f();
        b0 b0Var = this.f89392f;
        fm1.k kVar = b0Var.H;
        kVar.f231699b = null;
        ((ArrayList) kVar.f231701d).clear();
        b0Var.H = null;
        x3 x3Var = b0Var.C;
        um1.a0.F(x3Var.f90060e);
        ArrayList arrayList = x3Var.f90071p;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            } else {
                um1.a0.F((Bitmap) arrayList.remove(size));
            }
        }
        arrayList.clear();
        if (x3Var.f90061f.isShowing()) {
            x3Var.f90061f.dismiss();
        }
        x3Var.f90061f = null;
        float f16 = x3Var.f90070o;
        WindowManager.LayoutParams attributes = x3Var.f90056a.getWindow().getAttributes();
        attributes.screenBrightness = f16;
        x3Var.f90056a.getWindow().setAttributes(attributes);
        x3Var.f90056a = null;
        x3Var.f90072q = null;
        b0Var.C = null;
        vm1.j jVar2 = b0Var.f89564n;
        if (jVar2 != null) {
            vm1.a aVar = (vm1.a) jVar2;
            aVar.f384586f = null;
            aVar.f384582b = null;
        }
        b0Var.f89558e.mmSetOnActivityResultCallback(null);
        b0Var.Y.dead();
        b0Var.f89560g.f365826a = null;
        b0Var.f89563m.f365826a = null;
        b0Var.f89562i.f365826a = null;
        b0Var.A.f365826a = null;
        tm1.m mVar2 = b0Var.B;
        if (mVar2 != null) {
            tm1.c cVar = (tm1.c) mVar2;
            cVar.f365826a = null;
            cVar.f365761e = null;
            cVar.f365762f = null;
        }
        tm1.m mVar3 = b0Var.f89570t;
        if (mVar3 != null) {
            mVar3.f365826a = null;
        }
        tm1.m mVar4 = b0Var.f89569s;
        if (mVar4 != null) {
            mVar4.f365826a = null;
        }
        tm1.m mVar5 = b0Var.f89571u;
        if (mVar5 != null) {
            mVar5.f365826a = null;
        }
        tm1.m mVar6 = b0Var.f89572v;
        if (mVar6 != null) {
            mVar6.f365826a = null;
        }
        tm1.m mVar7 = b0Var.f89573w;
        if (mVar7 != null) {
            mVar7.f365826a = null;
        }
        tm1.m mVar8 = b0Var.f89574x;
        if (mVar8 != null) {
            mVar8.f365826a = null;
        }
        tm1.m mVar9 = b0Var.f89575y;
        if (mVar9 != null) {
            mVar9.f365826a = null;
        }
        tm1.m mVar10 = b0Var.f89576z;
        if (mVar10 != null) {
            mVar10.f365826a = null;
        }
        tm1.i iVar = b0Var.f89566p;
        if (iVar != null) {
            iVar.f();
        }
        b0Var.f89559f = null;
        fm1.n nVarMa = gm1.t0.ma();
        if (nVarMa.f231706d != null) {
            int i17 = 0;
            while (true) {
                if (i17 < ((ArrayList) nVarMa.f231706d).size()) {
                    WeakReference weakReference2 = (WeakReference) ((ArrayList) nVarMa.f231706d).get(i17);
                    if (weakReference2 != null && (mVar = (fm1.m) weakReference2.get()) != null && mVar.equals(b0Var)) {
                        ((ArrayList) nVarMa.f231706d).remove(weakReference2);
                        break;
                    }
                    i17++;
                } else {
                    break;
                }
            }
        }
        fm1.n nVarMa2 = gm1.t0.ma();
        nVarMa2.f231708f = 0;
        nVarMa2.m();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardDynamicQrcodeOfflineMgr", "removeNetSceneListener!", null);
        rg0.j1.n().f345592b.s(1382, nVarMa2);
        rg0.j1.n().f345592b.s(com.tencent.mm.plugin.appbrand.jsapi.finder.e1.CTRL_INDEX, nVarMa2);
        this.G.cancel();
        ru0.e eVar = this.M;
        if (eVar != null) {
            ((ru0.p) eVar).k(this.S);
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.I;
        if (this.f89393g != null) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13219, "CardDetailView", Integer.valueOf(this.C), this.f89393g.f(), this.f89393g.g(), Long.valueOf(jCurrentTimeMillis));
        } else {
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            Integer numValueOf = Integer.valueOf(this.C);
            String str = this.f89394h;
            g0Var.c(13219, "CardDetailView", numValueOf, str, str, Long.valueOf(jCurrentTimeMillis));
        }
        if ((this.f89402s || this.f89403t) && (jVar = this.f89393g) != null && jVar.i()) {
            if (this.f89393g.w0()) {
                gm1.t0.sa().d(this.f89394h, 0, 0, 2);
            } else {
                gm1.t0.sa().d(this.f89394h, 0, 0, 1);
            }
        }
        fm1.p pVar = this.R;
        pVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardLbsOrBluetooth", "uninit", null);
        fm1.t tVar = pVar.f231727s;
        if (tVar != null) {
            BroadcastReceiver broadcastReceiver = tVar.f231744e;
            if (broadcastReceiver == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardLbsOrBluetooth", "bluetoothStateListener null, return", null);
            } else {
                com.tencent.mm.sdk.platformtools.a3.f181960a.unregisterReceiver(broadcastReceiver);
                tVar.f231744e = null;
            }
            pVar.f231727s = null;
        }
        pVar.f();
        pVar.f231731w = null;
        pVar.f231715d = null;
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 == 4) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardDetailUI", "onKeyDown finishUI", null);
            N6(false, -1);
        }
        return super.onKeyDown(i16, keyEvent);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        X6();
        super.onPause();
        boolean z16 = true;
        this.f89392f.V = true;
        gm1.t0.fa().e(this, false);
        ((a15.c0) ((vr.b2) bv4.n0.c(vr.b2.class))).fa(this, this);
        fm1.p pVar = this.R;
        if (!pVar.f231721m && !pVar.f231725q) {
            z16 = false;
        }
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardLbsOrBluetooth", "stop", null);
            fm1.t tVar = pVar.f231727s;
            if (tVar != null) {
                tVar.c();
            }
            pVar.f();
            rg0.j1.n().f345592b.s(2574, pVar);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        if (iArr == null || iArr.length <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardDetailUI", "onRequestPermissionsResult grantResults length 0. requestCode[%d], tid[%d]", Integer.valueOf(i16), Long.valueOf(Thread.currentThread().getId()));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardDetailUI", "onRequestPermissionsResult requestCode[%d],grantResults[%d] tid[%d]", Integer.valueOf(i16), Integer.valueOf(iArr[0]), Long.valueOf(Thread.currentThread().getId()));
        if (i16 != 69) {
            return;
        }
        if (iArr[0] != 0) {
            tw4.e1.B(this, getString(R.string.hhm), getString(R.string.hht), getString(R.string.g6z), getString(R.string.baz), false, new r(this), null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardDetailUI", "onMPermissionGranted LocationPermissionGranted " + this.K, null);
        if (this.K) {
            return;
        }
        this.K = true;
        Q6();
        if (this.M == null) {
            Q6();
        }
        T6();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        U6();
        T6();
        boolean z16 = false;
        this.f89392f.V = false;
        ((a15.c0) ((vr.b2) bv4.n0.c(vr.b2.class))).aa(this, this);
        gm1.t0.fa().e(this, true);
        if ((this.f89402s || this.f89403t) && this.f89393g.i()) {
            boolean zW0 = this.f89393g.w0();
            um1.e eVar = um1.e.CARDCODEREFRESHACTION_DOREFRESH;
            if (zW0) {
                gm1.t0.sa().d(this.f89394h, 0, 0, 2);
                Boolean bool = (Boolean) gm1.t0.fa().f231687h.get(this.f89394h);
                if (bool != null && bool.booleanValue()) {
                    z16 = true;
                }
                if (!z16 || TextUtils.isEmpty(gm1.t0.fa().f231690n)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardDetailUI", "onResume, not need launch succ ui or jsonRet is empty!", null);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardDetailUI", "onResume, do launch succ UI!", null);
                    o5(gm1.t0.fa().f231690n);
                }
                this.f89392f.f89566p.l(eVar);
            } else {
                gm1.t0.sa().d(this.f89394h, 0, 0, 1);
                tm1.i iVar = this.f89392f.f89566p;
                if (iVar != null) {
                    iVar.l(eVar);
                }
            }
        }
        if (this.R.f231718g) {
            this.R.d();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:328:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:523:0x0644  */
    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onSceneEnd(int r22, int r23, java.lang.String r24, com.tencent.mm.modelbase.n1 r25) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1623
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.card.ui.CardDetailUI.onSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):void");
    }

    @Override // fm1.f
    public void onSuccess() throws Resources.NotFoundException {
        tm1.i iVar = this.f89392f.f89566p;
        if (iVar instanceof tm1.y) {
            ((tm1.y) iVar).f365851l = gm1.t0.da().b();
            this.f89392f.e();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardDetailUI", "code get success", null);
    }

    @Override // fm1.a0
    public void q3(String str, fm1.b0 b0Var) {
        if (TextUtils.isEmpty(str) || str.equals(this.f89394h)) {
            this.f89402s = false;
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardDetailUI", "onUnmarkSuccess(), the mark card id is diff from current id!", null);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(a0.class);
    }

    @Override // com.tencent.mm.sdk.platformtools.i7
    public void t0(String str, long j16, boolean z16) {
        tm1.l0 l0Var;
        ViewGroup viewGroup;
        x3 x3Var;
        d5 d5Var;
        tm1.i iVar = this.f89392f.f89566p;
        if (iVar != null) {
            cm1.j jVar = iVar.f365789d;
            if (jVar == null || (l0Var = iVar.f365793h) == null || (viewGroup = iVar.f365792g) == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardBaseCodeView", "onScreenShot is error! mCardInfo or codeContainer or targetView is null ", null);
            } else {
                l0Var.c(viewGroup, jVar);
                if (iVar.f365789d.q0().f416323p == 2 && (x3Var = iVar.f365788c) != null && (d5Var = x3Var.f90061f) != null && d5Var.isShowing()) {
                    x3Var.f90061f.dismiss();
                }
            }
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16827, this.f89394h, Long.valueOf(System.currentTimeMillis() / 1000));
    }

    @Override // fm1.h
    public void t3() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardDetailUI", "onVibrate", null);
        this.G.vibrate(300L);
    }

    public final void x() {
        N6(true, -1);
    }

    @Override // fm1.h
    public void z4() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardDetailUI", "onFinishUI", null);
    }
}
