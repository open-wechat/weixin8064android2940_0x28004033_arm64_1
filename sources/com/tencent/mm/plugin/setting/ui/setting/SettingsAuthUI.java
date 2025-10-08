package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.widget.recyclerview.LoadMoreRecyclerView;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/setting/ui/setting/SettingsAuthUI;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "com/tencent/mm/plugin/setting/ui/setting/y7", "plugin-setting_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class SettingsAuthUI extends MMActivity {

    /* renamed from: y, reason: collision with root package name */
    public static final /* synthetic */ int f150931y = 0;

    /* renamed from: f, reason: collision with root package name */
    public View f150933f;

    /* renamed from: g, reason: collision with root package name */
    public int f150934g;

    /* renamed from: h, reason: collision with root package name */
    public int f150935h;

    /* renamed from: i, reason: collision with root package name */
    public int f150936i;

    /* renamed from: m, reason: collision with root package name */
    public int f150937m;

    /* renamed from: o, reason: collision with root package name */
    public y7 f150939o;

    /* renamed from: p, reason: collision with root package name */
    public byte[] f150940p;

    /* renamed from: q, reason: collision with root package name */
    public Integer f150941q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f150942r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f150943s;

    /* renamed from: u, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.r3 f150945u;

    /* renamed from: v, reason: collision with root package name */
    public o55.r f150946v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f150947w;

    /* renamed from: x, reason: collision with root package name */
    public View f150948x;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f150932e = oh5.h.a(new n8(this));

    /* renamed from: n, reason: collision with root package name */
    public int f150938n = -1;

    /* renamed from: t, reason: collision with root package name */
    public int f150944t = -1;

    public static final void K6(SettingsAuthUI settingsAuthUI) {
        if (settingsAuthUI.f150947w) {
            return;
        }
        settingsAuthUI.f150947w = true;
        AppCompatActivity context = settingsAuthUI.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ((o7) d05.z.f207384a.a(context).a(o7.class)).B3(settingsAuthUI.f150940p);
    }

    public static final void L6(SettingsAuthUI settingsAuthUI) {
        if (settingsAuthUI.f150937m <= 0 || settingsAuthUI.f150938n <= 0) {
            return;
        }
        settingsAuthUI.Q6(settingsAuthUI.O6().f271854e.getVisibility() == 0);
        settingsAuthUI.P6(settingsAuthUI.O6().f271852c.getVisibility() == 0);
        if (settingsAuthUI.f150942r) {
            settingsAuthUI.N6();
        }
    }

    public static final boolean M6(SettingsAuthUI settingsAuthUI) {
        int i16;
        int i17 = settingsAuthUI.f150937m;
        if (i17 <= 0 || (i16 = settingsAuthUI.f150934g) <= 0 || settingsAuthUI.f150938n >= 0) {
            return false;
        }
        settingsAuthUI.f150938n = i17 - i16;
        int dimensionPixelSize = i16 - settingsAuthUI.getContext().getResources().getDimensionPixelSize(R.dimen.f36535df);
        settingsAuthUI.f150935h = dimensionPixelSize;
        settingsAuthUI.f150936i = dimensionPixelSize + settingsAuthUI.getContext().getResources().getDimensionPixelSize(R.dimen.f36511cs);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsAuthUI", "updateViewParams titleHeaderHeight: " + settingsAuthUI.f150934g + ", containerViewHeight: " + settingsAuthUI.f150938n + ", startOffset: " + settingsAuthUI.f150935h + ", endOffset: " + settingsAuthUI.f150936i, null);
        return true;
    }

    public final void N6() {
        y7 y7Var;
        y7 y7Var2 = this.f150939o;
        if (y7Var2 != null && y7Var2.v()) {
            this.f150942r = true;
            String string = getResources().getString(R.string.ipj);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            R6(true, string);
            y7 y7Var3 = this.f150939o;
            if (y7Var3 != null) {
                int itemCount = y7Var3.getItemCount() - 1;
                List list = y7Var3.f152221f;
                u7 u7Var = (u7) ph5.n0.Y(list, itemCount);
                if (u7Var != null && u7Var.f152059a == 2) {
                    ((ArrayList) list).remove(itemCount);
                    y7Var3.notifyDataSetChanged();
                }
            }
        } else {
            this.f150942r = false;
            R6(false, "");
        }
        if (!this.f150943s && (y7Var = this.f150939o) != null && !y7Var.v()) {
            this.f150943s = true;
            removeAllOptionMenu();
            addIconOptionMenu(800, R.string.f46521y8, R.raw.icons_outlined_search, new o8(this));
        } else {
            y7 y7Var4 = this.f150939o;
            if (y7Var4 != null && y7Var4.v()) {
                this.f150943s = false;
                removeAllOptionMenu();
            }
        }
    }

    public final ip3.a O6() {
        return (ip3.a) ((oh5.n) this.f150932e).getValue();
    }

    public final void P6(boolean z16) {
        O6().f271852c.setVisibility(z16 ? 0 : 8);
        if (z16) {
            LinearLayout linearLayout = O6().f271852c;
            ViewGroup.LayoutParams layoutParams = O6().f271852c.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = null;
            } else if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = ((int) (this.f150938n * 0.3f)) - getResources().getDimensionPixelSize(R.dimen.f36520d1);
            }
            linearLayout.setLayoutParams(layoutParams);
            if (rg0.j1.d().o() == 0) {
                O6().f271853d.setText(getResources().getString(R.string.ipm));
            } else {
                O6().f271853d.setText(getResources().getString(R.string.ipl));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void Q6(boolean r7) {
        /*
            r6 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "showLoading show: "
            r0.<init>(r1)
            r0.append(r7)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "MicroMsg.SettingsAuthUI"
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)
            if (r7 == 0) goto L64
            com.tencent.mm.plugin.setting.ui.setting.y7 r7 = r6.f150939o
            r0 = 0
            if (r7 == 0) goto L24
            boolean r7 = r7.v()
            r1 = 1
            if (r7 != r1) goto L24
            goto L25
        L24:
            r1 = r0
        L25:
            if (r1 == 0) goto L64
            ip3.a r7 = r6.O6()
            android.widget.ProgressBar r7 = r7.f271854e
            ip3.a r1 = r6.O6()
            android.widget.ProgressBar r1 = r1.f271854e
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            if (r1 == 0) goto L57
            boolean r2 = r1 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r2 == 0) goto L56
            r2 = r1
            android.view.ViewGroup$MarginLayoutParams r2 = (android.view.ViewGroup.MarginLayoutParams) r2
            int r3 = r6.f150938n
            float r3 = (float) r3
            r4 = 1050253722(0x3e99999a, float:0.3)
            float r3 = r3 * r4
            int r3 = (int) r3
            android.content.res.Resources r4 = r6.getResources()
            r5 = 2131165424(0x7f0700f0, float:1.7945065E38)
            int r4 = r4.getDimensionPixelSize(r5)
            int r3 = r3 - r4
            r2.topMargin = r3
        L56:
            r2 = r1
        L57:
            r7.setLayoutParams(r2)
            ip3.a r7 = r6.O6()
            android.widget.ProgressBar r7 = r7.f271854e
            r7.setVisibility(r0)
            goto L6f
        L64:
            ip3.a r7 = r6.O6()
            android.widget.ProgressBar r7 = r7.f271854e
            r0 = 8
            r7.setVisibility(r0)
        L6f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.setting.ui.setting.SettingsAuthUI.Q6(boolean):void");
    }

    public final void R6(boolean z16, String str) {
        O6().f271857h.setVisibility(z16 ? 0 : 8);
        O6().f271857h.setText(str);
        if (z16) {
            TextView textView = O6().f271857h;
            ViewGroup.LayoutParams layoutParams = O6().f271857h.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = null;
            } else if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = (int) (this.f150938n * 0.3f);
            }
            textView.setLayoutParams(layoutParams);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cl6;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 == 1000 && i17 == -1) {
            y7 y7Var = this.f150939o;
            boolean z16 = false;
            if (y7Var != null && y7Var.w(this.f150944t)) {
                z16 = true;
            }
            if (z16) {
                N6();
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        setMMTitle(R.string.ipn);
        hideActionbarLine();
        this.f150941q = Integer.valueOf(getResources().getColor(R.color.f35332c));
        getMMTitleView().setAlpha(0.0f);
        getWindow().getDecorView().setSystemUiVisibility(1280);
        this.f150934g = 0;
        setBackBtn(new z7(this));
        this.f150946v = new o55.r(this);
        LoadMoreRecyclerView settingsAuthRecyclerView = O6().f271855f;
        kotlin.jvm.internal.o.f(settingsAuthRecyclerView, "settingsAuthRecyclerView");
        y7 y7Var = new y7(this, settingsAuthRecyclerView);
        this.f150939o = y7Var;
        y7Var.f152225m = new c8(this);
        LoadMoreRecyclerView loadMoreRecyclerView = O6().f271855f;
        loadMoreRecyclerView.setAdapter(this.f150939o);
        loadMoreRecyclerView.setLayoutManager(new LinearLayoutManager(loadMoreRecyclerView.getContext()));
        loadMoreRecyclerView.setItemAnimator(null);
        View viewInflate = LayoutInflater.from(loadMoreRecyclerView.getContext()).inflate(R.layout.bp8, (ViewGroup) null);
        this.f150948x = viewInflate;
        kotlin.jvm.internal.o.d(viewInflate);
        ProgressBar progressBar = (ProgressBar) viewInflate.findViewById(R.id.imd);
        View view = this.f150948x;
        kotlin.jvm.internal.o.d(view);
        ((LinearLayout) view.findViewById(R.id.ime)).setOnClickListener(new d8(progressBar, this));
        View view2 = this.f150948x;
        kotlin.jvm.internal.o.d(view2);
        loadMoreRecyclerView.setLoadingView(view2);
        loadMoreRecyclerView.k1(false);
        loadMoreRecyclerView.setOnLoadingStateChangedListener(new e8(progressBar, this));
        View viewInflate2 = LayoutInflater.from(loadMoreRecyclerView.getContext()).inflate(R.layout.bp9, (ViewGroup) null);
        this.f150933f = viewInflate2;
        kotlin.jvm.internal.o.d(viewInflate2);
        com.tencent.mm.ui.oj.o0(((TextView) viewInflate2.findViewById(R.id.mp7)).getPaint(), 0.8f);
        View view3 = this.f150933f;
        kotlin.jvm.internal.o.d(view3);
        view3.getViewTreeObserver().addOnGlobalLayoutListener(new f8(this));
        View view4 = this.f150933f;
        kotlin.jvm.internal.o.d(view4);
        loadMoreRecyclerView.addHeaderView(view4);
        loadMoreRecyclerView.f(new g8(this));
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ((o7) d05.z.f207384a.a(context).a(o7.class)).f151869d = new h8(this);
        AppCompatActivity context2 = getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        ((q7) d05.z.f207384a.a(context2).a(q7.class)).f151925d = new i8(this);
        O6().f271851b.getViewTreeObserver().addOnGlobalLayoutListener(new j8(this));
        O6().f271852c.setOnClickListener(new k8(this));
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.f36506cn);
        com.tencent.mm.sdk.platformtools.x8.q(O6().f271856g, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ((o7) d05.z.f207384a.a(context).a(o7.class)).f151869d = null;
        AppCompatActivity context2 = getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        ((q7) d05.z.f207384a.a(context2).a(q7.class)).f151925d = null;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        setActionbarColor(getResources().getColor(R.color.f35332c));
        com.tencent.mm.ui.y9 controller = getController();
        Integer num = this.f150941q;
        kotlin.jvm.internal.o.d(num);
        controller.H0(num.intValue());
        p55.j bounceView = getBounceView();
        if (bounceView != null) {
            bounceView.setStart2EndBgColor(getResources().getColor(R.color.f35332c));
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet set) {
        kotlin.jvm.internal.o.g(set, "set");
        super.superImportUIComponents(set);
        set.add(o7.class);
        set.add(q7.class);
    }
}
