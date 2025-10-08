package com.tencent.mm.plugin.wallet_core.ui.ledger;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import com.tencent.mm.wallet_core.ui.r1;
import fe4.h;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import p55.d;
import ph5.b1;
import uf4.p;
import uf4.t;
import wf4.i;
import wf4.j;
import wf4.k;
import wf4.q;
import wf4.s;
import wf4.u1;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/wallet_core/ui/ledger/WalletLedgerDayDetailUI;", "Lcom/tencent/mm/wallet_core/ui/WalletBaseUI;", "<init>", "()V", "plugin-wxpay_release"}, k = 1, mv = {1, 9, 0})
@d(0)
/* loaded from: classes10.dex */
public final class WalletLedgerDayDetailUI extends WalletBaseUI {

    /* renamed from: f */
    public int f170381f;

    /* renamed from: g */
    public int f170382g;

    /* renamed from: i */
    public int f170384i;

    /* renamed from: m */
    public u1 f170385m;

    /* renamed from: o */
    public i f170387o;

    /* renamed from: p */
    public p f170388p;

    /* renamed from: q */
    public TextView f170389q;

    /* renamed from: r */
    public RecyclerView f170390r;

    /* renamed from: s */
    public TextView f170391s;

    /* renamed from: t */
    public LinearLayout f170392t;

    /* renamed from: e */
    public String f170380e = "";

    /* renamed from: h */
    public boolean f170383h = true;

    /* renamed from: n */
    public final List f170386n = new ArrayList();

    /* renamed from: u */
    public final q f170393u = new q(this);

    /* renamed from: v */
    public final s f170394v = new s(this);

    public final String L6(long j16, long j17) {
        double d16 = 100;
        String string = getContext().getString(R.string.lh3, r1.o(Math.abs(j17) / d16));
        o.f(string, "getString(...)");
        String string2 = getContext().getString(R.string.lh4, r1.o(Math.abs(j16) / d16));
        o.f(string2, "getString(...)");
        return string + "  " + string2;
    }

    public final void M6() {
        ArrayList arrayList = new ArrayList();
        t tVar = new t();
        tVar.f372693a = this.f170381f;
        tVar.f372694b = this.f170382g;
        arrayList.add(tVar);
        p pVar = this.f170388p;
        if (pVar == null) {
            o.o("ledgerDataCenter");
            throw null;
        }
        List listL = pVar.l(this.f170384i, arrayList);
        List list = this.f170386n;
        ArrayList arrayList2 = (ArrayList) list;
        arrayList2.clear();
        ArrayList arrayList3 = (ArrayList) listL;
        Iterator it = arrayList3.iterator();
        while (it.hasNext()) {
            t tVar2 = (t) it.next();
            tVar2.f372697e.size();
            Iterator it5 = ((TreeMap) b1.f(tVar2.f372697e, new wf4.p())).entrySet().iterator();
            while (it5.hasNext()) {
                arrayList2.add(new j(2, new k(), (uf4.q) ((Map.Entry) it5.next()).getValue()));
            }
        }
        if (arrayList3.isEmpty()) {
            TextView textView = this.f170391s;
            if (textView == null) {
                o.o("summarizeText");
                throw null;
            }
            textView.setText(L6(0L, 0L));
            LinearLayout linearLayout = this.f170392t;
            if (linearLayout == null) {
                o.o("noTradeLayout");
                throw null;
            }
            linearLayout.setVisibility(0);
            RecyclerView recyclerView = this.f170390r;
            if (recyclerView == null) {
                o.o("listView");
                throw null;
            }
            recyclerView.setVisibility(8);
        } else {
            TextView textView2 = this.f170391s;
            if (textView2 == null) {
                o.o("summarizeText");
                throw null;
            }
            textView2.setText(L6(((t) arrayList3.get(0)).f372696d, ((t) arrayList3.get(0)).f372695c));
            LinearLayout linearLayout2 = this.f170392t;
            if (linearLayout2 == null) {
                o.o("noTradeLayout");
                throw null;
            }
            linearLayout2.setVisibility(8);
            RecyclerView recyclerView2 = this.f170390r;
            if (recyclerView2 == null) {
                o.o("listView");
                throw null;
            }
            recyclerView2.setVisibility(0);
        }
        i iVar = this.f170387o;
        if (iVar == null) {
            AppCompatActivity context = getContext();
            o.f(context, "getContext(...)");
            i iVar2 = new i(context, list);
            this.f170387o = iVar2;
            String str = this.f170380e;
            o.g(str, "<set-?>");
            iVar2.f391660f = str;
            i iVar3 = this.f170387o;
            o.d(iVar3);
            iVar3.f391663i = false;
            i iVar4 = this.f170387o;
            o.d(iVar4);
            iVar4.f391664m = !this.f170383h;
            i iVar5 = this.f170387o;
            o.d(iVar5);
            iVar5.f391661g = 0;
            i iVar6 = this.f170387o;
            o.d(iVar6);
            iVar6.f391662h = 0;
            i iVar7 = this.f170387o;
            o.d(iVar7);
            iVar7.f391665n = new wf4.t(this);
            RecyclerView recyclerView3 = this.f170390r;
            if (recyclerView3 == null) {
                o.o("listView");
                throw null;
            }
            recyclerView3.setAdapter(this.f170387o);
            RecyclerView recyclerView4 = this.f170390r;
            if (recyclerView4 == null) {
                o.o("listView");
                throw null;
            }
            recyclerView4.setLayoutManager(new LinearLayoutManager(getContext()));
        } else {
            o.g(list, "<set-?>");
            iVar.f391659e = list;
        }
        i iVar8 = this.f170387o;
        o.d(iVar8);
        iVar8.notifyDataSetChanged();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.dm5;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        View viewFindViewById = findViewById(R.id.pym);
        o.f(viewFindViewById, "findViewById(...)");
        ((LinearLayout) viewFindViewById).setOnClickListener(this.f170393u);
        View viewFindViewById2 = findViewById(R.id.pyo);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f170389q = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.qxv);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f170390r = (RecyclerView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.q2t);
        o.f(viewFindViewById4, "findViewById(...)");
        this.f170391s = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.py5);
        o.f(viewFindViewById5, "findViewById(...)");
        this.f170392t = (LinearLayout) viewFindViewById5;
        TextView textView = this.f170389q;
        if (textView != null) {
            textView.setText(getContext().getString(p.f372672f.c(this.f170384i)));
        } else {
            o.o("typeText");
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0138  */
    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r8) {
        /*
            Method dump skipped, instructions count: 356
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.wallet_core.ui.ledger.WalletLedgerDayDetailUI.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        return true;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet set) {
        o.g(set, "set");
        super.superImportUIComponents(set);
        set.add(h.class);
    }
}
