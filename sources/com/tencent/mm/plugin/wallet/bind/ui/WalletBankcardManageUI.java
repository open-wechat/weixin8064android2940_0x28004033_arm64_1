package com.tencent.mm.plugin.wallet.bind.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.KindaBindCardEvent;
import com.tencent.mm.autogen.events.WalletGetBulletinEvent;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.x2;
import com.tencent.mm.wallet_core.model.i1;
import com.tencent.mm.wallet_core.model.n1;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import com.tencent.mm.wallet_core.ui.WcPayBannerView;
import com.tencent.mm.wallet_core.ui.r1;
import dl.ei;
import dl.i10;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import me4.f1;
import org.json.JSONException;
import org.json.JSONObject;
import pb0.a3;
import rf4.k0;
import rf4.x1;
import rg0.j1;

/* loaded from: classes10.dex */
public class WalletBankcardManageUI extends WalletBaseUI {

    /* renamed from: z */
    public static final /* synthetic */ int f168530z = 0;

    /* renamed from: o */
    public TextView f168538o;

    /* renamed from: p */
    public View f168539p;

    /* renamed from: q */
    public View f168540q;

    /* renamed from: r */
    public View f168541r;

    /* renamed from: s */
    public CdnImageView f168542s;

    /* renamed from: t */
    public TextView f168543t;

    /* renamed from: u */
    public k0 f168544u;

    /* renamed from: v */
    public WcPayBannerView f168545v;

    /* renamed from: e */
    public final ArrayList f168531e = new ArrayList();

    /* renamed from: f */
    public final ArrayList f168532f = new ArrayList();

    /* renamed from: g */
    public x1 f168533g = null;

    /* renamed from: h */
    public ListView f168534h = null;

    /* renamed from: i */
    public ListView f168535i = null;

    /* renamed from: m */
    public c f168536m = null;

    /* renamed from: n */
    public c f168537n = null;

    /* renamed from: w */
    public final View.OnClickListener f168546w = new v(this);

    /* renamed from: x */
    public final AdapterView.OnItemClickListener f168547x = new w(this);

