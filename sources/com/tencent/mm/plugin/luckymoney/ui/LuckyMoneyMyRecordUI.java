package com.tencent.mm.plugin.luckymoney.ui;

import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.MMLoadMoreListView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* loaded from: classes10.dex */
public class LuckyMoneyMyRecordUI extends LuckyMoneyBaseUI implements com.tencent.mm.sdk.platformtools.i7 {

    /* renamed from: J */
    public static final /* synthetic */ int f137461J = 0;
    public String D;
    public com.tencent.mm.ui.widget.dialog.g0 I;

    /* renamed from: h */
    public int f137462h;

    /* renamed from: i */
    public MMLoadMoreListView f137463i;

    /* renamed from: m */
    public ImageView f137464m;

    /* renamed from: n */
    public TextView f137465n;

    /* renamed from: o */
    public TextView f137466o;

    /* renamed from: p */
    public TextView f137467p;

    /* renamed from: q */
    public TextView f137468q;

    /* renamed from: r */
    public TextView f137469r;

    /* renamed from: s */
    public TextView f137470s;

    /* renamed from: t */
    public TextView f137471t;

    /* renamed from: u */
    public TextView f137472u;

    /* renamed from: v */
    public View f137473v;

    /* renamed from: w */
    public f6 f137474w;

    /* renamed from: x */
    public int f137475x = 0;

    /* renamed from: y */
    public final List f137476y = new LinkedList();

    /* renamed from: z */
    public final ArrayList f137477z = new ArrayList();
    public final Map A = new HashMap();
    public boolean B = true;
    public boolean C = false;
    public int E = -1;
    public List F = new ArrayList();
    public String G = "";
    public String H = "";

    public static void M6(LuckyMoneyMyRecordUI luckyMoneyMyRecordUI) {
        List list = luckyMoneyMyRecordUI.f137476y;
        if (list != null) {
            ((LinkedList) list).clear();
        }
        Map map = luckyMoneyMyRecordUI.A;
        if (map != null) {
            ((HashMap) map).clear();
        }
        luckyMoneyMyRecordUI.f137475x = 0;
        ArrayList arrayList = luckyMoneyMyRecordUI.f137477z;
        if (arrayList != null) {
            arrayList.clear();
        }
    }

    public final void N6() {
        this.C = true;
        int i16 = this.f137475x;
        if (i16 == 0) {
            this.G = "";
        }
        doSceneProgress(new com.tencent.mm.plugin.luckymoney.model.n5(11, i16, this.f137462h, this.D, "v1.0", this.G));
    }

