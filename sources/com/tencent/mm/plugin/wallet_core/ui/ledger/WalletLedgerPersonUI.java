package com.tencent.mm.plugin.wallet_core.ui.ledger;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import com.tencent.mm.wallet_core.ui.r1;
import gl.rb;
import gl.sb;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import lt4.a;
import lt4.h0;
import lt4.u;
import of4.b;
import oq4.l;
import p55.d;
import r53.i3;
import rg0.j1;
import tw4.e1;
import uf4.p;
import uf4.r;
import ug0.h;
import ug0.k;
import wf4.h1;
import wf4.i1;
import wf4.k1;
import wf4.l1;
import wf4.n1;
import wf4.r0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/wallet_core/ui/ledger/WalletLedgerPersonUI;", "Lcom/tencent/mm/wallet_core/ui/WalletBaseUI;", "<init>", "()V", "plugin-wxpay_release"}, k = 1, mv = {1, 9, 0})
@d(0)
/* loaded from: classes10.dex */
public final class WalletLedgerPersonUI extends WalletBaseUI {

    /* renamed from: g, reason: collision with root package name */
    public long f170435g;

    /* renamed from: h, reason: collision with root package name */
    public int f170436h;

    /* renamed from: i, reason: collision with root package name */
    public int f170437i;

    /* renamed from: m, reason: collision with root package name */
    public int f170438m;

    /* renamed from: n, reason: collision with root package name */
    public int f170439n;

    /* renamed from: o, reason: collision with root package name */
    public int f170440o;

    /* renamed from: p, reason: collision with root package name */
    public p f170441p;

    /* renamed from: q, reason: collision with root package name */
    public Dialog f170442q;

    /* renamed from: r, reason: collision with root package name */
    public RecyclerView f170443r;

    /* renamed from: s, reason: collision with root package name */
    public TextView f170444s;

    /* renamed from: t, reason: collision with root package name */
    public TextView f170445t;

    /* renamed from: e, reason: collision with root package name */
    public String f170433e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f170434f = "";

    /* renamed from: u, reason: collision with root package name */
    public final DialogInterface.OnCancelListener f170446u = new h1(this);

