package com.tencent.mm.plugin.luckymoney.ui;

import android.os.Bundle;
import android.widget.ListAdapter;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.MMLoadMoreListView;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes10.dex */
public class LuckyMoneyCanShareListUI extends LuckyMoneyBaseUI {

    /* renamed from: h, reason: collision with root package name */
    public MMLoadMoreListView f137349h;

    /* renamed from: i, reason: collision with root package name */
    public f6 f137350i;

    /* renamed from: m, reason: collision with root package name */
    public int f137351m = 0;

    /* renamed from: n, reason: collision with root package name */
    public final List f137352n = new LinkedList();

    /* renamed from: o, reason: collision with root package name */
    public boolean f137353o = true;

    /* renamed from: p, reason: collision with root package name */
    public boolean f137354p = false;

    /* renamed from: q, reason: collision with root package name */
    public String f137355q = "";

    public final void M6() {
        this.f137354p = true;
        int i16 = this.f137351m;
        if (i16 == 0) {
            this.f137355q = "";
        }
        doSceneProgress(new com.tencent.mm.plugin.luckymoney.model.n5(10, i16, 3, "", "v1.0", this.f137355q));
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.buq;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setBackBtn(new a1(this));
        this.f137349h = (MMLoadMoreListView) findViewById(R.id.j36);
        setMMTitle(getString(R.string.glf));
        x6 x6Var = new x6(getContext());
        this.f137350i = x6Var;
        this.f137349h.setAdapter((ListAdapter) x6Var);
        this.f137349h.setOnItemClickListener(new b1(this));
        this.f137349h.setOnLoadMoreListener(new c1(this));
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
        M6();
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        List list;
        if (!(n1Var instanceof com.tencent.mm.plugin.luckymoney.model.n5) || i16 != 0 || i17 != 0) {
            return false;
        }
        com.tencent.mm.plugin.luckymoney.model.n5 n5Var = (com.tencent.mm.plugin.luckymoney.model.n5) n1Var;
        LinkedList linkedList = n5Var.f136809h.f136508m;
        this.f137355q = n5Var.f136812n;
        if (linkedList != null) {
            int i18 = 0;
            while (true) {
                int size = linkedList.size();
                list = this.f137352n;
                if (i18 >= size) {
                    break;
                }
                ((LinkedList) list).add((com.tencent.mm.plugin.luckymoney.model.b4) linkedList.get(i18));
                i18++;
            }
            this.f137351m += linkedList.size();
            com.tencent.mm.plugin.luckymoney.model.a4 a4Var = n5Var.f136809h;
            this.f137353o = a4Var == null || a4Var.f136507i == 1;
            this.f137354p = false;
            f6 f6Var = this.f137350i;
            if (list == null) {
                f6Var.getClass();
                f6Var.f138259d = new LinkedList();
            } else {
                f6Var.f138259d = list;
            }
            f6Var.notifyDataSetChanged();
        }
        if (this.f137353o) {
            this.f137349h.g();
        } else {
            this.f137349h.b();
        }
        return true;
    }
}
