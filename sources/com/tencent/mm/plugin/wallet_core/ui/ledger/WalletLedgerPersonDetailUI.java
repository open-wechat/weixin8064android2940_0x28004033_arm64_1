package com.tencent.mm.plugin.wallet_core.ui.ledger;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import com.tencent.mm.wallet_core.ui.r1;
import fe4.h;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import p55.d;
import ph5.n0;
import uf4.p;
import uf4.s;
import wf4.a1;
import wf4.b1;
import wf4.c1;
import wf4.d1;
import wf4.f1;
import wf4.g1;
import wf4.u;
import wf4.u1;
import wf4.y0;
import wf4.z0;
import xf4.s0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/wallet_core/ui/ledger/WalletLedgerPersonDetailUI;", "Lcom/tencent/mm/wallet_core/ui/WalletBaseUI;", "<init>", "()V", "plugin-wxpay_release"}, k = 1, mv = {1, 9, 0})
@d(0)
/* loaded from: classes10.dex */
public final class WalletLedgerPersonDetailUI extends WalletBaseUI {

    /* renamed from: g, reason: collision with root package name */
    public int f170416g;

    /* renamed from: h, reason: collision with root package name */
    public int f170417h;

    /* renamed from: i, reason: collision with root package name */
    public int f170418i;

    /* renamed from: n, reason: collision with root package name */
    public int f170420n;

    /* renamed from: o, reason: collision with root package name */
    public y0 f170421o;

    /* renamed from: p, reason: collision with root package name */
    public u1 f170422p;

    /* renamed from: q, reason: collision with root package name */
    public s0 f170423q;

    /* renamed from: r, reason: collision with root package name */
    public p f170424r;

    /* renamed from: s, reason: collision with root package name */
    public RecyclerView f170425s;

    /* renamed from: t, reason: collision with root package name */
    public LinearLayout f170426t;

    /* renamed from: u, reason: collision with root package name */
    public TextView f170427u;

    /* renamed from: v, reason: collision with root package name */
    public LinearLayout f170428v;

    /* renamed from: w, reason: collision with root package name */
    public TextView f170429w;

    /* renamed from: x, reason: collision with root package name */
    public LinearLayout f170430x;

    /* renamed from: y, reason: collision with root package name */
    public u f170431y;

    /* renamed from: e, reason: collision with root package name */
    public String f170414e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f170415f = "";

    /* renamed from: m, reason: collision with root package name */
    public int f170419m = -1;

    /* renamed from: z, reason: collision with root package name */
    public int f170432z = 1;
    public final a1 A = new a1(this);
    public final z0 B = new z0(this);
    public final d1 C = new d1(this);