    public final void L6() {
        g0.INSTANCE.c(30027, 1, Integer.valueOf(this.f170435g > 0 ? 3 : 2), 12, 0, 0);
        Intent intent = new Intent();
        intent.putExtra("key_talker", this.f170433e);
        intent.putExtra("key_username", this.f170434f);
        l.j(getContext(), "wallet_core", ".ui.ledger.WalletLedgerPersonDetailUI", intent, null);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.dea;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public void hideLoading() {
        Dialog dialog = this.f170442q;
        if (dialog != null) {
            o.d(dialog);
            if (dialog.isShowing()) {
                Dialog dialog2 = this.f170442q;
                o.d(dialog2);
                dialog2.dismiss();
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        View viewFindViewById = findViewById(R.id.pyi);
        o.f(viewFindViewById, "findViewById(...)");
        this.f170443r = (RecyclerView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.pyj);
        o.f(viewFindViewById2, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById2;
        this.f170444s = textView;
        if (this.f170435g > 0) {
            textView.setText(getContext().getString(R.string.lhg));
        } else {
            textView.setText(getContext().getString(R.string.lhi));
        }
        View viewFindViewById3 = findViewById(R.id.py6);
        o.f(viewFindViewById3, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById3;
        this.f170445t = textView2;
        textView2.setOnClickListener(new l1(this));
        TextView textView3 = this.f170445t;
        if (textView3 == null) {
            o.o("allTradeBtn");
            throw null;
        }
        r1.d(textView3);
        int i16 = this.f170440o;
        if (i16 == 1) {
            TextView textView4 = this.f170445t;
            if (textView4 == null) {
                o.o("allTradeBtn");
                throw null;
            }
            textView4.setText(getContext().getString(R.string.f49291lh5));
        } else if (i16 != 2) {
            TextView textView5 = this.f170445t;
            if (textView5 == null) {
                o.o("allTradeBtn");
                throw null;
            }
            textView5.setText(getContext().getString(R.string.lo_));
        } else {
            TextView textView6 = this.f170445t;
            if (textView6 == null) {
                o.o("allTradeBtn");
                throw null;
            }
            textView6.setText(getContext().getString(R.string.lo9));
        }
        RecyclerView recyclerView = this.f170443r;
        if (recyclerView != null) {
            recyclerView.post(new n1(this));
        } else {
            o.o("detailListView");
            throw null;
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        c1 c1VarA;
        r rVar;
        c1 c1VarA2;
        super.onCreate(bundle);
        setActionbarColor(getResources().getColor(R.color.aaw));
        hideActionbarLine();
        setMMTitle("");
        m2.j("MicroMsg.WalletLedgerPersonUI", "onCreate", null);
        String stringExtra = getIntent().getStringExtra("key_talker");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f170433e = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("key_username");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.f170434f = stringExtra2;
        this.f170435g = getIntent().getLongExtra("key_amount", 0L);
        this.f170436h = getIntent().getIntExtra("key_date", 0);
        this.f170437i = getIntent().getIntExtra("key_from_date", 0);
        this.f170438m = getIntent().getIntExtra("key_to_date", 0);
        this.f170439n = getIntent().getIntExtra("key_select_type", 0);
        d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(this.f170434f, true);
        if (d3VarN != null) {
            this.f170440o = d3VarN.I;
        }
        initView();
        p pVarA = p.f372672f.a(this.f170433e);
        this.f170441p = pVarA;
        pVarA.p(new i1());
        int i16 = this.f170436h;
        if (i16 > 0) {
            p pVar = this.f170441p;
            if (pVar == null) {
                o.o("ledgerDataCenter");
                throw null;
            }
            int i17 = this.f170439n;
            String username = this.f170434f;
            o.g(username, "username");
            rVar = new r();
            h0 h0VarJ = sb.f252517r.j(pVar.f372674a);
            a aVar = sb.f252519t;
            u uVar = (u) h0VarJ.d(aVar.i(Integer.valueOf(i16)));
            uVar.f(sb.f252521v.j(username));
            a aVar2 = sb.f252523x;
            uVar.f(aVar2.o(0));
            if (i17 > 0) {
                uVar.f(sb.f252522w.i(Integer.valueOf(i17)));
            }
            rb rbVar = new rb();
            rbVar.d();
            rbVar.c();
            ((LinkedList) rbVar.f252301a).add(aVar);
            rbVar.f();
            ((LinkedList) rbVar.f252301a).add(sb.f252522w);
            ((LinkedList) rbVar.f252301a).add(aVar2);
            rbVar.e();
            rbVar.f252302b = uVar;
            rbVar.b();
            lt4.g0 g0VarA = rbVar.a();
            synchronized (k.f372755i) {
                j1.b().c();
                if (!k.class.isAssignableFrom(b.class)) {
                    throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
                }
                c1VarA2 = new androidx.lifecycle.j1(j1.b().f345549g, new h()).a(b.class);
            }
            Iterator it = ((ArrayList) g0VarA.k(((b) c1VarA2).L2(), sb.class)).iterator();
            while (it.hasNext()) {
                sb sbVar = (sb) it.next();
                uf4.u uVar2 = new uf4.u();
                uVar2.f372698a = sbVar.y0();
                String strK0 = sbVar.K0();
                o.f(strK0, "getTradeUser(...)");
                uVar2.f372699b = strK0;
                uVar2.f372701d = sbVar.E0();
                uVar2.f372702e = sbVar.J0();
                uVar2.f372703f = sbVar.D0();
                if (sbVar.I0() == 1) {
                    rVar.f372685b += sbVar.G0();
                    uVar2.f372700c += sbVar.G0();
                    ((ArrayList) rVar.f372687d).add(uVar2);
                } else {
                    rVar.f372684a -= sbVar.G0();
                    uVar2.f372700c -= sbVar.G0();
                    ((ArrayList) rVar.f372686c).add(uVar2);
                }
            }
        } else {
            p pVar2 = this.f170441p;
            if (pVar2 == null) {
                o.o("ledgerDataCenter");
                throw null;
            }
            int i18 = this.f170439n;
            String username2 = this.f170434f;
            int i19 = this.f170437i;
            int i26 = this.f170438m;
            o.g(username2, "username");
            r rVar2 = new r();
            h0 h0VarJ2 = sb.f252517r.j(pVar2.f372674a);
            a aVar3 = sb.f252519t;
            u uVar3 = (u) h0VarJ2.d(aVar3.n(Integer.valueOf(i19)));
            uVar3.f(aVar3.w(Integer.valueOf(i26)));
            uVar3.f(sb.f252521v.j(username2));
            a aVar4 = sb.f252523x;
            uVar3.f(aVar4.o(0));
            if (i18 > 0) {
                uVar3.f(sb.f252522w.i(Integer.valueOf(i18)));
            }
            rb rbVar2 = new rb();
            rbVar2.d();
            rbVar2.c();
            ((LinkedList) rbVar2.f252301a).add(aVar3);
            rbVar2.f();
            ((LinkedList) rbVar2.f252301a).add(sb.f252522w);
            ((LinkedList) rbVar2.f252301a).add(aVar4);
            rbVar2.e();
            rbVar2.f252302b = uVar3;
            rbVar2.b();
            lt4.g0 g0VarA2 = rbVar2.a();
            synchronized (k.f372755i) {
                j1.b().c();
                if (!k.class.isAssignableFrom(b.class)) {
                    throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
                }
                c1VarA = new androidx.lifecycle.j1(j1.b().f345549g, new h()).a(b.class);
            }
            Iterator it5 = ((ArrayList) g0VarA2.k(((b) c1VarA).L2(), sb.class)).iterator();
            while (it5.hasNext()) {
                sb sbVar2 = (sb) it5.next();
                uf4.u uVar4 = new uf4.u();
                uVar4.f372698a = sbVar2.y0();
                String strK02 = sbVar2.K0();
                o.f(strK02, "getTradeUser(...)");
                uVar4.f372699b = strK02;
                uVar4.f372701d = sbVar2.E0();
                uVar4.f372702e = sbVar2.J0();
                uVar4.f372703f = sbVar2.D0();
                if (sbVar2.I0() == 1) {
                    rVar2.f372685b += sbVar2.G0();
                    uVar4.f372700c += sbVar2.G0();
                    ((ArrayList) rVar2.f372687d).add(uVar4);
                } else {
                    rVar2.f372684a -= sbVar2.G0();
                    uVar4.f372700c -= sbVar2.G0();
                    ((ArrayList) rVar2.f372686c).add(uVar4);
                }
            }
            rVar = rVar2;
        }
        List list = rVar.f372687d;
        if (this.f170435g < 0) {
            list = rVar.f372686c;
        }
        AppCompatActivity context = getContext();
        o.f(context, "getContext(...)");
        r0 r0Var = new r0(context, list);
        r0Var.f391718f = this.f170440o;
        String str = this.f170433e;
        o.g(str, "<set-?>");
        r0Var.f391719g = str;
        String str2 = this.f170434f;
        o.g(str2, "<set-?>");
        r0Var.f391720h = str2;
        r0Var.f391721i = this.f170436h;
        r0Var.f391722m = this.f170437i;
        r0Var.f391723n = this.f170438m;
        r0Var.f391724o = this.f170435g;
        r0Var.f391726q = new wf4.j1(this);
        RecyclerView recyclerView = this.f170443r;
        if (recyclerView == null) {
            o.o("detailListView");
            throw null;
        }
        recyclerView.setAdapter(r0Var);
        RecyclerView recyclerView2 = this.f170443r;
        if (recyclerView2 == null) {
            o.o("detailListView");
            throw null;
        }
        recyclerView2.setLayoutManager(new LinearLayoutManager(getContext()));
        RecyclerView recyclerView3 = this.f170443r;
        if (recyclerView3 != null) {
            recyclerView3.f(new k1(this));
        } else {
            o.o("detailListView");
            throw null;
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        return true;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public void showLoading() {
        Dialog dialog = this.f170442q;
        if (dialog == null) {
            this.f170442q = e1.P(this, "", getString(R.string.ggd), false, true, this.f170446u);
            return;
        }
        o.d(dialog);
        if (dialog.isShowing()) {
            return;
        }
        Dialog dialog2 = this.f170442q;
        o.d(dialog2);
        dialog2.show();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet set) {
        o.g(set, "set");
        super.superImportUIComponents(set);
        set.add(fe4.h.class);
    }
}
