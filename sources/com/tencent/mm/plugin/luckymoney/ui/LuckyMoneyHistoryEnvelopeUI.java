package com.tencent.mm.plugin.luckymoney.ui;

import android.os.Bundle;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes10.dex */
public class LuckyMoneyHistoryEnvelopeUI extends MMActivity {
    public static final /* synthetic */ int D = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f137428e;

    /* renamed from: f, reason: collision with root package name */
    public int f137429f;

    /* renamed from: g, reason: collision with root package name */
    public int f137430g;

    /* renamed from: h, reason: collision with root package name */
    public int f137431h;

    /* renamed from: i, reason: collision with root package name */
    public int f137432i;

    /* renamed from: m, reason: collision with root package name */
    public int f137433m;

    /* renamed from: n, reason: collision with root package name */
    public int f137434n;

    /* renamed from: o, reason: collision with root package name */
    public int f137435o;

    /* renamed from: p, reason: collision with root package name */
    public int f137436p;

    /* renamed from: q, reason: collision with root package name */
    public int f137437q;

    /* renamed from: r, reason: collision with root package name */
    public int f137438r;

    /* renamed from: s, reason: collision with root package name */
    public int f137439s;

    /* renamed from: t, reason: collision with root package name */
    public FrameLayout f137440t;

    /* renamed from: u, reason: collision with root package name */
    public RefreshLoadMoreLayout f137441u;

    /* renamed from: v, reason: collision with root package name */
    public RecyclerView f137442v;

    /* renamed from: w, reason: collision with root package name */
    public WxRecyclerAdapter f137443w;

    /* renamed from: z, reason: collision with root package name */
    public String f137446z;

    /* renamed from: x, reason: collision with root package name */
    public final ArrayList f137444x = new ArrayList();

    /* renamed from: y, reason: collision with root package name */
    public final List f137445y = new ArrayList();
    public boolean A = true;
    public String B = "";
    public boolean C = true;

    public final void K6(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyHistoryEnvelopeUI", "do get show source: %s", Boolean.valueOf(this.A));
        if (!this.A) {
            this.f137441u.N(0);
            return;
        }
        com.tencent.mm.plugin.luckymoney.model.j0 j0VarG = com.tencent.mm.plugin.luckymoney.model.j0.g();
        com.tencent.mm.ui.widget.dialog.r3 r3VarN = !z16 ? tw4.e1.N(getContext(), null, 3, R.style.f49779i6, getString(R.string.ggc), true, true, new j4(this, j0VarG)) : null;
        j0VarG.f200528c = new com.tencent.mm.plugin.luckymoney.model.h(this.B, 2);
        j0VarG.c(new k4(this, r3VarN), true);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.buj;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f137440t = (FrameLayout) findViewById(R.id.f42172j20);
        this.f137441u = (RefreshLoadMoreLayout) findViewById(R.id.f42070ij4);
        this.f137442v = (RecyclerView) findViewById(R.id.f42071ij5);
        this.f137441u.setEnableRefresh(false);
        this.f137441u.setActionCallback(new y4(this));
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), 2);
        gridLayoutManager.B = new z4(this, gridLayoutManager);
        this.f137442v.setLayoutManager(gridLayoutManager);
        WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyHistoryEnvelopeUI.4
            @Override // c75.s
            public c75.r getItemConvert(int i16) {
                return i16 == 1 ? new q5(LuckyMoneyHistoryEnvelopeUI.this) : new s5(LuckyMoneyHistoryEnvelopeUI.this);
            }
        }, this.f137444x, false);
        this.f137443w = wxRecyclerAdapter;
        wxRecyclerAdapter.f20416o = new a5(this);
        wxRecyclerAdapter.f20415n = new b5(this);
        this.f137442v.setAdapter(wxRecyclerAdapter);
        this.f137442v.N(new c5(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setActionbarColor(getResources().getColor(R.color.f35330a));
        hideActionbarLine();
        setMMTitle(getString(R.string.gka));
        setBackBtn(new v4(this));
        HashMap map = com.tencent.mm.plugin.luckymoney.model.z4.f137047a;
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_android_lucky_money_dynamic_history_close_switch, true);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyUtil", "needCloseLuckyMoneyDynamicConfigHistory\uff1a%s ", Boolean.valueOf(zNa));
        this.C = zNa;
        this.f137446z = com.tencent.mm.sdk.platformtools.k2.n(com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences(com.tencent.mm.sdk.platformtools.a3.e(), 0), com.tencent.mm.sdk.platformtools.a3.f181960a);
        getWindow().getDecorView().post(new x4(this));
        initView();
        K6(false);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }
}