    public final void L6() {
        p pVar = this.f170424r;
        if (pVar == null) {
            o.o("ledgerDataCenter");
            throw null;
        }
        s sVarK = pVar.k(this.f170420n, this.f170415f, this.f170416g, this.f170417h);
        ArrayList arrayList = (ArrayList) sVarK.f372692e;
        if (arrayList.size() <= 0) {
            LinearLayout linearLayout = this.f170428v;
            if (linearLayout == null) {
                o.o("noTradeLayout");
                throw null;
            }
            linearLayout.setVisibility(0);
            if (this.f170432z == 1) {
                p pVar2 = this.f170424r;
                if (pVar2 == null) {
                    o.o("ledgerDataCenter");
                    throw null;
                }
                List listN = pVar2.n(this.f170415f, this.f170420n, this.f170416g, 2, true);
                if (!listN.isEmpty()) {
                    this.f170419m = ((uf4.u) n0.V(listN)).f372698a / 100;
                    TextView textView = this.f170429w;
                    if (textView == null) {
                        o.o("lastMonthBtn");
                        throw null;
                    }
                    textView.setVisibility(0);
                } else {
                    TextView textView2 = this.f170429w;
                    if (textView2 == null) {
                        o.o("lastMonthBtn");
                        throw null;
                    }
                    textView2.setVisibility(8);
                }
            } else {
                TextView textView3 = this.f170429w;
                if (textView3 == null) {
                    o.o("lastMonthBtn");
                    throw null;
                }
                textView3.setVisibility(8);
            }
        } else {
            LinearLayout linearLayout2 = this.f170428v;
            if (linearLayout2 == null) {
                o.o("noTradeLayout");
                throw null;
            }
            linearLayout2.setVisibility(8);
            TextView textView4 = this.f170429w;
            if (textView4 == null) {
                o.o("lastMonthBtn");
                throw null;
            }
            textView4.setVisibility(8);
        }
        y0 y0Var = this.f170421o;
        if (y0Var == null) {
            AppCompatActivity context = getContext();
            o.f(context, "getContext(...)");
            y0 y0Var2 = new y0(context, arrayList);
            this.f170421o = y0Var2;
            String str = this.f170414e;
            o.g(str, "<set-?>");
            y0Var2.f391768f = str;
            y0 y0Var3 = this.f170421o;
            if (y0Var3 != null) {
                String str2 = this.f170415f;
                o.g(str2, "<set-?>");
                y0Var3.f391769g = str2;
            }
            y0 y0Var4 = this.f170421o;
            if (y0Var4 != null) {
                y0Var4.f391778s = new f1(this);
            }
            RecyclerView recyclerView = this.f170425s;
            if (recyclerView == null) {
                o.o("detailListView");
                throw null;
            }
            recyclerView.setAdapter(this.f170421o);
            RecyclerView recyclerView2 = this.f170425s;
            if (recyclerView2 == null) {
                o.o("detailListView");
                throw null;
            }
            recyclerView2.setLayoutManager(new LinearLayoutManager(getContext()));
            RecyclerView recyclerView3 = this.f170425s;
            if (recyclerView3 == null) {
                o.o("detailListView");
                throw null;
            }
            recyclerView3.f(new g1(this));
        } else if (y0Var != null) {
            y0Var.f391767e = arrayList;
        }
        y0 y0Var5 = this.f170421o;
        if (y0Var5 != null) {
            y0Var5.f391770h = this.f170432z;
        }
        if (y0Var5 != null) {
            y0Var5.f391771i = this.f170416g;
        }
        if (y0Var5 != null) {
            y0Var5.f391772m = this.f170417h;
        }
        if (y0Var5 != null) {
            y0Var5.f391775p = this.f170420n;
        }
        if (y0Var5 != null) {
            y0Var5.f391773n = sVarK.f372691d;
        }
        if (y0Var5 != null) {
            y0Var5.f391774o = sVarK.f372690c;
        }
        if (y0Var5 != null) {
            a1 callback = this.A;
            o.g(callback, "callback");
            y0Var5.f391776q = callback;
        }
        y0 y0Var6 = this.f170421o;
        if (y0Var6 != null) {
            z0 callback2 = this.B;
            o.g(callback2, "callback");
            y0Var6.f391777r = callback2;
        }
        y0 y0Var7 = this.f170421o;
        if (y0Var7 != null) {
            y0Var7.notifyDataSetChanged();
        }
        u uVar = this.f170431y;
        if (uVar == null) {
            o.o("header");
            throw null;
        }
        uVar.f391736c = this.f170432z;
        if (uVar != null) {
            uVar.b(this.f170416g, this.f170417h, sVarK.f372691d, sVarK.f372690c);
        } else {
            o.o("header");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.de7;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        int iU = r1.u(0L, "yyyyMM") * 100;
        this.f170416g = iU + 1;
        this.f170417h = iU + 31;
        View viewFindViewById = findViewById(R.id.pyb);
        o.f(viewFindViewById, "findViewById(...)");
        this.f170425s = (RecyclerView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.pya);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f170426t = (LinearLayout) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.py5);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f170428v = (LinearLayout) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.pyl);
        o.f(viewFindViewById4, "findViewById(...)");
        ((LinearLayout) viewFindViewById4).setOnClickListener(this.A);
        View viewFindViewById5 = findViewById(R.id.pyn);
        o.f(viewFindViewById5, "findViewById(...)");
        this.f170427u = (TextView) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.qu_);
        o.f(viewFindViewById6, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById6;
        this.f170429w = textView;
        textView.setOnClickListener(new c1(this));
        TextView textView2 = this.f170429w;
        if (textView2 == null) {
            o.o("lastMonthBtn");
            throw null;
        }
        r1.d(textView2);
        View viewFindViewById7 = findViewById(R.id.q2m);
        o.f(viewFindViewById7, "findViewById(...)");
        this.f170430x = (LinearLayout) viewFindViewById7;
        AppCompatActivity context = getContext();
        o.f(context, "getContext(...)");
        LinearLayout linearLayout = this.f170430x;
        if (linearLayout == null) {
            o.o("headerLayout");
            throw null;
        }
        u uVar = new u(context, linearLayout);
        this.f170431y = uVar;
        uVar.a(this.B);
        u uVar2 = this.f170431y;
        if (uVar2 != null) {
            uVar2.f391736c = this.f170432z;
        } else {
            o.o("header");
            throw null;
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setActionbarColor(getResources().getColor(R.color.f35701jf));
        hideActionbarLine();
        setMMTitle("");
        m2.j("MicroMsg.WalletLedgerPersonDetailUI", "onCreate", null);
        String stringExtra = getIntent().getStringExtra("key_talker");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f170414e = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("key_username");
        this.f170415f = stringExtra2 != null ? stringExtra2 : "";
        initView();
        p pVarA = p.f372672f.a(this.f170414e);
        this.f170424r = pVarA;
        pVarA.p(new b1());
        p pVar = this.f170424r;
        if (pVar == null) {
            o.o("ledgerDataCenter");
            throw null;
        }
        int iJ = pVar.j(this.f170415f);
        if (iJ > 0) {
            int i16 = (iJ / 100) * 100;
            this.f170416g = i16 + 1;
            this.f170417h = i16 + 31;
        }
        p pVar2 = this.f170424r;
        if (pVar2 == null) {
            o.o("ledgerDataCenter");
            throw null;
        }
        String username = this.f170415f;
        o.g(username, "username");
        this.f170418i = pVar2.i(username, 0);
        L6();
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
