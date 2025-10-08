package com.tencent.mm.plugin.fts.ui;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import kotlin.Metadata;
import nt0.kc;
import wq4.de5;
import wq4.gk0;
import wq4.nt4;
import wq4.ot4;
import wq4.x46;
import wq4.z46;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/fts/ui/FTSBizDetailUI;", "Lcom/tencent/mm/plugin/fts/ui/FTSBaseUI;", "Lcom/tencent/mm/modelbase/u0;", "<init>", "()V", "ui-fts_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class FTSBizDetailUI extends FTSBaseUI implements com.tencent.mm.modelbase.u0 {
    public static final /* synthetic */ int F = 0;
    public mh4.j1 A;
    public long C;

    /* renamed from: r, reason: collision with root package name */
    public k1 f129630r;

    /* renamed from: s, reason: collision with root package name */
    public View f129631s;

    /* renamed from: t, reason: collision with root package name */
    public View f129632t;

    /* renamed from: u, reason: collision with root package name */
    public View f129633u;

    /* renamed from: v, reason: collision with root package name */
    public View f129634v;

    /* renamed from: w, reason: collision with root package name */
    public LinearLayout f129635w;

    /* renamed from: x, reason: collision with root package name */
    public TextView f129636x;

    /* renamed from: y, reason: collision with root package name */
    public TextView f129637y;

    /* renamed from: z, reason: collision with root package name */
    public ot4 f129638z;

    /* renamed from: p, reason: collision with root package name */
    public final String f129628p = "MicroMsg.FTS.FTSBizDetailUI";

    /* renamed from: q, reason: collision with root package name */
    public int f129629q = 251658241;
    public final oh5.g B = oh5.h.a(new m1(this));
    public final HashSet D = new HashSet();
    public int E = 1;

    public static final void W6(FTSBizDetailUI fTSBizDetailUI, String str) {
        int iY6 = fTSBizDetailUI.Y6();
        ((o10.u) ((q10.q) bv4.n0.c(q10.q.class))).getClass();
        String string = es2.n.k(iY6).toString();
        HashMap map = new HashMap();
        map.put("sceneActionType", "1");
        map.put("isHomePage", "0");
        map.put("needCameraIcon", "0");
        Object[] objArr = new Object[4];
        objArr[0] = 35;
        ot4 ot4Var = fTSBizDetailUI.f129638z;
        String str2 = ot4Var != null ? ot4Var.f406783d : null;
        if (str2 == null) {
            str2 = "";
        }
        objArr[1] = str2;
        objArr[2] = str;
        objArr[3] = Long.valueOf(fTSBizDetailUI.C);
        String str3 = String.format("%s:%s:%s:%s", Arrays.copyOf(objArr, 4));
        kotlin.jvm.internal.o.f(str3, "format(...)");
        map.put("parentSearchID", str3);
        map.put("businessType", String.valueOf(fTSBizDetailUI.X6()));
        ((com.tencent.mm.plugin.websearch.d1) ((mh4.w0) bv4.n0.c(mh4.w0.class))).ga(fTSBizDetailUI, iY6, str, string, false, map, fTSBizDetailUI.X6(), true, "");
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI
    public c0 L6(t0 t0Var) {
        k1 k1Var = this.f129630r;
        if (k1Var != null) {
            return k1Var;
        }
        int i16 = this.f129629q;
        k1 k1Var2 = new k1(this, i16 != 0 ? i16 != 1 ? 5 : 6 : 7, i16);
        this.f129630r = k1Var2;
        return k1Var2;
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI
    public String N6() {
        String string = this.f129629q == 1 ? getString(R.string.nuf) : getString(R.string.ffo);
        kotlin.jvm.internal.o.d(string);
        String stringExtra = getIntent().getStringExtra("key_hint");
        if (stringExtra != null) {
            return stringExtra;
        }
        String string2 = getString(R.string.id6, string);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        return string2;
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI, com.tencent.mm.plugin.fts.ui.a0
    public void Q3(int i16, boolean z16) {
        super.Q3(i16, z16);
        b7();
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI
    public void S6() {
        super.S6();
        TextView textView = this.f129593g;
        if (textView != null) {
            textView.setText(this.f129629q == 1 ? getString(R.string.nab) : getString(R.string.nac));
        }
        this.f129591e.setVisibility(0);
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI
    public void U6() {
        super.U6();
        if (this.A != null) {
            rg0.j1.d().d(this.A);
            this.A = null;
        }
        this.C = es2.n.g(Y6());
        nt4 nt4Var = new nt4();
        nt4Var.f405993d = this.f129597n;
        nt4Var.f405995f = String.valueOf((String) ((oh5.n) this.B).getValue());
        nt4Var.f405996g = String.valueOf(this.C);
        nt4Var.f406001o = Y6();
        nt4Var.f406002p = X6();
        nt4Var.f406004r = com.tencent.mm.plugin.websearch.o1.a(0);
        mh4.j1 j1Var = new mh4.j1(nt4Var);
        rg0.j1.d().g(j1Var);
        this.A = j1Var;
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI
    public void V6() {
        super.V6();
        this.E = 1;
        this.f129638z = null;
        View view = this.f129632t;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/fts/ui/FTSBizDetailUI", "resetUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/fts/ui/FTSBizDetailUI", "resetUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view2 = this.f129633u;
        if (view2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/fts/ui/FTSBizDetailUI", "resetUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/fts/ui/FTSBizDetailUI", "resetUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.D.clear();
        if (this.A != null) {
            rg0.j1.d().d(this.A);
            this.A = null;
        }
    }

    public final int X6() {
        return this.f129629q != 1 ? 51 : 52;
    }

    public final int Y6() {
        return this.f129629q != 1 ? 69 : 185;
    }

    public final void Z6(gk0 gk0Var, ot4 ot4Var, int i16) {
        String str;
        String str2;
        de5 de5Var = new de5();
        StringBuilder sb6 = new StringBuilder("bizsugresultreport=1&searchid=");
        sb6.append(ot4Var.f406783d);
        sb6.append("&query=");
        sb6.append(eo.r0.b(this.f129597n, "utf8"));
        sb6.append("&scene=");
        sb6.append(Y6());
        sb6.append("&businesstype=");
        sb6.append(X6());
        sb6.append("&type=");
        sb6.append(i16);
        sb6.append("&clienttimestamp=");
        sb6.append(kc.c());
        sb6.append("&docid=");
        x46 x46Var = gk0Var.f399997d;
        String str3 = "";
        if (x46Var == null || (str = x46Var.f414010e) == null) {
            str = "";
        }
        sb6.append(str);
        sb6.append("&sugpos=");
        sb6.append(gk0Var.f399998e + 1);
        sb6.append("&iss1sitem=0&sugresult=");
        x46 x46Var2 = gk0Var.f399997d;
        if (x46Var2 != null && (str2 = x46Var2.f414009d) != null) {
            str3 = str2;
        }
        sb6.append(eo.r0.b(str3, "utf8"));
        de5Var.f397325t = sb6.toString();
        com.tencent.mm.sdk.platformtools.m2.j(this.f129628p, "reportSugAction " + de5Var.f397325t, null);
        rg0.j1.d().g(new mh4.u1(de5Var));
    }

    public final void a7(ot4 ot4Var, int i16) {
        de5 de5Var = new de5();
        de5Var.f397325t = "bizsugresultreport=1&searchid=" + ot4Var.f406783d + "&query=" + eo.r0.b(this.f129597n, "utf8") + "&scene=" + Y6() + "&businesstype=" + X6() + "&type=" + i16 + "&clienttimestamp=" + kc.c() + "&iss1sitem=1&docid=" + eo.r0.b(this.f129597n, "utf8");
        StringBuilder sb6 = new StringBuilder("reportWebSearchBarAction ");
        sb6.append(de5Var.f397325t);
        com.tencent.mm.sdk.platformtools.m2.j(this.f129628p, sb6.toString(), null);
        rg0.j1.d().g(new mh4.u1(de5Var));
    }

    public final void b7() {
        z46 z46Var;
        LinkedList linkedList;
        if (mh4.l2.l()) {
            return;
        }
        LinearLayout linearLayout = this.f129635w;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
        }
        View view = this.f129632t;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/fts/ui/FTSBizDetailUI", "updateFooterView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/fts/ui/FTSBizDetailUI", "updateFooterView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view2 = this.f129633u;
        if (view2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/fts/ui/FTSBizDetailUI", "updateFooterView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/fts/ui/FTSBizDetailUI", "updateFooterView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        String stringExtra = getIntent().getStringExtra("key_search_bar_title_suffix");
        if (stringExtra == null) {
            stringExtra = getString(R.string.f48013fg4);
        }
        kotlin.jvm.internal.o.d(stringExtra);
        TextView textView = this.f129636x;
        if (textView != null) {
            textView.setText(es2.q.m(getString(R.string.f48015fh0), stringExtra, this.f129597n + "  "));
        }
        ot4 ot4Var = this.f129638z;
        if (ot4Var == null || (z46Var = ot4Var.f406789m) == null || (linkedList = z46Var.f415736d) == null) {
            return;
        }
        if (!(linkedList.size() > 0)) {
            linkedList = null;
        }
        if (linkedList != null) {
            int i16 = 0;
            for (Object obj : linkedList) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                x46 x46Var = (x46) obj;
                View viewInflate = getLayoutInflater().inflate(R.layout.bdc, (ViewGroup) this.f129635w, false);
                viewInflate.setOnClickListener(new n1(this));
                TextView textView2 = (TextView) viewInflate.findViewById(R.id.cgi);
                textView2.setText(x46Var.f414009d);
                textView2.setContentDescription(x46Var.f414009d + getResources().getString(R.string.f48020fh5));
                gk0 gk0Var = new gk0();
                gk0Var.f399997d = x46Var;
                gk0Var.f399998e = i16;
                viewInflate.setTag(gk0Var);
                LinearLayout linearLayout2 = this.f129635w;
                if (linearLayout2 != null) {
                    linearLayout2.addView(viewInflate);
                }
                i16 = i17;
            }
            LinearLayout linearLayout3 = this.f129635w;
            if (linearLayout3 == null) {
                return;
            }
            linearLayout3.setVisibility(0);
        }
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI
    public View getFooterView() {
        View viewInflate = getLayoutInflater().inflate(R.layout.bd_, (ViewGroup) null, false);
        this.f129631s = viewInflate;
        if (viewInflate != null) {
            this.f129633u = viewInflate.findViewById(R.id.phq);
            this.f129632t = viewInflate.findViewById(R.id.pht);
            this.f129634v = viewInflate.findViewById(R.id.phs);
            this.f129636x = (TextView) viewInflate.findViewById(R.id.phv);
            this.f129637y = (TextView) viewInflate.findViewById(R.id.phr);
            this.f129635w = (LinearLayout) viewInflate.findViewById(R.id.ltp);
        }
        View view = this.f129634v;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/fts/ui/FTSBizDetailUI", "getFooterView", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/fts/ui/FTSBizDetailUI", "getFooterView", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        TextView textView = this.f129637y;
        if (textView != null) {
            textView.setVisibility(8);
        }
        View view2 = this.f129633u;
        if (view2 != null) {
            view2.setOnClickListener(new l1(this));
        }
        return this.f129631s;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bbu;
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.f129629q = getIntent().getIntExtra("intent_service_type", 251658241);
        super.onCreate(bundle);
        ((com.tencent.mm.plugin.fts.n) ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).Ia()).f129535c = true;
        rg0.j1.d().a(1076, this);
        this.f129595i.getFtsEditText().g();
        this.f129595i.getFtsEditText().m();
        this.f129595i.getFtsEditText().s();
    }

    @Override // com.tencent.mm.plugin.fts.ui.FTSBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        rg0.j1.d().s(1076, this);
        ((com.tencent.mm.plugin.fts.n) ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).Ia()).g();
        k1 k1Var = this.f129630r;
        if (k1Var != null) {
            k1Var.g();
        }
        super.onDestroy();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        z46 z46Var;
        LinkedList linkedList;
        mh4.j1 j1Var = this.A;
        if (j1Var != null) {
            if (!kotlin.jvm.internal.o.b(n1Var, j1Var)) {
                j1Var = null;
            }
            if (j1Var != null) {
                this.f129638z = j1Var.f305182f;
                StringBuilder sb6 = new StringBuilder("onSceneEnd searchResponse GuideText:");
                ot4 ot4Var = this.f129638z;
                sb6.append(ot4Var != null ? ot4Var.f406787h : null);
                sb6.append(" size:");
                ot4 ot4Var2 = this.f129638z;
                sb6.append((ot4Var2 == null || (z46Var = ot4Var2.f406789m) == null || (linkedList = z46Var.f415736d) == null) ? null : Integer.valueOf(linkedList.size()));
                com.tencent.mm.sdk.platformtools.m2.j(this.f129628p, sb6.toString(), null);
                b7();
            }
        }
    }
}