    public final void O6() {
        this.f137471t.setVisibility(8);
        View viewFindViewById = this.f137473v.findViewById(R.id.j2w);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyMyRecordUI", "setViewData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyMyRecordUI", "setViewData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (this.f137462h == 1) {
            setMMTitle(getString(R.string.gly));
            com.tencent.mm.plugin.luckymoney.model.z4.E(getContext(), this.f137465n, getString(R.string.gnn, nt0.w1.m()));
            this.f137468q.setText(R.string.gns);
            this.f137474w = new x6(getContext());
            this.f137471t.setVisibility(0);
        } else {
            setMMTitle(getString(R.string.glw));
            com.tencent.mm.plugin.luckymoney.model.z4.E(getContext(), this.f137465n, getString(R.string.gnb, nt0.w1.m()));
            this.f137468q.setText(R.string.gnc);
            this.f137474w = new e6(getContext());
            View viewFindViewById2 = this.f137473v.findViewById(R.id.j2w);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyMyRecordUI", "setViewData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyMyRecordUI", "setViewData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.f137463i.setAdapter((ListAdapter) this.f137474w);
        ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).ma(this.f137464m, nt0.w1.s(), 0.0f);
        TextView textView = this.f137470s;
        Object[] objArr = new Object[1];
        String str = this.D;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (str == null) {
            str = "";
        }
        objArr[0] = str;
        textView.setText(getString(R.string.gnd, objArr));
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.buq;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setBackBtn(new g6(this));
        addIconOptionMenu(0, R.raw.actionbar_icon_dark_more, new j6(this));
        this.f137472u = (TextView) findViewById(R.id.j33);
        this.f137463i = (MMLoadMoreListView) findViewById(R.id.j36);
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.buo, (ViewGroup) null);
        this.f137473v = viewInflate;
        this.f137463i.addHeaderView(viewInflate);
        this.f137464m = (ImageView) this.f137473v.findViewById(R.id.j2q);
        this.f137465n = (TextView) this.f137473v.findViewById(R.id.j2t);
        this.f137466o = (TextView) this.f137473v.findViewById(R.id.j2p);
        this.f137467p = (TextView) this.f137473v.findViewById(R.id.j2u);
        this.f137468q = (TextView) this.f137473v.findViewById(R.id.j2v);
        this.f137469r = (TextView) this.f137473v.findViewById(R.id.j2r);
        this.f137470s = (TextView) this.f137473v.findViewById(R.id.j2y);
        this.f137471t = (TextView) this.f137473v.findViewById(R.id.j2x);
        this.f137463i.setOnItemClickListener(new k6(this));
        this.f137463i.setOnItemLongClickListener(new m6(this));
        this.f137463i.setOnLoadMoreListener(new n6(this));
        this.f137464m.setOnClickListener(new o6(this));
        O6();
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setActionbarColor(getResources().getColor(R.color.xf));
        setActionbarElementColor(getResources().getColor(R.color.x3));
        this.f137462h = getIntent().getIntExtra("key_type", 2);
        initView();
        N6();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11701, Integer.valueOf(this.f137462h == 1 ? 8 : 9), 0, 0, 0, 1);
        i13.k.f266230a.a(15);
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        com.tencent.mm.ui.widget.dialog.g0 g0Var = this.I;
        if (g0Var != null && g0Var.isShowing()) {
            this.I.dismiss();
        }
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        ((a15.c0) ((vr.b2) bv4.n0.c(vr.b2.class))).fa(getContext(), this);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        ((a15.c0) ((vr.b2) bv4.n0.c(vr.b2.class))).aa(getContext(), this);
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (n1Var instanceof com.tencent.mm.plugin.luckymoney.model.n5) {
            if (i16 == 0 && i17 == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyMyRecordUI", "get record list success", null);
                com.tencent.mm.plugin.luckymoney.model.n5 n5Var = (com.tencent.mm.plugin.luckymoney.model.n5) n1Var;
                LinkedList linkedList = n5Var.f136809h.f136508m;
                this.G = n5Var.f136812n;
                this.H = n5Var.f136813o;
                if (this.f137475x == 0) {
                    this.F = n5Var.f136810i;
                    this.D = n5Var.f136811m;
                    View viewFindViewById = findViewById(R.id.j30);
                    ImageView imageView = (ImageView) findViewById(R.id.j2z);
                    if (((ArrayList) this.F).size() > 1) {
                        imageView.setVisibility(0);
                        viewFindViewById.setOnClickListener(new p6(this));
                    }
                    this.f137470s.setText(getString(R.string.gnd, this.D));
                }
                com.tencent.mm.plugin.luckymoney.model.a4 a4Var = n5Var.f136809h;
                if (a4Var != null) {
                    if (this.f137462h == 1) {
                        this.f137466o.setText(com.tencent.mm.wallet_core.ui.r1.o(a4Var.f136505g / 100.0d));
                        String str2 = a4Var.f136504f + "";
                        String string = getString(R.string.gnr, str2);
                        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(getResources().getColor(R.color.x2));
                        int iIndexOf = string.indexOf(str2);
                        SpannableString spannableString = new SpannableString(string);
                        spannableString.setSpan(foregroundColorSpan, iIndexOf, str2.length() + iIndexOf, 33);
                        this.f137471t.setText(spannableString);
                    } else {
                        this.f137466o.setText(com.tencent.mm.wallet_core.ui.r1.o(a4Var.f136503e / 100.0d));
                        this.f137467p.setText(a4Var.f136502d + "");
                        this.f137469r.setText(a4Var.f136506h + "");
                    }
                }
                List list = this.f137476y;
                if (linkedList != null) {
                    for (int i18 = 0; i18 < linkedList.size(); i18++) {
                        com.tencent.mm.plugin.luckymoney.model.b4 b4Var = (com.tencent.mm.plugin.luckymoney.model.b4) linkedList.get(i18);
                        ((LinkedList) list).add((com.tencent.mm.plugin.luckymoney.model.b4) linkedList.get(i18));
                        this.f137477z.add(b4Var.f136529t);
                        HashMap map = (HashMap) this.A;
                        if (!map.containsKey(b4Var.f136529t)) {
                            map.put(b4Var.f136529t, 1);
                        }
                    }
                    this.f137475x += linkedList.size();
                    com.tencent.mm.plugin.luckymoney.model.a4 a4Var2 = n5Var.f136809h;
                    this.B = a4Var2 == null || a4Var2.f136507i == 1;
                    this.C = false;
                    f6 f6Var = this.f137474w;
                    if (list == null) {
                        f6Var.getClass();
                        f6Var.f138259d = new LinkedList();
                    } else {
                        f6Var.f138259d = list;
                    }
                    f6Var.notifyDataSetChanged();
                }
                if (list == null || ((LinkedList) list).size() == 0) {
                    this.f137472u.setVisibility(0);
                } else {
                    this.f137472u.setVisibility(8);
                }
                if (this.B) {
                    this.f137463i.g();
                } else {
                    this.f137463i.b();
                }
                return true;
            }
            this.H = null;
        } else if (n1Var instanceof com.tencent.mm.plugin.luckymoney.model.o5) {
            int i19 = this.E;
            this.E = -1;
            if (i16 == 0 && i17 == 0) {
                com.tencent.mm.plugin.luckymoney.model.b4 item = this.f137474w.getItem(i19);
                if (item != null) {
                    co.a.makeText(this, R.string.glk, 0).show();
                    this.f137474w.f138259d.remove(item);
                    this.f137474w.notifyDataSetChanged();
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyMyRecordUI", "can't found local record", null);
                }
                return true;
            }
        }
        return false;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(s6.class);
    }

    @Override // com.tencent.mm.sdk.platformtools.i7
    public void t0(String str, long j16, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyMyRecordUI", "onScreenShot", null);
        LinkedList linkedList = new LinkedList(this.f137477z);
        int i16 = this.f137462h;
        if (i16 == 1) {
            ((pb0.p3) ((qb0.f0) bv4.n0.c(qb0.f0.class))).aa("client_lucky_money_record_send_page", linkedList, 0);
        } else if (i16 == 2) {
            ((pb0.p3) ((qb0.f0) bv4.n0.c(qb0.f0.class))).aa("client_lucky_money_record_receive_page", linkedList, 0);
        }
    }
}
