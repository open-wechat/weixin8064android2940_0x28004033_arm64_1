package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderLoadBar;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes2.dex */
public final class pi {

    /* renamed from: a, reason: collision with root package name */
    public final ea.i f127412a;

    /* renamed from: b, reason: collision with root package name */
    public final int f127413b;

    /* renamed from: c, reason: collision with root package name */
    public int f127414c;

    /* renamed from: d, reason: collision with root package name */
    public final TextView f127415d;

    /* renamed from: e, reason: collision with root package name */
    public final WeImageView f127416e;

    /* renamed from: f, reason: collision with root package name */
    public final ImageView f127417f;

    /* renamed from: g, reason: collision with root package name */
    public final ImageView f127418g;

    /* renamed from: h, reason: collision with root package name */
    public final ViewGroup f127419h;

    /* renamed from: i, reason: collision with root package name */
    public final TextView f127420i;

    /* renamed from: j, reason: collision with root package name */
    public final FinderLoadBar f127421j;

    /* renamed from: k, reason: collision with root package name */
    public final qi f127422k;

    public pi(ea.i tab, int i16, boolean z16) throws Resources.NotFoundException {
        float f16;
        float fG;
        ImageView imageView;
        Resources resources;
        View viewFindViewById;
        View viewFindViewById2;
        kotlin.jvm.internal.o.g(tab, "tab");
        this.f127412a = tab;
        this.f127413b = i16;
        com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimension(R.dimen.f36518cz);
        com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimension(R.dimen.f36511cs);
        this.f127422k = new qi(oi.f127298d);
        tab.f219935a = this;
        if (z16) {
            fG = 15.0f * js4.e.g();
            f16 = 400;
        } else {
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            Object systemService = context.getSystemService("window");
            kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            DisplayMetrics displayMetrics = new DisplayMetrics();
            Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
            if (defaultDisplay != null) {
                defaultDisplay.getMetrics(displayMetrics);
            }
            float f17 = displayMetrics.density;
            f16 = context.getResources().getDisplayMetrics().density;
            fG = 15.0f * f17;
        }
        float f18 = fG / f16;
        int color = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.f36093ug);
        h12.f fVar = h12.f.f257991a;
        if (i16 == 1) {
            tab.d(R.layout.akc);
            View view = tab.f219940f;
            TextView textView = view != null ? (TextView) view.findViewById(R.id.nuw) : null;
            this.f127415d = textView;
            View view2 = tab.f219940f;
            if (view2 != null && (viewFindViewById2 = view2.findViewById(R.id.nvk)) != null) {
                h12.f.n(fVar, viewFindViewById2, true, false, false, 4, null);
            }
            if (textView != null) {
                textView.setTextSize(1, f18);
            }
            View view3 = tab.f219940f;
            WeImageView weImageView = view3 != null ? (WeImageView) view3.findViewById(R.id.nuz) : null;
            this.f127416e = weImageView;
            if (weImageView != null) {
                h12.f.n(fVar, weImageView, true, false, false, 4, null);
            }
            View view4 = tab.f219940f;
            this.f127417f = view4 != null ? (ImageView) view4.findViewById(R.id.f43392nv0) : null;
            View view5 = tab.f219940f;
            this.f127418g = view5 != null ? (ImageView) view5.findViewById(R.id.f40091ah1) : null;
            if (weImageView != null) {
                weImageView.setImageResource(R.raw.icons_filled_little_like);
            }
        } else if (i16 == 3 || i16 == 4 || i16 == 35) {
            tab.d(R.layout.akb);
            View view6 = tab.f219940f;
            if (view6 != null && (viewFindViewById = view6.findViewById(R.id.nvk)) != null) {
                h12.f.n(fVar, viewFindViewById, true, false, false, 4, null);
            }
            View view7 = tab.f219940f;
            TextView textView2 = view7 != null ? (TextView) view7.findViewById(R.id.nuw) : null;
            this.f127415d = textView2;
            if (textView2 != null) {
                textView2.setTextSize(1, f18);
            }
            View view8 = tab.f219940f;
            this.f127417f = view8 != null ? (ImageView) view8.findViewById(R.id.nut) : null;
            View view9 = tab.f219940f;
            this.f127418g = view9 != null ? (ImageView) view9.findViewById(R.id.f40090ah0) : null;
            View view10 = tab.f219940f;
            ViewGroup viewGroup = view10 != null ? (ViewGroup) view10.findViewById(R.id.nuy) : null;
            this.f127419h = viewGroup;
            if (viewGroup != null && (imageView = (ImageView) viewGroup.findViewById(R.id.nux)) != null) {
                Context context2 = viewGroup.getContext();
                lq.v.a(imageView, R.raw.finder_icon_live_onlive, (context2 == null || (resources = context2.getResources()) == null) ? 0 : resources.getColor(R.color.aaw));
            }
            View view11 = tab.f219940f;
            TextView textView3 = view11 != null ? (TextView) view11.findViewById(R.id.f43393nv1) : null;
            this.f127420i = textView3;
            if (textView3 != null) {
                textView3.setTextSize(1, 9.0f);
            }
            View view12 = tab.f219940f;
            this.f127421j = view12 != null ? (FinderLoadBar) view12.findViewById(R.id.s7q) : null;
        } else {
            tab.d(R.layout.aka);
        }
        b(color, false);
    }

    public final void a(boolean z16) {
        TextView textView = this.f127415d;
        if (textView != null) {
            if (z16) {
                com.tencent.mm.ui.oj.o0(textView.getPaint(), 0.8f);
            } else {
                textView.getPaint().setFakeBoldText(false);
                textView.getPaint().setStrokeWidth(0.0f);
            }
        }
    }

    public final void b(int i16, boolean z16) {
        TabLayout tabLayout;
        TextView textView = this.f127415d;
        if (textView != null) {
            textView.setTextColor(i16);
        }
        WeImageView weImageView = this.f127416e;
        if (weImageView != null) {
            weImageView.setIconColor(i16);
        }
        if (z16 || (tabLayout = this.f127412a.f219941g) == null) {
            return;
        }
        tabLayout.setSelectedTabIndicatorColor(i16);
    }

    public final void c(int i16) {
        TextView textView = this.f127415d;
        int i17 = this.f127413b;
        if (i17 == 4 && !j42.e.a()) {
            if (textView == null) {
                return;
            }
            textView.setText(com.tencent.mm.sdk.platformtools.a3.f181960a.getString(i16));
        } else {
            if (textView == null) {
                return;
            }
            com.tencent.mm.plugin.finder.storage.a20 a20Var = com.tencent.mm.plugin.finder.storage.a20.f118939a;
            View view = this.f127412a.f219940f;
            kotlin.jvm.internal.o.d(view);
            String string = view.getContext().getResources().getString(i16);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            textView.setText(a20Var.c1(i17, string));
        }
    }
}
