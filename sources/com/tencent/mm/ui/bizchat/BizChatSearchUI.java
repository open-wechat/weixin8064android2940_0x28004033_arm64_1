package com.tencent.mm.ui.bizchat;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.Menu;
import android.view.View;
import android.widget.AbsListView;
import android.widget.ListAdapter;
import android.widget.TextView;
import bu0.x2;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;
import xw4.a0;
import xw4.b0;
import xw4.c0;
import xw4.e0;
import xw4.g0;
import xw4.z;

@tw4.a(3)
/* loaded from: classes7.dex */
public class BizChatSearchUI extends MMActivity implements m50.j, z {

    /* renamed from: e */
    public String f186335e;

    /* renamed from: f */
    public String f186336f;

    /* renamed from: g */
    public int f186337g;

    /* renamed from: h */
    public String f186338h;

    /* renamed from: i */
    public g0 f186339i;

    /* renamed from: m */
    public iw0.r f186340m;

    /* renamed from: n */
    public BizChatSearchListView f186341n;

    /* renamed from: o */
    public TextView f186342o;

    /* renamed from: p */
    public e0 f186343p;

    /* renamed from: q */
    public final AbsListView.OnScrollListener f186344q = new a0(this);

    @Override // com.tencent.mm.ui.tools.j7
    public void I0() {
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void J1() {
    }

    public final void K6(vj.o oVar, int i16) {
        bu0.m mVarX0 = x2.Ia().x0(this.f186336f);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14507, Long.valueOf(mVarX0 != null ? mVarX0.field_wwCorpId : 0L), Long.valueOf(oVar.F0()), Long.valueOf(mVarX0 != null ? mVarX0.field_wwUserVid : 0L), 2, 2, Integer.valueOf(i16));
    }

    public void L6(int i16) {
        g0 g0Var = this.f186339i;
        if (g0Var != null) {
            if (i16 == 1) {
                g0Var.a(true, false, false);
            } else if (i16 != 2) {
                g0Var.a(false, false, false);
            } else {
                g0Var.a(false, false, true);
            }
        }
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void O5() {
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void P4(String str) throws Resources.NotFoundException {
        String str2;
        if (x8.K0(str) && (str2 = this.f186338h) != null) {
            String string = null;
            this.f186338h = null;
            if (!str2.equals("")) {
                this.f186340m.r(str2);
            }
            iw0.r rVar = this.f186340m;
            e0 e0Var = this.f186343p;
            int i16 = e0.N;
            if (e0Var.d()) {
                string = getContext().getResources().getString(R.string.ao9);
            } else if (this.f186343p.f()) {
                string = getContext().getResources().getString(R.string.aod);
            } else {
                if (this.f186343p.f428030e == 3) {
                    string = getContext().getResources().getString(R.string.ao6);
                }
            }
            rVar.q(string);
            this.f186340m.a();
            return;
        }
        e0 e0Var2 = this.f186343p;
        e0Var2.f428031f = str;
        if (x8.K0(str)) {
            e0Var2.a();
            e0Var2.E = false;
            e0Var2.L = false;
            e0Var2.h(true);
            return;
        }
        if (e0Var2.f428030e == 4) {
            e0Var2.a();
            e0Var2.E = false;
            e0Var2.L = false;
            e0Var2.j(str);
            return;
        }
        if (e0Var2.f()) {
            e0Var2.E = true;
            e0Var2.L = false;
            e0Var2.g();
            e0Var2.k(str, false);
            if (e0Var2.f428035m) {
                x3.i(new c0(e0Var2, str), 200L);
                return;
            }
            return;
        }
        e0Var2.k(str, true);
        boolean z16 = e0Var2.f428035m;
        if (z16 && e0Var2.E && z16) {
            x3.i(new c0(e0Var2, str), 200L);
        }
        if (e0Var2.f428037o) {
            e0Var2.j(str);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.a99;
    }

    @Override // m50.j
    public void h2(boolean z16, String[] strArr, long j16, int i16) {
    }

    @Override // com.tencent.mm.ui.tools.j7
    public boolean h5(String str) {
        hideVKB();
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        if (x8.K0(this.f186335e)) {
            this.f186335e = getIntent().getStringExtra("enterprise_biz_name");
            this.f186336f = getIntent().getStringExtra("enterprise_biz_father_name");
            this.f186337g = getIntent().getIntExtra("biz_chat_search_scene", 1);
            this.f186338h = getIntent().getStringExtra("biz_chat_search_text");
            if (x8.K0(this.f186335e)) {
                finish();
            }
        }
        this.f186341n = (BizChatSearchListView) findViewById(R.id.ask);
        this.f186342o = (TextView) findViewById(R.id.kcj);
        e0 e0Var = new e0(getContext(), this.f186335e, this.f186336f, this.f186337g);
        this.f186343p = e0Var;
        if (e0Var.f()) {
            g0 g0Var = new g0(null);
            this.f186339i = g0Var;
            BizChatSearchListView bizChatSearchListView = this.f186341n;
            View viewInflate = View.inflate(getContext(), R.layout.bsg, null);
            g0Var.f428056a = viewInflate.findViewById(R.id.imc);
            g0Var.f428057b = viewInflate.findViewById(R.id.im1);
            g0Var.f428058c = viewInflate.findViewById(R.id.imi);
            View view = g0Var.f428056a;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/bizchat/BizChatSearchUI$BizChatLoadFooter", "inflateFooterView", "(Landroid/content/Context;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/bizchat/BizChatSearchUI$BizChatLoadFooter", "inflateFooterView", "(Landroid/content/Context;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = g0Var.f428057b;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/bizchat/BizChatSearchUI$BizChatLoadFooter", "inflateFooterView", "(Landroid/content/Context;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/ui/bizchat/BizChatSearchUI$BizChatLoadFooter", "inflateFooterView", "(Landroid/content/Context;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view3 = g0Var.f428058c;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/ui/bizchat/BizChatSearchUI$BizChatLoadFooter", "inflateFooterView", "(Landroid/content/Context;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/ui/bizchat/BizChatSearchUI$BizChatLoadFooter", "inflateFooterView", "(Landroid/content/Context;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            bizChatSearchListView.addFooterView(viewInflate);
            L6(0);
        }
        this.f186341n.setAdapter((ListAdapter) this.f186343p);
        this.f186341n.setOnItemClickListener(new b0(this));
        this.f186341n.setOnTouchListener(this);
        if (this.f186343p.f()) {
            this.f186341n.setOnScrollListener(this.f186344q);
        }
        iw0.r rVar = new iw0.r();
        this.f186340m = rVar;
        rVar.c(this.f186343p.d());
        iw0.r rVar2 = this.f186340m;
        rVar2.f273177u = this;
        rVar2.f197216i = this;
        rVar2.f273174r = false;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
    }

    @Override // com.tencent.mm.ui.MMActivity, androidx.activity.ComponentActivity, android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        this.f186340m.j(this, menu);
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.f186340m.s();
        this.f186340m.a();
    }

    @Override // com.tencent.mm.ui.MMActivity, android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        this.f186340m.m(this, menu);
        return true;
    }

    @Override // m50.j
    public void y2() {
    }
}
