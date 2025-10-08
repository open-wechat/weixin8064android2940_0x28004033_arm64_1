package com.tencent.mm.plugin.appbrand.page;

import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.widget.actionbar.AppBrandOptionButton;
import com.tencent.mm.protocal.protobuf.AppCommentModule;
import com.tencent.mm.ui.oj;
import java.util.LinkedList;
import wq4.oq3;
import wq4.x66;

/* loaded from: classes8.dex */
public class o0 implements l1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n1 f81833a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.k6 f81834b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f81835c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f81836d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppBrandMenuHeader f81837e;

    public o0(AppBrandMenuHeader appBrandMenuHeader, n1 n1Var, com.tencent.mm.plugin.appbrand.k6 k6Var, String str, TextView textView) {
        this.f81837e = appBrandMenuHeader;
        this.f81833a = n1Var;
        this.f81834b = k6Var;
        this.f81835c = str;
        this.f81836d = textView;
    }

    public void a(String str) {
        wt0.o0 o0Var = AppBrandMenuHeader.G;
        AppBrandMenuHeader appBrandMenuHeader = this.f81837e;
        appBrandMenuHeader.getClass();
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            appBrandMenuHeader.f81305s.setVisibility(8);
        } else {
            appBrandMenuHeader.f81305s.setText(str);
            appBrandMenuHeader.f81305s.setVisibility(0);
        }
    }

    public void b(final AppCommentModule appCommentModule, boolean z16, boolean z17) throws Resources.NotFoundException {
        x66 x66Var;
        LinkedList linkedList;
        final AppBrandMenuHeader appBrandMenuHeader = this.f81837e;
        String str = this.f81833a.f81801a.f70470m;
        com.tencent.mm.plugin.appbrand.k6 k6Var = this.f81834b;
        appBrandMenuHeader.f81306t.setVisibility(0);
        ((LinearLayout.LayoutParams) appBrandMenuHeader.f81296g.getLayoutParams()).bottomMargin = 0;
        LinearLayout linearLayout = appBrandMenuHeader.f81306t;
        if (z16) {
            AppBrandOptionButton appBrandOptionButtonD = k6Var.f70493y.d();
            boolean z18 = appBrandOptionButtonD.f85782g;
            appBrandOptionButtonD.f85782g = false;
            if (z18) {
                int color = com.tencent.mm.sdk.platformtools.a3.f181964e.getColor(R.color.f35497pd);
                ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), 0, Integer.valueOf(color));
                valueAnimatorOfObject.setDuration(300L);
                valueAnimatorOfObject.addUpdateListener(new b0(appBrandMenuHeader, linearLayout));
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 1);
                valueAnimatorOfInt.setDuration(1000L);
                ValueAnimator valueAnimatorOfObject2 = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(color), 0);
                valueAnimatorOfObject2.setDuration(300L);
                valueAnimatorOfObject2.addUpdateListener(new c0(appBrandMenuHeader, linearLayout));
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playSequentially(valueAnimatorOfObject, valueAnimatorOfInt, valueAnimatorOfObject2);
                animatorSet.start();
            }
        }
        if (TextUtils.isEmpty(appCommentModule.name_text)) {
            wt0.d0.f417016a.m(new s0(appBrandMenuHeader), oj.C() ? appCommentModule.name_img_url_black : appCommentModule.name_img_url, null);
        } else {
            appBrandMenuHeader.f81297h.setText(appCommentModule.name_text);
            appBrandMenuHeader.a(true);
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(appCommentModule.score_str)) {
            appBrandMenuHeader.a(true);
            appBrandMenuHeader.f81297h.setText(appCommentModule.no_score_text);
            if (!com.tencent.mm.sdk.platformtools.x8.K0(appCommentModule.more_appid) && com.tencent.mm.sdk.platformtools.x8.K0(appCommentModule.recommend) && com.tencent.mm.sdk.platformtools.x8.K0(appCommentModule.more_text)) {
                appBrandMenuHeader.f81303q.setVisibility(0);
                appBrandMenuHeader.f81297h.setTextColor(com.tencent.mm.sdk.platformtools.a3.f181960a.getColor(R.color.f35705jj));
            }
        } else {
            appBrandMenuHeader.f81299m.setVisibility(0);
            appBrandMenuHeader.f81299m.setText(String.format("%.1f", Float.valueOf(appCommentModule.score_num / 100.0f)));
            if (com.tencent.mm.sdk.platformtools.k2.j()) {
                appBrandMenuHeader.f81300n.setVisibility(0);
            } else {
                appBrandMenuHeader.f81300n.setVisibility(8);
            }
        }
        wq4.d9 d9Var = appCommentModule.recommend_list;
        di5.a aVar = new di5.a() { // from class: com.tencent.mm.plugin.appbrand.page.AppBrandMenuHeader$$b
            @Override // di5.a
            public final Object invoke() {
                wt0.o0 o0Var = AppBrandMenuHeader.G;
                AppBrandMenuHeader appBrandMenuHeader2 = appBrandMenuHeader;
                appBrandMenuHeader2.getClass();
                AppCommentModule appCommentModule2 = appCommentModule;
                appBrandMenuHeader2.b(appCommentModule2.more_appid, appCommentModule2.more_path, appCommentModule2.more_query);
                return null;
            }
        };
        if (appBrandMenuHeader.c(d9Var) || d9Var == null || (x66Var = d9Var.f397230e) == null || (linkedList = x66Var.f414060d) == null || linkedList.size() == 0) {
            appBrandMenuHeader.B.setVisibility(8);
        } else {
            appBrandMenuHeader.B.setVisibility(0);
            appBrandMenuHeader.B.setAdapter(new g0(appBrandMenuHeader, d9Var, aVar, str));
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(appBrandMenuHeader.f81294e.getContext());
            linearLayoutManager.Q(0);
            appBrandMenuHeader.B.setLayoutManager(linearLayoutManager);
            appBrandMenuHeader.B.setNestedScrollingEnabled(false);
            appBrandMenuHeader.B.setOverScrollMode(2);
            com.tencent.mm.plugin.appbrand.report.s0.k(str, 1, 4, 1);
        }
        wq4.d9 d9Var2 = appCommentModule.recommend_list;
        if (appBrandMenuHeader.c(d9Var2)) {
            appBrandMenuHeader.D.setVisibility(0);
            appBrandMenuHeader.D.setAdapter(new e0(appBrandMenuHeader, d9Var2, str));
            LinearLayoutManager linearLayoutManager2 = new LinearLayoutManager(appBrandMenuHeader.f81294e.getContext());
            linearLayoutManager2.Q(1);
            appBrandMenuHeader.D.setLayoutManager(linearLayoutManager2);
            appBrandMenuHeader.D.setNestedScrollingEnabled(false);
            appBrandMenuHeader.D.setOverScrollMode(2);
            com.tencent.mm.plugin.appbrand.report.s0.l(str, 1, 6, 1, "" + d9Var2.f397232g.f394541d.size());
        } else {
            appBrandMenuHeader.D.setVisibility(8);
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(appCommentModule.recommend) || appBrandMenuHeader.c(appCommentModule.recommend_list)) {
            appBrandMenuHeader.f81308v.setVisibility(8);
        } else {
            appBrandMenuHeader.f81308v.setVisibility(0);
            appBrandMenuHeader.f81304r.setVisibility(0);
            String str2 = appCommentModule.recommend;
            String string = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.mjr);
            String str3 = str2 != null ? str2 : "";
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) string);
            spannableStringBuilder.append((CharSequence) " ");
            spannableStringBuilder.append((CharSequence) str3);
            appBrandMenuHeader.f81304r.setText(spannableStringBuilder);
            com.tencent.mm.plugin.appbrand.report.s0.k(str, 1, 2, 1);
        }
        String string2 = appCommentModule.more_text;
        String str4 = appCommentModule.more_appid;
        String str5 = appCommentModule.more_path;
        String str6 = appCommentModule.more_query;
        if (com.tencent.mm.sdk.platformtools.x8.K0(string2)) {
            string2 = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.a2d);
        }
        appBrandMenuHeader.f81301o.setText(string2);
        appBrandMenuHeader.f81301o.setOnClickListener(new h0(appBrandMenuHeader, str4, str5, str6, str));
        appBrandMenuHeader.f81302p.setVisibility(com.tencent.mm.sdk.platformtools.x8.K0(appCommentModule.low_score_text) ? 8 : 0);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(appCommentModule.low_score_text)) {
            appBrandMenuHeader.f81302p.setText(appCommentModule.low_score_text);
        }
        t0 t0Var = new t0(appBrandMenuHeader, appCommentModule, str);
        appBrandMenuHeader.f81307u.setOnClickListener(t0Var);
        appBrandMenuHeader.f81308v.setOnClickListener(t0Var);
        oq3 oq3Var = appCommentModule.invite_info;
        if (oq3Var != null) {
            appBrandMenuHeader.f81309w.setVisibility(0);
            com.tencent.mm.plugin.appbrand.report.s0.k(str, 1, 3, 1);
            if (com.tencent.mm.sdk.platformtools.x8.K0(oq3Var.f406738i)) {
                appBrandMenuHeader.f81310x.setVisibility(0);
                appBrandMenuHeader.f81310x.setText(oq3Var.f406733d);
                appBrandMenuHeader.f81311y.setText(oq3Var.f406734e);
            } else {
                appBrandMenuHeader.f81311y.setText(oq3Var.f406738i);
                appBrandMenuHeader.f81310x.setVisibility(8);
            }
            appBrandMenuHeader.f81311y.setOnClickListener(new a0(appBrandMenuHeader, oq3Var, str));
        } else {
            appBrandMenuHeader.f81309w.setVisibility(8);
        }
        if (z17) {
            appBrandMenuHeader.f81308v.setVisibility(8);
            appBrandMenuHeader.B.setVisibility(8);
            if (com.tencent.mm.sdk.platformtools.x8.K0(appCommentModule.more_text)) {
                appBrandMenuHeader.f81312z.setVisibility(8);
            } else {
                appBrandMenuHeader.f81312z.setVisibility(0);
                appBrandMenuHeader.f81312z.setText(appCommentModule.more_text);
            }
        }
        com.tencent.mm.plugin.appbrand.report.s0.k(this.f81833a.f81801a.f70470m, 1, 1, 1);
    }
}
