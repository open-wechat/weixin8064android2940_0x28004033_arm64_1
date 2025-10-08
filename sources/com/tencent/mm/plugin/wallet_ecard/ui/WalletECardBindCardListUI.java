package com.tencent.mm.plugin.wallet_ecard.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.KindaBindCardEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.model.i1;
import com.tencent.mm.wallet_core.model.n1;
import dl.ei;
import java.util.ArrayList;
import java.util.List;
import mq4.p;
import tw4.e1;
import wq4.k45;
import wq4.qc;

/* loaded from: classes10.dex */
public class WalletECardBindCardListUI extends WalletECardBaseUI {

    /* renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ int f170972p = 0;

    /* renamed from: e, reason: collision with root package name */
    public ListView f170973e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f170974f;

    /* renamed from: h, reason: collision with root package name */
    public e f170976h;

    /* renamed from: i, reason: collision with root package name */
    public int f170977i;

    /* renamed from: g, reason: collision with root package name */
    public final List f170975g = new ArrayList();

    /* renamed from: m, reason: collision with root package name */
    public boolean f170978m = true;

    /* renamed from: n, reason: collision with root package name */
    public final com.tencent.mm.wallet_core.g f170979n = new b(this);

    /* renamed from: o, reason: collision with root package name */
    public final IListener f170980o = new IListener<KindaBindCardEvent>(b0.f50648d) { // from class: com.tencent.mm.plugin.wallet_ecard.ui.WalletECardBindCardListUI.3
        {
            this.__eventId = 572563856;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            KindaBindCardEvent kindaBindCardEvent = (KindaBindCardEvent) iEvent;
            m2.j("MicroMsg.WalletECardBindCardListUI", "KindaBindCardEvent callback", null);
            if (kindaBindCardEvent == null) {
                return false;
            }
            i1.a();
            WalletECardBindCardListUI walletECardBindCardListUI = WalletECardBindCardListUI.this;
            ei eiVar = kindaBindCardEvent.f51801g;
            if (eiVar != null) {
                if (eiVar.f212703a) {
                    m2.j("MicroMsg.WalletECardBindCardListUI", "KindaBindCardEvent bindCard Succ", null);
                    qc qcVar = new qc();
                    qcVar.f408181e = eiVar.f212707e;
                    String str = eiVar.f212705c;
                    qcVar.f408185i = str;
                    qcVar.f408183g = eiVar.f212708f;
                    if (!x8.K0(str) && !x8.K0(qcVar.f408181e) && !x8.K0(qcVar.f408183g)) {
                        walletECardBindCardListUI.getNetController().d(qcVar);
                    }
                    int i16 = WalletECardBindCardListUI.f170972p;
                    walletECardBindCardListUI.M6();
                } else {
                    m2.j("MicroMsg.WalletECardBindCardListUI", "KindaBindCardEvent bindCard Cancel", null);
                }
                walletECardBindCardListUI.f170978m = false;
            }
            walletECardBindCardListUI.f170980o.dead();
            return true;
        }
    };

    public void L6() {
        Bundle bundle = new Bundle();
        if (this.f170977i == 3) {
            bundle.putInt("key_bind_scene", 18);
        } else {
            bundle.putInt("key_bind_scene", 19);
        }
        boolean z16 = true;
        bundle.putBoolean("key_need_bind_response", true);
        bundle.putBoolean("key_is_bind_bankcard", true);
        bundle.putString("key_pwd1", getInput().getString("key_pwd1"));
        m2.j("MicroMsg.WalletECardBindCardListUI", "start bind card, scene: %s", Integer.valueOf(this.f170977i));
        if (com.tencent.mm.wallet_core.b.a().b()) {
            this.f170980o.alive();
            n1.d(6, bundle.getInt("key_bind_scene"));
            i1.b(bundle.getInt("key_bind_scene"));
            ((p) n0.c(p.class)).startBindCardUseCase(this, bundle);
        } else {
            z16 = false;
        }
        if (z16) {
            return;
        }
        com.tencent.mm.wallet_core.a.j(this, bg4.a.class, bundle, this.f170979n);
    }

    public final void M6() {
        m2.j("MicroMsg.WalletECardBindCardListUI", "load Data", null);
        doSceneForceProgress(new ag4.j("WEB_DEBIT", this.f170977i));
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.a4t;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f170973e = (ListView) findViewById(R.id.afl);
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.a4u, (ViewGroup) this.f170973e, false);
        this.f170974f = (TextView) viewInflate.findViewById(R.id.d5r);
        this.f170973e.addHeaderView(viewInflate, null, false);
        e eVar = new e(this, null);
        this.f170976h = eVar;
        this.f170973e.setAdapter((ListAdapter) eVar);
        this.f170973e.setOnItemClickListener(new a(this));
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean needConfirmFinish() {
        return true;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setActionbarColor(getResources().getColor(R.color.aaw));
        hideActionbarLine();
        this.mNetSceneMgr.c(1988);
        int i16 = getInput().getInt("key_open_scene", 2);
        this.f170977i = i16;
        m2.j("MicroMsg.WalletECardBindCardListUI", "openScene: %d", Integer.valueOf(i16));
        setMMTitle("");
        initView();
        this.f170978m = true;
        M6();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.mNetSceneMgr.i(1988);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (!(n1Var instanceof ag4.j)) {
            return false;
        }
        ag4.j jVar = (ag4.j) n1Var;
        if (i16 != 0 || i17 != 0) {
            m2.s("MicroMsg.WalletECardBindCardListUI", "net error: %s", jVar);
            e1.E(getContext(), ag4.f.a(getContext(), str), "", false);
            return true;
        }
        if (!x8.K0(jVar.f3202f.f402879f)) {
            this.f170974f.setText(jVar.f3202f.f402879f);
        }
        k45 k45Var = jVar.f3202f;
        if (k45Var.f402877d != 0) {
            if (ag4.f.c(this, k45Var.f402881h)) {
                return true;
            }
            e1.E(getContext(), ag4.f.a(getContext(), jVar.f3202f.f402878e, str), "", false);
            return true;
        }
        m2.j("MicroMsg.WalletECardBindCardListUI", "banklist: %s", Integer.valueOf(k45Var.f402880g.size()));
        String str2 = jVar.f3202f.f402882i;
        getInput().putString("key_true_name", jVar.f3202f.f402882i);
        if (jVar.f3202f.f402880g.size() == 0) {
            m2.j("MicroMsg.WalletECardBindCardListUI", "no bind card, isGotoBindCardAfterNoBindCard: %s", Boolean.valueOf(this.f170978m));
            if (!this.f170978m) {
                return true;
            }
            L6();
            return true;
        }
        List list = this.f170975g;
        ((ArrayList) list).clear();
        ((ArrayList) list).addAll(jVar.f3202f.f402880g);
        this.f170976h.notifyDataSetChanged();
        return true;
    }
}
