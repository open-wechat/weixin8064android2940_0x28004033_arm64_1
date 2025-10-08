package com.tencent.mm.plugin.fts.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import wq4.vv4;

@rg0.a2
/* loaded from: classes9.dex */
public class FTSWXPayNotifyUI extends FTSBaseUI implements com.tencent.mm.modelbase.u0 {

    /* renamed from: v */
    public static final /* synthetic */ int f129680v = 0;

    /* renamed from: p */
    public String f129681p;

    /* renamed from: q */
    public int f129682q;

    /* renamed from: r */
    public String f129683r;

    /* renamed from: s */
    public View f129684s;

    /* renamed from: t */
    public TextView f129685t;

    /* renamed from: u */
    public h3 f129686u;

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI, q35.m
    public void A0() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTSServiceNotifyUI", "on tap search key", null);
        this.f129683r = this.f129595i.getFtsEditText().getInEditTextQuery();
        h3 h3Var = this.f129686u;
        h3Var.f129769t = false;
        h3Var.f129768s = false;
        h3Var.f129771v = 0;
        h3Var.f129772w = new LinkedList();
        h3Var.c();
        super.M6(this.f129683r);
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_android_wxpay_brand_search_related_function, false)) {
            us2.a aVar = new us2.a(this.f129683r);
            rg0.j1.n().f345592b.a(7701, this);
            rg0.j1.i();
            rg0.j1.n().f345592b.g(aVar);
        }
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI
    public c0 L6(t0 t0Var) {
        if (this.f129686u == null) {
            this.f129686u = new h3(t0Var, this.f129681p, this.f129682q);
        }
        return this.f129686u;
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI
    public void M6(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTSServiceNotifyUI", "notify ui do search", null);
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI
    public void O6() {
        this.f129681p = getIntent().getStringExtra("detail_username");
        this.f129682q = getIntent().getIntExtra("Search_Scene", 5);
        this.f129683r = getIntent().getStringExtra("Search_Str");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTSServiceNotifyUI", "initSearchData conversation=%s", this.f129681p);
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI
    public void Q6() {
        super.Q6();
        if (this.f129682q == 5) {
            View view = this.f129684s;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/fts/ui/FTSWXPayNotifyUI", "setEmptyQueryView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/fts/ui/FTSWXPayNotifyUI", "setEmptyQueryView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI
    public void R6() {
        super.R6();
        View view = this.f129684s;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/fts/ui/FTSWXPayNotifyUI", "setExistResultView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/fts/ui/FTSWXPayNotifyUI", "setExistResultView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI
    public void S6() {
        super.S6();
        View view = this.f129684s;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/fts/ui/FTSWXPayNotifyUI", "setNoResultView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/fts/ui/FTSWXPayNotifyUI", "setNoResultView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI
    public void T6() {
        super.T6();
        View view = this.f129684s;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/fts/ui/FTSWXPayNotifyUI", "setSearchLoadingView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/fts/ui/FTSWXPayNotifyUI", "setSearchLoadingView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bbx;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        super.initView();
        hideActionbarLine();
        this.f129684s = findViewById(R.id.mfr);
        TextView textView = (TextView) findViewById(R.id.mfq);
        this.f129685t = textView;
        oj.o0(textView.getPaint(), 0.8f);
        if (this.f129682q != 5) {
            View view = this.f129684s;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/fts/ui/FTSWXPayNotifyUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/fts/ui/FTSWXPayNotifyUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view2 = this.f129684s;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/fts/ui/FTSWXPayNotifyUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/fts/ui/FTSWXPayNotifyUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f129685t.setOnClickListener(new f3(this));
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
        is2.g gVarIa = ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).Ia();
        if (gVarIa != null) {
            ((com.tencent.mm.plugin.fts.n) gVarIa).f129535c = true;
        }
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f129686u.g();
        is2.g gVarIa = ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).Ia();
        if (gVarIa != null) {
            ((com.tencent.mm.plugin.fts.n) gVarIa).g();
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.f129684s.postDelayed(new g3(this), 128L);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTSServiceNotifyUI", "on scene end, errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        if (n1Var instanceof us2.a) {
            vv4 vv4Var = ((us2.a) n1Var).f375384f;
            if (vv4Var != null) {
                h3 h3Var = this.f129686u;
                LinkedList linkedList = vv4Var.f412912f;
                h3Var.f129768s = true;
                h3Var.f129772w = linkedList;
                if (linkedList.size() > 0) {
                    int i18 = h3Var.f129714g;
                    if (i18 > 5) {
                        h3Var.f129771v = i18;
                        h3Var.p(6);
                        h3Var.f129770u = true;
                    } else {
                        h3Var.f129770u = false;
                        h3Var.p(i18 + 1);
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMSsg.FTS.FTSWXPayServiceNotifyAdapter", "add related", null);
                }
                if (h3Var.f129769t && h3Var.f129768s) {
                    h3Var.c();
                    h3Var.notifyDataSetChanged();
                    h3Var.l(h3Var.f129714g, true);
                }
            }
            rg0.j1.n().f345592b.s(7701, this);
        }
    }
}
