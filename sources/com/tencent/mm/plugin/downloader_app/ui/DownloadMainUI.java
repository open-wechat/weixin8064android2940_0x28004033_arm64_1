package com.tencent.mm.plugin.downloader_app.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewStub;
import bv4.n0;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.R;
import com.tencent.mm.plugin.downloader_app.model.k0;
import com.tencent.mm.plugin.downloader_app.model.l0;
import com.tencent.mm.plugin.downloader_app.model.m0;
import com.tencent.mm.plugin.downloader_app.model.p0;
import com.tencent.mm.plugin.downloader_app.model.r0;
import com.tencent.mm.pluginsdk.model.app.w;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import cs.c;
import ds.i0;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import js1.g;
import ns1.b;
import org.json.JSONException;
import org.json.JSONObject;
import os1.a;
import ph5.g0;
import qu2.e;
import rd5.t0;
import ss1.o;
import wh1.t;
import ys1.k;
import ys1.l;
import ys1.m;
import ys1.n;
import ys1.q0;
import ys1.r;

/* loaded from: classes9.dex */
public class DownloadMainUI extends MMActivity {

    /* renamed from: t */
    public static final /* synthetic */ int f91997t = 0;

    /* renamed from: e */
    public TaskListView f91998e;

    /* renamed from: f */
    public DeleteTaskFooterView f91999f;

    /* renamed from: g */
    public TaskManagerHeaderView f92000g;

    /* renamed from: h */
    public View f92001h;

    /* renamed from: i */
    public boolean f92002i;

    /* renamed from: m */
    public m0 f92003m;

    /* renamed from: n */
    public String f92004n;

    /* renamed from: o */
    public boolean f92005o = false;

    /* renamed from: p */
    public int f92006p;

    /* renamed from: q */
    public View f92007q;

    /* renamed from: r */
    public g f92008r;

    /* renamed from: s */
    public l0 f92009s;

    public final void K6() {
        int size = this.f91998e.getSize();
        for (int i16 = 0; i16 < size; i16++) {
            q0 q0Var = (q0) this.f91998e.o0(i16);
            if (q0Var != null) {
                View view = q0Var.f439185d;
                if (view instanceof TaskItemView) {
                    ((TaskItemView) view).a(false);
                }
            }
        }
    }

    public final void L6() {
        a aVarD;
        this.f92004n = getIntent().getStringExtra("appId");
        boolean booleanExtra = getIntent().getBooleanExtra("view_task", false);
        this.f92005o = booleanExtra;
        m2.j("MicroMsg.DownloadMainUI", "initData, appId : %s, viewTask : %b", this.f92004n, Boolean.valueOf(booleanExtra));
        i0 i0Var = (i0) n0.c(i0.class);
        String str = this.f92004n;
        ((c) i0Var).getClass();
        w.g(str);
        if (this.f92006p == 1 && (aVarD = com.tencent.mm.plugin.downloader.model.m0.d(this.f92004n)) != null) {
            ns1.c cVar = new ns1.c();
            cVar.a(aVarD);
            cVar.f314013j = 0L;
            b.c(19, cVar);
        }
        ((t0) t0.f344539d).g(new r(this));
    }

    public final void M6(m0 m0Var, boolean z16) {
        this.f92008r = m0Var != null ? m0Var.f91935d : null;
        if (m0Var != null) {
            Map map = m0Var.f91933b;
            if (!(((HashMap) map).size() == 0)) {
                LinkedList linkedListC = r0.c();
                LinkedList<com.tencent.mm.plugin.downloader_app.model.q0> linkedList = m0Var.f91934c;
                linkedList.clear();
                if (!x8.L0(linkedListC)) {
                    Iterator it = linkedListC.iterator();
                    int i16 = 0;
                    int i17 = 0;
                    int i18 = 0;
                    while (it.hasNext()) {
                        com.tencent.mm.plugin.downloader_app.model.q0 q0Var = (com.tencent.mm.plugin.downloader_app.model.q0) ((HashMap) map).get((String) it.next());
                        if (q0Var != null) {
                            int i19 = q0Var.f91942c;
                            if (i19 == 2) {
                                i16++;
                                q0Var.f91943d = i16;
                            } else if (i19 == 4) {
                                i17++;
                                q0Var.f91943d = i17;
                            } else if (i19 == 6) {
                                i18++;
                                q0Var.f91943d = i18;
                            }
                            linkedList.add(q0Var);
                        }
                    }
                    com.tencent.mm.plugin.downloader_app.model.q0 q0Var2 = new com.tencent.mm.plugin.downloader_app.model.q0(8);
                    q0Var2.f91953n = m0Var.f91935d;
                    linkedList.add(q0Var2);
                }
                if (x8.L0(linkedList)) {
                    N6(true);
                    return;
                }
                N6(false);
                if (linkedList.size() > 1) {
                    g0.t(linkedList, new o());
                }
                this.f91998e.setData(linkedList);
                return;
            }
        }
        if (z16) {
            N6(true);
        }
    }

