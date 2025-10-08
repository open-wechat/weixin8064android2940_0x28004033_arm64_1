package com.tencent.mm.plugin.finder.live.viewmodel;

import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.refreshLayout.WxRefreshLayout;
import java.util.ArrayList;
import java.util.Collections;
import wq4.by2;
import wq4.d12;

/* loaded from: classes7.dex */
public final class e2 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final AppCompatActivity f110602d;

    /* renamed from: e, reason: collision with root package name */
    public View f110603e;

    /* renamed from: f, reason: collision with root package name */
    public View f110604f;

    /* renamed from: g, reason: collision with root package name */
    public WxRefreshLayout f110605g;

    /* renamed from: h, reason: collision with root package name */
    public RecyclerView f110606h;

    /* renamed from: i, reason: collision with root package name */
    public View f110607i;

    /* renamed from: m, reason: collision with root package name */
    public View f110608m;

    /* renamed from: n, reason: collision with root package name */
    public EditText f110609n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f110610o;

    /* renamed from: p, reason: collision with root package name */
    public View f110611p;

    /* renamed from: q, reason: collision with root package name */
    public g32.c5 f110612q;

    /* renamed from: r, reason: collision with root package name */
    public String f110613r;

    /* renamed from: s, reason: collision with root package name */
    public String f110614s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f110615t;

    /* renamed from: u, reason: collision with root package name */
    public final ArrayList f110616u;

    /* renamed from: v, reason: collision with root package name */
    public final od2.f f110617v;

    /* renamed from: w, reason: collision with root package name */
    public s1 f110618w;

    /* renamed from: x, reason: collision with root package name */
    public di5.l f110619x;

    public e2(AppCompatActivity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f110602d = activity;
        this.f110613r = "";
        this.f110614s = "";
        this.f110616u = new ArrayList();
        this.f110617v = new od2.f();
    }

    public static final void a(e2 e2Var, boolean z16) {
        if (!z16) {
            s1 s1Var = e2Var.f110618w;
            if (s1Var != null) {
                LinearLayout linearLayout = s1Var.f110925h;
                if (linearLayout == null) {
                    kotlin.jvm.internal.o.o("container");
                    throw null;
                }
                linearLayout.setVisibility(8);
            }
            View view = e2Var.f110607i;
            if (view == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/FinderGameLiveSearchUIC", "configRecentPlayContainer", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/viewmodel/FinderGameLiveSearchUIC", "configRecentPlayContainer", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        s1 s1Var2 = e2Var.f110618w;
        if (s1Var2 != null && s1Var2.f110930p.getItemCount() > 0) {
            LinearLayout linearLayout2 = s1Var2.f110925h;
            if (linearLayout2 == null) {
                kotlin.jvm.internal.o.o("container");
                throw null;
            }
            linearLayout2.setVisibility(0);
        }
        View view2 = e2Var.f110607i;
        if (view2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/FinderGameLiveSearchUIC", "configRecentPlayContainer", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/viewmodel/FinderGameLiveSearchUIC", "configRecentPlayContainer", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        TextView textView = e2Var.f110610o;
        if (textView == null) {
            return;
        }
        textView.setVisibility(8);
    }

    public final void b(qd2.k gameSearchItem, boolean z16) {
        String string;
        kotlin.jvm.internal.o.g(gameSearchItem, "gameSearchItem");
        by2 by2Var = (by2) gameSearchItem.f335596d.getCustom(1);
        if (by2Var == null || (string = by2Var.getString(0)) == null) {
            string = "";
        }
        i62.v vVar = new i62.v(string, 0, false, null, false, null, 60, null);
        AppCompatActivity appCompatActivity = this.f110602d;
        vVar.q(appCompatActivity, appCompatActivity.getResources().getString(R.string.f9y), 500L);
        ma5.g gVarJ = vVar.j();
        kotlin.jvm.internal.o.e(appCompatActivity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        gVarJ.m((MMActivity) appCompatActivity).K(new t1(this, string));
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        d12 d12Var;
        rg0.j1.d().s(4140, this);
        ArrayList arrayList = this.f110616u;
        int size = arrayList.size();
        if (i16 == 0 && i17 == 0) {
            g32.c5 c5Var = n1Var instanceof g32.c5 ? (g32.c5) n1Var : null;
            if (c5Var != null && (d12Var = c5Var.f235395i) != null) {
                arrayList.addAll(d12Var.getList(1));
                String string = d12Var.getString(3);
                if (string == null) {
                    string = "";
                }
                this.f110614s = string;
                this.f110615t = d12Var.getBoolean(2);
            }
        }
        int size2 = arrayList.size();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderGameLiveSearchUIC", "originSize:" + size + ", currentSize:" + size2 + ", offset:" + this.f110614s + ", hasNext:" + this.f110615t, null);
        ah0.v.V(new d2(this, i16, size, size2));
    }
}
