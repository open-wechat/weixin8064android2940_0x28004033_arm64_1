package com.tencent.mm.plugin.collect.ui;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import co.a;
import com.tencent.mm.R;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.ad;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import com.tencent.mm.wallet_core.ui.b2;
import ep1.n1;
import ep1.x1;
import hp1.e;
import hp1.f;
import hp1.g;
import hp1.h;
import hp1.i;
import hp1.j;
import hp1.k;
import java.util.ArrayList;
import java.util.List;
import p55.d;

@d(0)
/* loaded from: classes10.dex */
public class CollectBillListUI extends WalletBaseUI {

    /* renamed from: e, reason: collision with root package name */
    public ListView f90926e;

    /* renamed from: f, reason: collision with root package name */
    public hp1.d f90927f;

    /* renamed from: g, reason: collision with root package name */
    public View f90928g;

    /* renamed from: h, reason: collision with root package name */
    public LinearLayout f90929h;

    /* renamed from: i, reason: collision with root package name */
    public CollectPullDownView f90930i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f90931m;

    /* renamed from: n, reason: collision with root package name */
    public Dialog f90932n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f90933o = false;

    /* renamed from: p, reason: collision with root package name */
    public boolean f90934p = false;

    /* renamed from: q, reason: collision with root package name */
    public boolean f90935q = false;

    /* renamed from: r, reason: collision with root package name */
    public int f90936r = 0;

    /* renamed from: s, reason: collision with root package name */
    public final int f90937s = 20;

    /* renamed from: t, reason: collision with root package name */
    public int f90938t = 0;

    /* renamed from: u, reason: collision with root package name */
    public long f90939u = 0;

    /* renamed from: v, reason: collision with root package name */
    public final List f90940v = new ArrayList();

    public final void L6() {
        int count = this.f90927f.getCount();
        if (count > 0) {
            long j16 = ((n1) ((ArrayList) this.f90927f.f263888e).get(count - 1)).f222807b;
            if (j16 < this.f90939u) {
                m2.j("MicroMsg.CollectBillListUI", "server lastTimestamp is error! %s, %s", Long.valueOf(j16), Long.valueOf(this.f90939u));
                this.f90939u = j16;
            }
        }
        m2.j("MicroMsg.CollectBillListUI", "get next page, type: %d, timestamp: %s", Integer.valueOf(this.f90936r), Long.valueOf(this.f90939u));
        doSceneProgress(new x1(this.f90936r, this.f90939u, 0, this.f90937s, 0), false);
        this.f90933o = true;
    }

