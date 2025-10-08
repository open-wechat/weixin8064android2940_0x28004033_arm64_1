package com.tencent.mm.plugin.card.base;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import bv4.n0;
import cm1.b;
import cm1.f;
import cm1.g;
import cm1.h;
import cm1.i;
import cm1.j;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.card.model.CardInfo;
import com.tencent.mm.plugin.card.sharecard.ui.ShareCardListUI;
import com.tencent.mm.plugin.card.ui.CardDetailUI;
import com.tencent.mm.plugin.card.ui.k;
import com.tencent.mm.plugin.card.ui.r4;
import com.tencent.mm.plugin.card.ui.s2;
import com.tencent.mm.plugin.card.ui.t2;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.v9;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.mm.ui.y9;
import gm1.k0;
import gm1.m0;
import gm1.r;
import gm1.t0;
import gm1.z;
import i51.l;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import rg0.j1;
import ru0.c;
import ru0.e;
import ru0.p;
import tw4.e1;
import um1.d;
import wq4.zq;
import ww.z0;
import xp4.i1;
import xp4.s3;
import xp4.t3;

/* loaded from: classes13.dex */
public abstract class CardBaseUI extends MMActivity implements u0, v9 {

    /* renamed from: w */
    public static final /* synthetic */ int f89260w = 0;

    /* renamed from: i */
    public LinearLayout f89265i;

    /* renamed from: m */
    public LinearLayout f89266m;

    /* renamed from: q */
    public CardInfo f89270q;

    /* renamed from: r */
    public e f89271r;

    /* renamed from: e */
    public ListView f89261e = null;

    /* renamed from: f */
    public BaseAdapter f89262f = null;

    /* renamed from: g */
    public RelativeLayout f89263g = null;

    /* renamed from: h */
    public r3 f89264h = null;

    /* renamed from: n */
    public boolean f89267n = false;

    /* renamed from: o */
    public boolean f89268o = true;

    /* renamed from: p */
    public i f89269p = null;

    /* renamed from: s */
    public float f89272s = -85.0f;

    /* renamed from: t */
    public float f89273t = -1000.0f;

    /* renamed from: u */
    public boolean f89274u = false;

    /* renamed from: v */
    public final c f89275v = new g(this);

    public BaseAdapter K6() {
        return new k(this, L6());
    }

    public r L6() {
        return r.NORMAL_TYPE;
    }

    public abstract void M6();

    public void N6() {
        ((n20.e) ((o20.g) n0.c(o20.g.class))).getClass();
        this.f89271r = p.d();
    }

    public boolean O6() {
        return true;
    }

    public boolean P6() {
        return !(this instanceof ShareCardListUI);
    }

    public void Q6() {
    }

    public void R6(CardInfo cardInfo) {
        this.f89270q = cardInfo;
        d.a(this, 0, this);
    }