    public final void N6(boolean z16) {
        if (z16) {
            View view = this.f92001h;
            if (view instanceof ViewStub) {
                View viewInflate = ((ViewStub) view).inflate();
                this.f92001h = viewInflate;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(viewInflate, arrayList.toArray(), "com/tencent/mm/plugin/downloader_app/ui/DownloadMainUI", "showNoTaskLayout", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewInflate.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewInflate, "com/tencent/mm/plugin/downloader_app/ui/DownloadMainUI", "showNoTaskLayout", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        } else {
            View view2 = this.f92001h;
            if (!(view2 instanceof ViewStub)) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/downloader_app/ui/DownloadMainUI", "showNoTaskLayout", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/downloader_app/ui/DownloadMainUI", "showNoTaskLayout", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        if (z16) {
            View view3 = this.f92001h;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/downloader_app/ui/DownloadMainUI", "showNoTaskLayout", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/downloader_app/ui/DownloadMainUI", "showNoTaskLayout", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ((NoTaskLayout) this.f92001h).setData(this.f92008r);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        if (this.f92006p == 3) {
            overridePendingTransition(R.anim.a6, R.anim.af);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.a4n;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        l0 l0Var;
        boolean z16;
        TaskListView taskListView = this.f91998e;
        if (taskListView != null) {
            if (taskListView.f92046c2) {
                taskListView.j1();
                z16 = true;
            } else {
                z16 = false;
            }
            if (z16) {
                return;
            }
        }
        if ((this.f92006p == 2) && (l0Var = this.f92009s) != null && l0Var.p2(2)) {
            K6();
        } else {
            super.onBackPressed();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws JSONException, UnsupportedEncodingException {
        String strEncode;
        super.onCreate(bundle);
        int intExtra = getIntent().getIntExtra("from_scene", 0);
        this.f92006p = intExtra;
        if (intExtra == 3) {
            overridePendingTransition(R.anim.es, R.anim.a_);
        } else if (intExtra == 4) {
            overridePendingTransition(R.anim.ea, R.anim.e6);
        }
        m2.j("MicroMsg.DownloadMainUI", "onCreate: " + System.currentTimeMillis(), null);
        this.f92002i = true;
        setActionbarColor(getResources().getColor(R.color.k9));
        showActionbarLine();
        setMMTitle(R.string.l8f);
        setBackBtn(new k(this));
        addIconOptionMenu(0, R.string.y8, R.raw.actionbar_icon_dark_search, new l(this));
        this.f91998e = (TaskListView) findViewById(R.id.i38);
        this.f91999f = (DeleteTaskFooterView) findViewById(R.id.cte);
        TaskListView taskListView = this.f91998e;
        taskListView.f92044a2 = new m(this);
        taskListView.setOnItemButtonClickListener(new n(this));
        this.f91998e.f92045b2 = new ys1.o(this);
        this.f92000g = (TaskManagerHeaderView) findViewById(R.id.gzh);
        this.f92001h = findViewById(R.id.kcu);
        L6();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(oa.b.SOURCE, this.f92006p);
        } catch (JSONException unused) {
        }
        try {
            strEncode = URLEncoder.encode(jSONObject.toString(), rv.f32703b);
        } catch (UnsupportedEncodingException unused2) {
            strEncode = "";
        }
        vs1.a.b(10, 0, 0, 1, "", "", strEncode);
        l0 l0Var = new l0(new t(this));
        this.f92009s = l0Var;
        l0Var.x(16, "GameDownloadFloatBall");
        LinkedList linkedList = k0.f91919v;
        com.tencent.mm.plugin.downloader_app.model.i0.f91916a.j2(false);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        p0.f91938a = null;
        l0 l0Var = this.f92009s;
        if (l0Var != null) {
            l0Var.r2();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        setIntent(intent);
        this.f91998e.j1();
        L6();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        js1.b bVar;
        super.onPause();
        m0 m0Var = this.f92003m;
        if (m0Var != null) {
            m0Var.getClass();
            su2.c cVarAa = ((com.tencent.mm.plugin.game.commlib.l) ((e) n0.c(e.class))).aa();
            cVarAa.getClass();
            if (!x8.K0("pb_appinfo") && (bVar = m0Var.f91932a) != null) {
                try {
                    cVarAa.O0("pb_appinfo", bVar.toByteArray());
                } catch (IOException e16) {
                    m2.e("MicroMsg.PBCacheStorage", "Saving Failed: %s", e16.getMessage());
                }
            }
        }
        l0 l0Var = this.f92009s;
        if (l0Var != null) {
            l0Var.F1();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (!this.f92002i) {
            m0 m0VarA = p0.a();
            this.f92003m = m0VarA;
            M6(m0VarA, true);
        }
        this.f92002i = false;
        l0 l0Var = this.f92009s;
        if (l0Var != null) {
            l0Var.E1();
        }
    }
}