    /* renamed from: y */
    public final IListener f168548y = new IListener<KindaBindCardEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.wallet.bind.ui.WalletBankcardManageUI.9
        public AnonymousClass9(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 572563856;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            KindaBindCardEvent kindaBindCardEvent = (KindaBindCardEvent) iEvent;
            m2.j("MicroMsg.WalletBankcardManageUI", "KindaBindCardEvent callback", null);
            if (kindaBindCardEvent == null) {
                return false;
            }
            i1.a();
            WalletBankcardManageUI walletBankcardManageUI = WalletBankcardManageUI.this;
            ei eiVar = kindaBindCardEvent.f51801g;
            if (eiVar != null) {
                if (eiVar.f212703a) {
                    m2.j("MicroMsg.WalletBankcardManageUI", "KindaBindCardEvent bindCard Succ", null);
                    walletBankcardManageUI.M6(false);
                } else {
                    m2.j("MicroMsg.WalletBankcardManageUI", "KindaBindCardEvent bindCard Cancel", null);
                }
            }
            walletBankcardManageUI.f168548y.dead();
            return true;
        }
    };

    /* renamed from: com.tencent.mm.plugin.wallet.bind.ui.WalletBankcardManageUI$9 */
    public class AnonymousClass9 extends IListener<KindaBindCardEvent> {
        public AnonymousClass9(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 572563856;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            KindaBindCardEvent kindaBindCardEvent = (KindaBindCardEvent) iEvent;
            m2.j("MicroMsg.WalletBankcardManageUI", "KindaBindCardEvent callback", null);
            if (kindaBindCardEvent == null) {
                return false;
            }
            i1.a();
            WalletBankcardManageUI walletBankcardManageUI = WalletBankcardManageUI.this;
            ei eiVar = kindaBindCardEvent.f51801g;
            if (eiVar != null) {
                if (eiVar.f212703a) {
                    m2.j("MicroMsg.WalletBankcardManageUI", "KindaBindCardEvent bindCard Succ", null);
                    walletBankcardManageUI.M6(false);
                } else {
                    m2.j("MicroMsg.WalletBankcardManageUI", "KindaBindCardEvent bindCard Cancel", null);
                }
            }
            walletBankcardManageUI.f168548y.dead();
            return true;
        }
    }

    public void L6(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        new y(this, bundle).run();
    }

    public void M6(boolean z16) {
        if (z16) {
            doSceneForceProgress(new jf4.e0(null, 12));
        } else {
            doSceneProgress(new jf4.e0(null, 12), false);
        }
    }

    public c N6() {
        return new c(this, this.f168531e);
    }

    public void O6(Bankcard bankcard) {
        String str;
        j1.i();
        String str2 = (String) j1.u().d().m(y2.USERINFO_WALLET_BANKCARD_DETAIL_URL_STRING_SYNC, "");
        if (x8.K0(str2)) {
            m2.e("MicroMsg.WalletBankcardManageUI", "jumpToH5BankDetail :: url is null", null);
            return;
        }
        m2.j("MicroMsg.WalletBankcardManageUI", "jumpToH5BankDetail :: url is not null", null);
        Intent intent = new Intent();
        String str3 = String.format("bank_type=%s&card_tail=%s&bind_serial=%s", bankcard.field_bankcardType, bankcard.field_bankcardTail, bankcard.field_bindSerial);
        if (str2.contains("?")) {
            str = str2 + "&" + str3;
        } else {
            str = str2 + "?" + str3;
        }
        intent.putExtra("rawUrl", str);
        intent.putExtra("disable_bounce_scroll", true);
        intent.putExtra(x2.f199149r, true);
        intent.putExtra("pay_report_scene", 1);
        r1.W(getContext(), intent);
    }

    public void P6(Bankcard bankcard) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("key_bankcard", bankcard);
        com.tencent.mm.wallet_core.a.j(this, je4.b.class, bundle, null);
    }

    public final void Q6() {
        rf4.l lVar;
        j1.i();
        String str = (String) j1.u().d().m(y2.USERINFO_WALLET_BIND_CARD_MENU_STRING_SYNC, "");
        if (x8.K0(str)) {
            lVar = null;
        } else {
            try {
                JSONObject jSONObject = new JSONObject(str);
                lVar = new rf4.l();
                lVar.f345059a = jSONObject.optInt("menu_jump_type", -1);
                lVar.f345060b = jSONObject.optString("menu_jump_url", "");
                lVar.f345061c = jSONObject.optString("menu_username", "");
                lVar.f345062d = jSONObject.optString("menu_path", "");
                lVar.f345063e = jSONObject.optString("menu_title", "");
                lVar.f345064f = jSONObject.optString("menu_icon_url", "");
                m2.j("BindCardMenu", "parse bind card menu, type: %s, title: %s", Integer.valueOf(lVar.f345059a), lVar.f345063e);
            } catch (JSONException e16) {
                m2.n("BindCardMenu", e16, "", new Object[0]);
            }
        }
        if (lVar == null || x8.K0(lVar.f345063e)) {
            View view = this.f168541r;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/wallet/bind/ui/WalletBankcardManageUI", "updateApplyCreditEntrance", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/wallet/bind/ui/WalletBankcardManageUI", "updateApplyCreditEntrance", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (!x8.K0(lVar.f345064f)) {
            this.f168542s.setUrl(lVar.f345064f);
        }
        this.f168543t.setText(lVar.f345063e);
        r1.d(this.f168543t);
        int i16 = lVar.f345059a;
        if (i16 == 1) {
            this.f168541r.setOnClickListener(new t(this, lVar));
            View view2 = this.f168541r;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/wallet/bind/ui/WalletBankcardManageUI", "updateApplyCreditEntrance", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/wallet/bind/ui/WalletBankcardManageUI", "updateApplyCreditEntrance", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (i16 == 2) {
            this.f168541r.setOnClickListener(new u(this, lVar));
            View view3 = this.f168541r;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/wallet/bind/ui/WalletBankcardManageUI", "updateApplyCreditEntrance", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/wallet/bind/ui/WalletBankcardManageUI", "updateApplyCreditEntrance", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        m2.s("MicroMsg.WalletBankcardManageUI", "unknown type: %d", Integer.valueOf(i16));
        View view4 = this.f168541r;
        ArrayList arrayList4 = new ArrayList();
        ThreadLocal threadLocal4 = je0.c.f279565a;
        arrayList4.add(8);
        Collections.reverse(arrayList4);
        ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/wallet/bind/ui/WalletBankcardManageUI", "updateApplyCreditEntrance", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/plugin/wallet/bind/ui/WalletBankcardManageUI", "updateApplyCreditEntrance", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void R6() {
        if (this.f168533g.s()) {
            this.f168538o.setEnabled(false);
        } else if (this.f168533g.y()) {
            this.f168538o.setEnabled(true);
        } else {
            this.f168538o.setEnabled(true);
        }
        ArrayList arrayList = this.f168531e;
        if (arrayList == null || arrayList.size() <= 0) {
            this.f168534h.setVisibility(8);
        } else {
            this.f168534h.setVisibility(0);
        }
        ArrayList arrayList2 = this.f168532f;
        if (arrayList2 == null || arrayList2.size() <= 0) {
            this.f168535i.setVisibility(8);
        } else {
            this.f168535i.setVisibility(0);
        }
        k0 k0Var = this.f168544u;
        if (k0Var == null || k0Var.field_is_show_entry != 1) {
            View view = this.f168540q;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/plugin/wallet/bind/ui/WalletBankcardManageUI", "updateView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/wallet/bind/ui/WalletBankcardManageUI", "updateView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            ((TextView) this.f168540q.findViewById(R.id.pc8)).setText(this.f168544u.field_title);
            k0 k0Var2 = this.f168544u;
            TextView textView = (TextView) findViewById(R.id.pcj);
            int i16 = k0Var2.field_red_dot_index;
            j1.i();
            if (((Integer) j1.u().d().m(y2.USERINFO_LOAN_ENTRANCE_RED_POINT_INT, -1)).intValue() < i16 && i16 > 0) {
                m2.j("MicroMsg.WalletBankcardManageUI", "red point update", null);
                textView.setVisibility(0);
            } else {
                textView.setVisibility(8);
            }
            TextView textView2 = (TextView) findViewById(R.id.pc7);
            if (k0Var2.field_is_overdue == 1) {
                m2.j("MicroMsg.WalletBankcardManageUI", "loanEntryInfo.is_overdue = true", null);
                textView2.setText(R.string.kge);
                textView2.setTextColor(getResources().getColor(R.color.a2y));
            } else if (!x8.K0(k0Var2.field_tips)) {
                m2.j("MicroMsg.WalletBankcardManageUI", "loanEntryInfo.tips not null", null);
                textView2.setText(k0Var2.field_tips);
            } else if (x8.K0(k0Var2.field_available_otb)) {
                textView2.setVisibility(8);
                View view2 = this.f168540q;
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList4.add(0);
                Collections.reverse(arrayList4);
                ie0.a.d(view2, arrayList4.toArray(), "com/tencent/mm/plugin/wallet/bind/ui/WalletBankcardManageUI", "updateView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/wallet/bind/ui/WalletBankcardManageUI", "updateView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                m2.j("MicroMsg.WalletBankcardManageUI", "loanEntryInfo.available_otb not null", null);
                int iIndexOf = k0Var2.field_available_otb.indexOf(".");
                String strSubstring = k0Var2.field_available_otb;
                if (iIndexOf > 0) {
                    strSubstring = strSubstring.substring(0, iIndexOf);
                }
                textView2.setText(getString(R.string.kgd, strSubstring));
            }
            textView2.setVisibility(0);
            View view22 = this.f168540q;
            ArrayList arrayList42 = new ArrayList();
            ThreadLocal threadLocal22 = je0.c.f279565a;
            arrayList42.add(0);
            Collections.reverse(arrayList42);
            ie0.a.d(view22, arrayList42.toArray(), "com/tencent/mm/plugin/wallet/bind/ui/WalletBankcardManageUI", "updateView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view22.setVisibility(((Integer) arrayList42.get(0)).intValue());
            ie0.a.f(view22, "com/tencent/mm/plugin/wallet/bind/ui/WalletBankcardManageUI", "updateView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.f168536m.c(arrayList);
        this.f168536m.notifyDataSetChanged();
        this.f168537n.c(arrayList2);
        this.f168537n.notifyDataSetChanged();
        this.f168538o.setEnabled(true);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean checkProcLife() {
        return false;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        if (!getIntent().getBooleanExtra("intent_finish_self", false)) {
            Intent intent = new Intent();
            intent.addFlags(67108864);
            m2.j("MicroMsg.WalletBankcardManageUI", " walletMallV2 switch is \uff1a%s", Boolean.TRUE);
            oq4.l.j(this, "mall", ".ui.MallIndexUIv2", intent, null);
        }
        super.finish();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d5l;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setBackBtn(new r(this));
        TextView textView = (TextView) findViewById(R.id.p_t);
        this.f168538o = textView;
        textView.setOnClickListener(new s(this));
        this.f168534h = (ListView) findViewById(R.id.aej);
        c cVarN6 = N6();
        this.f168536m = cVarN6;
        this.f168534h.setAdapter((ListAdapter) cVarN6);
        ListView listView = this.f168534h;
        AdapterView.OnItemClickListener onItemClickListener = this.f168547x;
        listView.setOnItemClickListener(onItemClickListener);
        this.f168535i = (ListView) findViewById(R.id.p3n);
        c cVar = new c(this, this.f168532f);
        this.f168537n = cVar;
        this.f168535i.setAdapter((ListAdapter) cVar);
        this.f168535i.setOnItemClickListener(onItemClickListener);
        View viewFindViewById = findViewById(R.id.pc1);
        this.f168539p = viewFindViewById;
        View.OnClickListener onClickListener = this.f168546w;
        viewFindViewById.setOnClickListener(onClickListener);
        View viewFindViewById2 = findViewById(R.id.pc6);
        this.f168540q = viewFindViewById2;
        viewFindViewById2.setOnClickListener(onClickListener);
        this.f168541r = findViewById(R.id.pc4);
        this.f168542s = (CdnImageView) findViewById(R.id.pc5);
        this.f168543t = (TextView) findViewById(R.id.pc3);
        Q6();
        WcPayBannerView wcPayBannerView = (WcPayBannerView) findViewById(R.id.pga);
        this.f168545v = wcPayBannerView;
        wcPayBannerView.a();
        final WalletGetBulletinEvent walletGetBulletinEvent = new WalletGetBulletinEvent();
        walletGetBulletinEvent.f52296g.f212979a = "4";
        walletGetBulletinEvent.f181874d = new Runnable() { // from class: com.tencent.mm.plugin.wallet.bind.ui.WalletBankcardManageUI$$a
            @Override // java.lang.Runnable
            public final void run() {
                int i16 = WalletBankcardManageUI.f168530z;
                WalletBankcardManageUI walletBankcardManageUI = this.f168549d;
                walletBankcardManageUI.getClass();
                WalletGetBulletinEvent walletGetBulletinEvent2 = walletGetBulletinEvent;
                i10 i10Var = walletGetBulletinEvent2.f52297h;
                if (i10Var.f213118d == 2) {
                    walletBankcardManageUI.f168545v.setBannerData(i10Var.f213119e);
                } else {
                    if (x8.K0(i10Var.f213115a)) {
                        m2.j("MicroMsg.WalletBankcardManageUI", "no bulletin data", null);
                        return;
                    }
                    TextView textView2 = (TextView) walletBankcardManageUI.findViewById(R.id.af7);
                    i10 i10Var2 = walletGetBulletinEvent2.f52297h;
                    r1.u0(null, textView2, i10Var2.f213115a, i10Var2.f213116b, i10Var2.f213117c);
                }
            }
        };
        walletGetBulletinEvent.e();
        addIconOptionMenu(0, R.raw.icons_outlined_more, new q(this));
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        fixStatusbar(true);
        super.onCreate(bundle);
        setContentViewVisibility(4);
        m2.j("MicroMsg.WalletBankcardManageUI", "index Oncreate", null);
        this.f168533g = f1.aa().da();
        setMMTitle(R.string.kn0);
        hideActionbarLine();
        initView();
        n1.d(5, 0);
        r1.s0(27, 1);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14422, 5);
        this.f168544u = ((a3) n0.c(a3.class)).Ma().f345172j;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f168536m.f168602g.a();
        this.f168537n.f168602g.a();
        this.f168548y.dead();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        if (this.f168533g.s()) {
            M6(true);
        } else {
            this.f168533g.i(this.f168531e, this.f168532f);
            if (this.f168533g.f345170h != null) {
                setContentViewVisibility(0);
            }
            M6(false);
        }
        R6();
        super.onResume();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        m2.j("MicroMsg.WalletBankcardManageUI", "onSceneEnd", null);
        if (i16 != 0 || i17 != 0 || !(n1Var instanceof jf4.e0)) {
            return false;
        }
        this.f168544u = ((a3) n0.c(a3.class)).Ma().f345172j;
        setContentViewVisibility(0);
        this.f168533g.i(this.f168531e, this.f168532f);
        R6();
        Q6();
        return true;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(com.tencent.mm.plugin.wallet_core.utils.a.class);
    }
}