    public final void M6(int i16, long j16, int i17, int i18) {
        m2.j("MicroMsg.CollectBillListUI", "get retry page, type: %d, timestamp: %s, tryNum: %d, directFlag: %d, chooseFlag: %d", Integer.valueOf(this.f90936r), Long.valueOf(j16), Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18));
        doSceneProgress(new x1(this.f90936r, j16, i17, this.f90937s, i18, i16), false);
        this.f90938t++;
    }

    public final void N6() {
        CollectPullDownView collectPullDownView = this.f90930i;
        collectPullDownView.scrollTo(0, collectPullDownView.getTopHeight());
    }

    public final void O6() {
        this.f90926e.setVisibility(8);
        this.f90929h.setVisibility(0);
        this.f90931m.setVisibility(0);
    }

    public final void P6(String str) {
        if (this.f90927f.getCount() != 0) {
            if (x8.K0(str)) {
                return;
            }
            a.makeText(getContext(), str, 1).show();
            return;
        }
        m2.j("MicroMsg.CollectBillListUI", "show empty view", null);
        if (!x8.K0(str)) {
            this.f90931m.setText(str);
        } else if (this.f90935q) {
            this.f90931m.setText(getString(R.string.b9l));
        } else {
            this.f90931m.setText(getString(R.string.b9l) + getString(R.string.b9m));
        }
        O6();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44743z2;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f90926e = (ListView) findViewById(R.id.c1w);
        this.f90929h = (LinearLayout) findViewById(R.id.c1u);
        this.f90931m = (TextView) findViewById(R.id.c1v);
        this.f90928g = ad.b(this).inflate(R.layout.f44745z4, (ViewGroup) this.f90926e, false);
        View view = new View(this);
        view.setLayoutParams(new AbsListView.LayoutParams(-1, is4.a.b(this, 5)));
        this.f90926e.addHeaderView(view, null, true);
        new View(this).setLayoutParams(new AbsListView.LayoutParams(-1, is4.a.b(this, 10)));
        this.f90926e.addFooterView(view, null, true);
        this.f90926e.setOverScrollMode(2);
        hp1.d dVar = new hp1.d(this);
        this.f90927f = dVar;
        this.f90926e.setAdapter((ListAdapter) dVar);
        this.f90926e.setOnItemClickListener(new g(this));
        this.f90926e.setOnScrollListener(new h(this));
        CollectPullDownView collectPullDownView = (CollectPullDownView) findViewById(R.id.c1y);
        this.f90930i = collectPullDownView;
        collectPullDownView.setTopViewVisible(false);
        this.f90930i.setIsTopShowAll(false);
        this.f90930i.setBottomViewVisible(true);
        this.f90930i.setIsBottomShowAll(false);
        this.f90930i.setCanOverScrool(true);
        this.f90930i.setAtTopCallBack(new i(this));
        this.f90930i.setAtBottomCallBack(new j(this));
        this.f90930i.setOnTopLoadDataListener(new k(this));
        this.f90930i.setOnBottomLoadDataListener(new e(this));
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
        setMMTitle(R.string.b9n);
        this.f90932n = b2.h(this, false, new f(this));
        L6();
        g0.INSTANCE.c(13944, 4);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        int i18;
        int i19;
        if (!(n1Var instanceof x1)) {
            return false;
        }
        x1 x1Var = (x1) n1Var;
        if (this.f90932n.isShowing()) {
            this.f90932n.dismiss();
        }
        this.f90930i.setLoadDataEnd(true);
        if (i16 != 0 || i17 != 0) {
            Integer numValueOf = Integer.valueOf(i16);
            Integer numValueOf2 = Integer.valueOf(i17);
            Integer numValueOf3 = Integer.valueOf(x1Var.f222893f);
            int i26 = x1Var.f222894g;
            m2.j("MicroMsg.CollectBillListUI", "net error, errType: %s, errCode: %s, errMsg: %s, chooseFlag: %d, direcFlag: %d", numValueOf, numValueOf2, str, numValueOf3, Integer.valueOf(i26));
            if (x1Var.f222893f != 0) {
                this.f90934p = false;
            } else if (i26 == 0) {
                this.f90933o = false;
                N6();
            }
            if (this.f90927f.isEmpty()) {
                O6();
            }
            a.makeText(this, R.string.b9k, 1).show();
            return true;
        }
        int i27 = x1Var.f222893f;
        List list = this.f90940v;
        List list2 = x1Var.f222899o;
        boolean z16 = x1Var.f222892e;
        if (i27 != 0) {
            this.f90935q = x1Var.f222891d;
            if (z16) {
                if (!((ArrayList) list2).isEmpty()) {
                    ((ArrayList) list).addAll(list2);
                }
                int i28 = x1Var.f222895h;
                if (i28 != 0 || x1Var.f222896i <= 0) {
                    this.f90938t = 0;
                    this.f90939u = x1Var.f222897m;
                    if (i28 == 0) {
                        this.f90935q = false;
                    } else {
                        this.f90935q = true;
                    }
                    if (((ArrayList) list).size() > 0) {
                        hp1.d dVar = this.f90927f;
                        ArrayList arrayList = (ArrayList) dVar.f263888e;
                        arrayList.clear();
                        arrayList.addAll(list);
                        dVar.notifyDataSetChanged();
                    } else {
                        m2.j("MicroMsg.CollectBillListUI", "still empty data, show empty view", null);
                        O6();
                        if (!x8.K0(x1Var.f222898n)) {
                            this.f90931m.setText(x1Var.f222898n);
                            this.f90931m.setVisibility(0);
                        }
                        hp1.d dVar2 = this.f90927f;
                        ((ArrayList) dVar2.f263888e).clear();
                        dVar2.notifyDataSetChanged();
                    }
                } else {
                    m2.j("MicroMsg.CollectBillListUI", "continue retry: %d", Integer.valueOf(this.f90938t));
                    M6(x1Var.f222896i, x1Var.f222897m, x1Var.f222894g, x1Var.f222893f);
                }
                return true;
            }
            ArrayList arrayList2 = (ArrayList) list2;
            if (!arrayList2.isEmpty()) {
                hp1.d dVar3 = this.f90927f;
                ArrayList arrayList3 = (ArrayList) dVar3.f263888e;
                arrayList3.clear();
                arrayList3.addAll(list2);
                dVar3.notifyDataSetChanged();
                long j16 = ((n1) arrayList2.get(0)).f222807b;
                this.f90939u = ((n1) arrayList2.get(arrayList2.size() - 1)).f222807b;
            } else if (x1Var.f222895h != 0 || (i18 = x1Var.f222896i) <= 0) {
                O6();
            } else {
                m2.j("MicroMsg.CollectBillListUI", "need retry, tryNum: %d, timestamp: %s", Integer.valueOf(i18), Long.valueOf(x1Var.f222897m));
                M6(x1Var.f222896i, x1Var.f222897m, x1Var.f222894g, x1Var.f222893f);
                ((ArrayList) list).clear();
            }
            this.f90934p = false;
        } else {
            if (this.f90934p) {
                m2.j("MicroMsg.CollectBillListUI", "is loading filter, skip!", null);
                return true;
            }
            if (x1Var.f222894g == 1) {
                ArrayList arrayList4 = (ArrayList) list2;
                if (!arrayList4.isEmpty()) {
                    hp1.d dVar4 = this.f90927f;
                    ((ArrayList) dVar4.f263888e).addAll(0, list2);
                    dVar4.notifyDataSetChanged();
                    long j17 = ((n1) arrayList4.get(0)).f222807b;
                }
            } else {
                this.f90935q = x1Var.f222891d;
                this.f90926e.setVisibility(0);
                this.f90929h.setVisibility(8);
                if (z16) {
                    ArrayList arrayList5 = (ArrayList) list2;
                    if (!arrayList5.isEmpty()) {
                        ((ArrayList) list).addAll(list2);
                    }
                    if (x1Var.f222895h == 0 && x1Var.f222896i > 0 && arrayList5.isEmpty()) {
                        m2.j("MicroMsg.CollectBillListUI", "continue retry: %d", Integer.valueOf(this.f90938t));
                        M6(x1Var.f222896i, x1Var.f222897m, x1Var.f222894g, x1Var.f222893f);
                    } else {
                        this.f90938t = 0;
                        if (((ArrayList) list).size() > 0) {
                            hp1.d dVar5 = this.f90927f;
                            ((ArrayList) dVar5.f263888e).addAll(list);
                            dVar5.notifyDataSetChanged();
                        } else {
                            m2.j("MicroMsg.CollectBillListUI", "retry data is empty", null);
                            P6(x1Var.f222898n);
                        }
                        this.f90933o = false;
                        this.f90939u = x1Var.f222897m;
                        N6();
                        this.f90930i.setBottomViewVisible(!this.f90935q);
                    }
                    return true;
                }
                ArrayList arrayList6 = (ArrayList) list2;
                if (!arrayList6.isEmpty()) {
                    hp1.d dVar6 = this.f90927f;
                    ((ArrayList) dVar6.f263888e).addAll(list2);
                    dVar6.notifyDataSetChanged();
                    long j18 = ((n1) arrayList6.get(arrayList6.size() - 1)).f222807b;
                    this.f90939u = j18;
                    long j19 = x1Var.f222897m;
                    if (j18 > j19) {
                        this.f90939u = j19;
                    } else {
                        m2.j("MicroMsg.CollectBillListUI", "last record timestamp is less than fromtimestamp, %s, %s", Long.valueOf(j18), Long.valueOf(x1Var.f222897m));
                    }
                    this.f90933o = false;
                    N6();
                    this.f90930i.setBottomViewVisible(!this.f90935q);
                } else if (x1Var.f222895h != 0 || (i19 = x1Var.f222896i) <= 0) {
                    this.f90933o = false;
                    N6();
                    m2.j("MicroMsg.CollectBillListUI", "next loading is empty without retry", null);
                    P6(x1Var.f222898n);
                    this.f90930i.setBottomViewVisible(!this.f90935q);
                } else {
                    m2.j("MicroMsg.CollectBillListUI", "need retry, tryNum: %d, timestamp: %s", Integer.valueOf(i19), Long.valueOf(x1Var.f222897m));
                    M6(x1Var.f222896i, x1Var.f222897m, x1Var.f222894g, x1Var.f222893f);
                    ((ArrayList) list).clear();
                }
            }
        }
        return true;
    }
}
