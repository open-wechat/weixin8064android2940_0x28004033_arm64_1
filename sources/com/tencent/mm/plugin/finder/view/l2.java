package com.tencent.mm.plugin.finder.view;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.base.FlowLayout;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes3.dex */
public final class l2 extends tw4.d5 {

    /* renamed from: c, reason: collision with root package name */
    public final Context f124536c;

    /* renamed from: d, reason: collision with root package name */
    public final long f124537d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f124538e;

    /* renamed from: f, reason: collision with root package name */
    public final int f124539f;

    /* renamed from: g, reason: collision with root package name */
    public final String f124540g;

    /* renamed from: h, reason: collision with root package name */
    public final String f124541h;

    /* renamed from: i, reason: collision with root package name */
    public final wq4.d3 f124542i;

    /* renamed from: j, reason: collision with root package name */
    public int f124543j;

    /* renamed from: k, reason: collision with root package name */
    public final TextView f124544k;

    /* renamed from: l, reason: collision with root package name */
    public final TextView f124545l;

    /* renamed from: m, reason: collision with root package name */
    public final TextView f124546m;

    /* renamed from: n, reason: collision with root package name */
    public final List f124547n;

    /* renamed from: o, reason: collision with root package name */
    public di5.a f124548o;

    /* renamed from: p, reason: collision with root package name */
    public di5.a f124549p;

    /* renamed from: q, reason: collision with root package name */
    public int f124550q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f124551r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(Context context, long j16, LinkedList dislikeReasonList, int i16, String reportExtraData, String bypassData, wq4.d3 businessType) throws Resources.NotFoundException {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(dislikeReasonList, "dislikeReasonList");
        kotlin.jvm.internal.o.g(reportExtraData, "reportExtraData");
        kotlin.jvm.internal.o.g(bypassData, "bypassData");
        kotlin.jvm.internal.o.g(businessType, "businessType");
        this.f124536c = context;
        this.f124537d = j16;
        this.f124538e = dislikeReasonList;
        this.f124539f = i16;
        this.f124540g = reportExtraData;
        this.f124541h = bypassData;
        this.f124542i = businessType;
        this.f124543j = 3;
        this.f124547n = new ArrayList();
        setContentView(LayoutInflater.from(context).inflate(R.layout.f44875ae0, (ViewGroup) null));
        setClippingEnabled(false);
        setOutsideTouchable(true);
        if (context instanceof MMActivity) {
            ((MMActivity) context).getLifecycle().a(new androidx.lifecycle.x() { // from class: com.tencent.mm.plugin.finder.view.FinderBaseAdFeedbackWindow$1
                @androidx.lifecycle.l0(androidx.lifecycle.m.ON_DESTROY)
                public final void onDestroy() {
                    l2 l2Var = this.f123086d;
                    l2Var.dismiss();
                    ((MMActivity) l2Var.f124536c).getLifecycle().c(this);
                }
            });
        }
        View viewFindViewById = getContentView().findViewById(R.id.e0w);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById;
        this.f124544k = textView;
        View viewFindViewById2 = getContentView().findViewById(R.id.e0x);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById2;
        this.f124545l = textView2;
        View viewFindViewById3 = getContentView().findViewById(R.id.e0y);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        TextView textView3 = (TextView) viewFindViewById3;
        this.f124546m = textView3;
        textView.setVisibility(0);
        textView2.setVisibility(0);
        textView3.setVisibility(8);
        textView.setText(context.getResources().getString(R.string.cp6));
        textView2.setText(context.getResources().getString(R.string.f47231cp4));
        FlowLayout flowLayout = (FlowLayout) getContentView().findViewById(R.id.lko);
        View viewFindViewById4 = getContentView().findViewById(R.id.gdv);
        View viewFindViewById5 = getContentView().findViewById(R.id.gdw);
        ((TextView) getContentView().findViewById(R.id.e0j)).setVisibility(8);
        flowLayout.removeAllViews();
        String string = context.getResources().getString(R.string.f47229cp2);
        kotlin.jvm.internal.o.d(string);
        View viewA = a(string, 1);
        flowLayout.addView(viewA);
        viewA.setOnClickListener(new h2(viewA, this));
        String string2 = context.getResources().getString(R.string.f47227cp0);
        kotlin.jvm.internal.o.d(string2);
        View viewA2 = a(string2, 0);
        flowLayout.addView(viewA2);
        viewA2.setOnClickListener(new i2(viewA2, this));
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById4, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/FinderBaseAdFeedbackWindow", "initFirstPage", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById4.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/finder/view/FinderBaseAdFeedbackWindow", "initFirstPage", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById5, arrayList2.toArray(), "com/tencent/mm/plugin/finder/view/FinderBaseAdFeedbackWindow", "initFirstPage", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById5.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById5, "com/tencent/mm/plugin/finder/view/FinderBaseAdFeedbackWindow", "initFirstPage", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        getContentView().findViewById(R.id.gdv).setOnClickListener(new f2(this));
    }

    public final View a(String str, int i16) {
        Context context = this.f124536c;
        View viewInflate = com.tencent.mm.ui.ad.b(context).inflate(R.layout.ady, (ViewGroup) null, false);
        TextView textView = (TextView) viewInflate.findViewById(R.id.lks);
        WeImageView weImageView = (WeImageView) viewInflate.findViewById(R.id.lkn);
        if (i16 == 0) {
            weImageView.setVisibility(0);
            weImageView.setImageDrawable(context.getResources().getDrawable(R.raw.finder_ad_feedback_no_interesting));
            weImageView.setIconColor(context.getResources().getColor(R.color.FG_0));
        } else if (i16 != 1) {
            weImageView.setVisibility(8);
        } else {
            weImageView.setVisibility(0);
            weImageView.setImageDrawable(context.getResources().getDrawable(R.raw.finder_ad_feedback_approve));
            weImageView.setIconColor(context.getResources().getColor(R.color.FG_0));
        }
        textView.setText(str);
        return viewInflate;
    }

    public final void b(TextView textView) {
        boolean zL0 = com.tencent.mm.sdk.platformtools.x8.L0(this.f124547n);
        Context context = this.f124536c;
        if (zL0) {
            textView.setText(context.getResources().getString(R.string.coz));
            textView.setBackground(context.getResources().getDrawable(R.drawable.f37866jr));
        } else {
            textView.setText(context.getResources().getString(R.string.coy));
            textView.setBackground(context.getResources().getDrawable(R.drawable.f37860jk));
        }
    }

    @Override // tw4.d5, android.widget.PopupWindow
    public void dismiss() {
        Window window;
        Context context = this.f124536c;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null && (window = activity.getWindow()) != null) {
            window.clearFlags(2);
        }
        super.dismiss();
        if (this.f124543j == 0) {
            this.f124543j = 3;
        }
    }
}