    public void S6(j jVar, int i16) {
        Intent intent = new Intent(this, (Class<?>) CardDetailUI.class);
        intent.putExtra("key_card_id", jVar.g());
        intent.addFlags(131072);
        intent.putExtra("key_from_scene", 3);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/card/base/CardBaseUI", "onGotoCardDetailUI", "(Lcom/tencent/mm/plugin/card/base/ICardInfo;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        startActivity((Intent) arrayList.get(0));
        a.f(this, "com/tencent/mm/plugin/card/base/CardBaseUI", "onGotoCardDetailUI", "(Lcom/tencent/mm/plugin/card/base/ICardInfo;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        if (L6() == r.HOME_MEMBER_CARD_TYPE) {
            g0 g0Var = g0.INSTANCE;
            g0Var.c(11324, "ClickMemberCard", 0, "", "", 0, 0, "", 0, 0);
            g0Var.c(15767, Integer.valueOf(((Integer) j1.u().d().m(y2.USERINFO_CARD_HOME_PAGE_CARD_NUM_INT_SYNC, 3)).intValue()), Integer.valueOf(i16 + 1));
        } else if (L6() == r.MEMBER_CARD_TYPE) {
            g0.INSTANCE.c(11324, "ClickMemberCard", 0, "", "", 0, 1, "", 0, 0);
        }
    }

    public void T6() {
    }

    public void U6(j jVar, int i16) {
        if (!O6()) {
            m2.e("MicroMsg.CardBaseUI", "isItemClickable return false", null);
            return;
        }
        if (jVar == null) {
            m2.e("MicroMsg.CardBaseUI", "onListItemClick  item == null", null);
            return;
        }
        if (jVar.g().equals("PRIVATE_TICKET_TITLE") || jVar.g().equals("PRIVATE_INVOICE_TITLE")) {
            return;
        }
        if (jVar.c()) {
            S6(jVar, i16);
        } else {
            if (TextUtils.isEmpty(jVar.x0().A)) {
                return;
            }
            d.j(this, jVar.x0().A, 0);
        }
    }

    public void V6(j jVar) {
        if (!P6()) {
            m2.e("MicroMsg.CardBaseUI", "isItemClickable return false", null);
            return;
        }
        if (jVar == null) {
            m2.e("MicroMsg.CardBaseUI", "onListItemLongClick  item == null", null);
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (jVar.t()) {
            if (!x8.K0(jVar.x0().f397579s1)) {
                arrayList.add(jVar.x0().f397579s1);
            } else if (jVar.v0()) {
                arrayList.add(getResources().getString(R.string.au_));
            } else {
                arrayList.add(getResources().getString(R.string.au9));
            }
        }
        arrayList.add(getResources().getString(R.string.t0));
        e1.g(this, jVar.x0().f397589y, (String[]) arrayList.toArray(new String[arrayList.size()]), null, new cm1.e(this, jVar, jVar.g()));
    }

    public void W6() {
    }

    public void X6() {
    }

    public void Y6() {
    }

    public void Z6() {
        e eVar = this.f89271r;
        if (eVar != null) {
            ((p) eVar).k(this.f89275v);
        }
    }

    public void a7(boolean z16) {
        if (z16) {
            this.f89264h = r3.g(this, getString(R.string.zq), true, 0, null);
            return;
        }
        r3 r3Var = this.f89264h;
        if (r3Var == null || !r3Var.isShowing()) {
            return;
        }
        this.f89264h.dismiss();
        this.f89264h = null;
    }

    public void b7(String str, int i16, boolean z16) throws Resources.NotFoundException {
        CardInfo cardInfo = this.f89270q;
        if (cardInfo == null) {
            m2.e("MicroMsg.CardBaseUI", "showGiftConfirmDialog mCardInfo == null", null);
            return;
        }
        if (cardInfo.x0() == null) {
            m2.e("MicroMsg.CardBaseUI", "showGiftConfirmDialog mCardInfo.getCardTpInfo() == null", null);
            return;
        }
        StringBuilder sb6 = new StringBuilder();
        if (i16 == 0) {
            if (TextUtils.isEmpty(this.f89270q.Z().f409245d) || this.f89270q.v0()) {
                sb6.append(getString(R.string.jdx));
            } else {
                sb6.append(this.f89270q.Z().f409245d);
            }
            g0 g0Var = g0.INSTANCE;
            Integer numValueOf = Integer.valueOf(this.f89270q.x0().f397566i);
            CardInfo cardInfo2 = this.f89270q;
            g0Var.c(11582, "OperGift", 2, numValueOf, cardInfo2.field_card_tp_id, cardInfo2.field_card_id, str);
        } else if (i16 == 1) {
            sb6.append(getString(R.string.asi, this.f89270q.x0().f397589y));
            g0 g0Var2 = g0.INSTANCE;
            Integer numValueOf2 = Integer.valueOf(this.f89270q.x0().f397566i);
            CardInfo cardInfo3 = this.f89270q;
            g0Var2.c(11582, "OperGift", 3, numValueOf2, cardInfo3.field_card_tp_id, cardInfo3.field_card_id, str);
        }
        String str2 = this.f89270q.x0().f397569n + "\n" + this.f89270q.x0().f397568m;
        t3 t3Var = s3.f426108a;
        y9 controller = getController();
        String string = sb6.toString();
        String str3 = this.f89270q.x0().f397562e;
        String string2 = getResources().getString(R.string.ya);
        f fVar = new f(this, str, z16);
        ((z0) t3Var).getClass();
        i1.j(controller, string, str3, str2, null, false, string2, fVar);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.qa;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setBackBtn(new cm1.a(this));
        this.f89261e = (ListView) findViewById(android.R.id.list);
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.cho);
        this.f89263g = relativeLayout;
        if (relativeLayout != null) {
            this.f89261e.setEmptyView(relativeLayout);
        }
        this.f89265i = (LinearLayout) View.inflate(getBaseContext(), R.layout.qj, null);
        this.f89266m = (LinearLayout) View.inflate(getBaseContext(), R.layout.qg, null);
        this.f89261e.addHeaderView(this.f89265i);
        this.f89261e.addFooterView(this.f89266m);
        BaseAdapter baseAdapterK6 = K6();
        this.f89262f = baseAdapterK6;
        boolean z16 = baseAdapterK6 instanceof r4;
        this.f89261e.setAdapter((ListAdapter) baseAdapterK6);
        this.f89261e.setOnItemClickListener(new b(this));
        this.f89261e.setOnItemLongClickListener(new cm1.c(this));
        j1.n().f345592b.a(l.CTRL_INDEX, this);
        j1.n().f345592b.a(1046, this);
        BaseAdapter baseAdapter = this.f89262f;
        i lVar = baseAdapter instanceof k ? new com.tencent.mm.plugin.card.ui.l((k) baseAdapter) : baseAdapter instanceof pm1.k ? new pm1.l((pm1.k) baseAdapter) : new t2((s2) baseAdapter);
        this.f89269p = lVar;
        lVar.onCreate();
        M6();
    }

    @Override // com.tencent.mm.ui.qc
    public void mmOnActivityResult(int i16, int i17, Intent intent) throws Resources.NotFoundException {
        if (i16 == 0 && i17 == -1) {
            b7(intent.getStringExtra("Select_Conv_User"), 0, false);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        j1.n().f345592b.s(l.CTRL_INDEX, this);
        j1.n().f345592b.s(1046, this);
        i iVar = this.f89269p;
        if (iVar != null) {
            iVar.onDestroy();
        }
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.f89268o = false;
        j1.n().f345592b.s(1045, this);
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        if (iArr == null || iArr.length <= 0) {
            m2.j("MicroMsg.CardBaseUI", "onRequestPermissionsResult grantResults length 0. requestCode[%d], tid[%d]", Integer.valueOf(i16), Long.valueOf(Thread.currentThread().getId()));
            return;
        }
        m2.j("MicroMsg.CardBaseUI", "onRequestPermissionsResult requestCode[%d],grantResults[%d] tid[%d]", Integer.valueOf(i16), Integer.valueOf(iArr[0]), Long.valueOf(Thread.currentThread().getId()));
        if (i16 != 69) {
            return;
        }
        if (iArr.length <= 0 || iArr[0] != 0) {
            e1.B(this, getString(R.string.hhm), getString(R.string.hht), getString(R.string.g6z), getString(R.string.baz), false, new h(this), null);
        } else {
            Y6();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.f89268o = true;
        j1.n().f345592b.a(1045, this);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (i16 != 0 || i17 != 0) {
            a7(false);
            if (n1Var instanceof m0) {
                m0 m0Var = (m0) n1Var;
                int i18 = m0Var.f254471h;
                String string = m0Var.f254470g;
                if (i18 == 10000) {
                    if (TextUtils.isEmpty(string)) {
                        string = getString(R.string.asj);
                    }
                    str = string;
                }
            }
            if ((n1Var instanceof k0) || (n1Var instanceof om1.b) || !this.f89268o) {
                return;
            }
            um1.r.d(this, str, i17);
            return;
        }
        if (n1Var instanceof z) {
            a7(false);
            e1.S(this, getResources().getString(R.string.as6));
            t0.aa().a(4);
            this.f89269p.onNotify();
            Q6();
            return;
        }
        if (n1Var instanceof m0) {
            a7(false);
            m0 m0Var2 = (m0) n1Var;
            int i19 = m0Var2.f254471h;
            String string2 = m0Var2.f254470g;
            if (i19 == 10000) {
                if (TextUtils.isEmpty(string2)) {
                    string2 = getString(R.string.asj);
                }
                um1.r.d(this, string2, i19);
                return;
            }
            CardInfo cardInfo = this.f89270q;
            if (cardInfo != null) {
                zq zqVarQ0 = cardInfo.q0();
                zqVarQ0.f416314d = 3;
                this.f89270q.s0(zqVarQ0);
                if (!t0.Ka().update(this.f89270q, new String[0])) {
                    m2.e("MicroMsg.CardBaseUI", "update newSerial fail, cardId = %s", this.f89270q.field_card_id);
                }
            }
            this.f89269p.onNotify();
            Q6();
        }
    }
}
