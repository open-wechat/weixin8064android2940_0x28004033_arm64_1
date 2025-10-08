package com.tencent.mm.plugin.finder.view;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.base.FlowLayout;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.et0;
import wq4.qw3;
import wq4.w26;

/* loaded from: classes3.dex */
public final class z1 extends tw4.d5 {

    /* renamed from: c, reason: collision with root package name */
    public final Context f125400c;

    /* renamed from: d, reason: collision with root package name */
    public final long f125401d;

    /* renamed from: e, reason: collision with root package name */
    public final long f125402e;

    /* renamed from: f, reason: collision with root package name */
    public final int f125403f;

    /* renamed from: g, reason: collision with root package name */
    public final et0 f125404g;

    /* renamed from: h, reason: collision with root package name */
    public final di5.l f125405h;

    /* renamed from: i, reason: collision with root package name */
    public int f125406i;

    /* renamed from: j, reason: collision with root package name */
    public final TextView f125407j;

    /* renamed from: k, reason: collision with root package name */
    public final TextView f125408k;

    /* renamed from: l, reason: collision with root package name */
    public final TextView f125409l;

    /* renamed from: m, reason: collision with root package name */
    public final List f125410m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f125411n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(Context context, long j16, long j17, int i16, et0 advertisementInfo, di5.l lVar) throws Resources.NotFoundException {
        FinderJumpInfo finderJumpInfo;
        Object next;
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(advertisementInfo, "advertisementInfo");
        this.f125400c = context;
        this.f125401d = j16;
        this.f125402e = j17;
        this.f125403f = i16;
        this.f125404g = advertisementInfo;
        this.f125405h = lVar;
        this.f125406i = 3;
        this.f125410m = new ArrayList();
        setContentView(LayoutInflater.from(context).inflate(R.layout.f44875ae0, (ViewGroup) null));
        String string = advertisementInfo.getString(3);
        string = string == null ? "" : string;
        View contentView = getContentView();
        kotlin.jvm.internal.o.f(contentView, "getContentView(...)");
        lq1.a.h(contentView, "ad_comment_feedback");
        View contentView2 = getContentView();
        kotlin.jvm.internal.o.f(contentView2, "getContentView(...)");
        lq1.a.a(contentView2, new r1(this, string));
        View contentView3 = getContentView();
        kotlin.jvm.internal.o.f(contentView3, "getContentView(...)");
        lq1.a.k(contentView3, 160, 25496);
        setClippingEnabled(false);
        setOutsideTouchable(true);
        if (context instanceof MMActivity) {
            ((MMActivity) context).getLifecycle().a(new androidx.lifecycle.x() { // from class: com.tencent.mm.plugin.finder.view.FinderAdFeedbackWindow$2
                @androidx.lifecycle.l0(androidx.lifecycle.m.ON_DESTROY)
                public final void onDestroy() {
                    z1 z1Var = this.f123082d;
                    z1Var.dismiss();
                    ((MMActivity) z1Var.f125400c).getLifecycle().c(this);
                }
            });
        }
        View viewFindViewById = getContentView().findViewById(R.id.e0w);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById;
        this.f125407j = textView;
        View viewFindViewById2 = getContentView().findViewById(R.id.e0x);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById2;
        this.f125408k = textView2;
        View viewFindViewById3 = getContentView().findViewById(R.id.e0y);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        TextView textView3 = (TextView) viewFindViewById3;
        this.f125409l = textView3;
        textView.setVisibility(0);
        textView2.setVisibility(0);
        textView3.setVisibility(8);
        textView.setText(context.getResources().getString(R.string.cp6));
        textView2.setText(context.getResources().getString(R.string.f47231cp4));
        FlowLayout flowLayout = (FlowLayout) getContentView().findViewById(R.id.lko);
        View viewFindViewById4 = getContentView().findViewById(R.id.gdv);
        View viewFindViewById5 = getContentView().findViewById(R.id.gdw);
        ((TextView) getContentView().findViewById(R.id.e0j)).setVisibility(8);
        String string2 = advertisementInfo.getString(8);
        if (!(string2 == null || string2.length() == 0) && (finderJumpInfo = (FinderJumpInfo) advertisementInfo.getCustom(9)) != null) {
            LinkedList<w26> style = finderJumpInfo.getStyle();
            kotlin.jvm.internal.o.f(style, "getStyle(...)");
            Iterator<T> it = style.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                qw3 qw3Var = (qw3) ((w26) next).getCustom(5);
                if ((qw3Var != null ? qw3Var.getString(1) : null) != null) {
                    break;
                }
            }
            w26 w26Var = (w26) next;
            if (w26Var != null) {
                CharSequence text = textView.getText();
                kotlin.jvm.internal.o.e(text, "null cannot be cast to non-null type kotlin.String");
                String str = (String) text;
                StringBuilder sb6 = new StringBuilder();
                sb6.append(str);
                qw3 qw3Var2 = (qw3) w26Var.getCustom(5);
                sb6.append(qw3Var2 != null ? qw3Var2.getString(1) : null);
                SpannableString spannableString = new SpannableString(sb6.toString());
                t1 t1Var = new t1(this, finderJumpInfo);
                ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(context.getResources().getColor(R.color.f36137vo));
                spannableString.setSpan(t1Var, str.length(), spannableString.length(), 33);
                spannableString.setSpan(foregroundColorSpan, str.length(), spannableString.length(), 33);
                textView.setText(spannableString);
                textView.setMovementMethod(LinkMovementMethod.getInstance());
            }
        }
        flowLayout.removeAllViews();
        String string3 = context.getResources().getString(R.string.f47229cp2);
        kotlin.jvm.internal.o.d(string3);
        View viewA = a(string3, 1);
        flowLayout.addView(viewA);
        viewA.setOnClickListener(new v1(viewA, this));
        String string4 = context.getResources().getString(R.string.f47227cp0);
        kotlin.jvm.internal.o.d(string4);
        View viewA2 = a(string4, 0);
        flowLayout.addView(viewA2);
        viewA2.setOnClickListener(new w1(viewA2, this));
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById4, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/FinderAdFeedbackWindow", "initFirstPage", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById4.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/finder/view/FinderAdFeedbackWindow", "initFirstPage", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById5, arrayList2.toArray(), "com/tencent/mm/plugin/finder/view/FinderAdFeedbackWindow", "initFirstPage", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById5.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById5, "com/tencent/mm/plugin/finder/view/FinderAdFeedbackWindow", "initFirstPage", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        getContentView().findViewById(R.id.gdv).setOnClickListener(new s1(this));
    }

    public final View a(String str, int i16) {
        Context context = this.f125400c;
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
        boolean zL0 = com.tencent.mm.sdk.platformtools.x8.L0(this.f125410m);
        Context context = this.f125400c;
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
        Context context = this.f125400c;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null && (window = activity.getWindow()) != null) {
            window.clearFlags(2);
        }
        super.dismiss();
        if (this.f125406i == 0) {
            this.f125406i = 3;
        }
    }
}
