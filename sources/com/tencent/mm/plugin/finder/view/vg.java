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
import wq4.jt0;
import wq4.qw3;
import wq4.w26;

/* loaded from: classes2.dex */
public final class vg extends tw4.d5 {

    /* renamed from: c, reason: collision with root package name */
    public final Context f125179c;

    /* renamed from: d, reason: collision with root package name */
    public final long f125180d;

    /* renamed from: e, reason: collision with root package name */
    public final long f125181e;

    /* renamed from: f, reason: collision with root package name */
    public final jt0 f125182f;

    /* renamed from: g, reason: collision with root package name */
    public final di5.l f125183g;

    /* renamed from: h, reason: collision with root package name */
    public final TextView f125184h;

    /* renamed from: i, reason: collision with root package name */
    public final TextView f125185i;

    /* renamed from: j, reason: collision with root package name */
    public final TextView f125186j;

    /* renamed from: k, reason: collision with root package name */
    public final List f125187k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f125188l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vg(Context context, long j16, long j17, int i16, jt0 promotionInfo, di5.l lVar) throws Resources.NotFoundException {
        FinderJumpInfo finderJumpInfo;
        Object next;
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(promotionInfo, "promotionInfo");
        this.f125179c = context;
        this.f125180d = j16;
        this.f125181e = j17;
        this.f125182f = promotionInfo;
        this.f125183g = lVar;
        this.f125187k = new ArrayList();
        setContentView(LayoutInflater.from(context).inflate(R.layout.f44875ae0, (ViewGroup) null));
        setClippingEnabled(false);
        setOutsideTouchable(true);
        if (context instanceof MMActivity) {
            ((MMActivity) context).getLifecycle().a(new androidx.lifecycle.x() { // from class: com.tencent.mm.plugin.finder.view.FinderPromotionFeedbackWindow$1
                @androidx.lifecycle.l0(androidx.lifecycle.m.ON_DESTROY)
                public final void onDestroy() {
                    vg vgVar = this.f123624d;
                    vgVar.dismiss();
                    ((MMActivity) vgVar.f125179c).getLifecycle().c(this);
                }
            });
        }
        View viewFindViewById = getContentView().findViewById(R.id.e0w);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById;
        this.f125184h = textView;
        View viewFindViewById2 = getContentView().findViewById(R.id.e0x);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById2;
        this.f125185i = textView2;
        View viewFindViewById3 = getContentView().findViewById(R.id.e0y);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        TextView textView3 = (TextView) viewFindViewById3;
        this.f125186j = textView3;
        textView.setVisibility(0);
        textView2.setVisibility(0);
        textView3.setVisibility(8);
        textView.setText(context.getResources().getString(R.string.cp6));
        textView2.setText(context.getResources().getString(R.string.f47231cp4));
        FlowLayout flowLayout = (FlowLayout) getContentView().findViewById(R.id.lko);
        View viewFindViewById4 = getContentView().findViewById(R.id.gdv);
        View viewFindViewById5 = getContentView().findViewById(R.id.gdw);
        ((TextView) getContentView().findViewById(R.id.e0j)).setVisibility(8);
        String string = promotionInfo.getString(3);
        if (!(string == null || string.length() == 0) && (finderJumpInfo = (FinderJumpInfo) promotionInfo.getCustom(2)) != null) {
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
                pg pgVar = new pg(this, finderJumpInfo);
                ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(context.getResources().getColor(R.color.f36137vo));
                spannableString.setSpan(pgVar, str.length(), spannableString.length(), 33);
                spannableString.setSpan(foregroundColorSpan, str.length(), spannableString.length(), 33);
                textView.setText(spannableString);
                textView.setMovementMethod(LinkMovementMethod.getInstance());
            }
        }
        flowLayout.removeAllViews();
        String string2 = context.getResources().getString(R.string.f47229cp2);
        kotlin.jvm.internal.o.d(string2);
        View viewA = a(string2, 1);
        flowLayout.addView(viewA);
        viewA.setOnClickListener(new rg(viewA, this));
        String string3 = context.getResources().getString(R.string.f47227cp0);
        kotlin.jvm.internal.o.d(string3);
        View viewA2 = a(string3, 0);
        flowLayout.addView(viewA2);
        viewA2.setOnClickListener(new sg(viewA2, this));
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById4, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/FinderPromotionFeedbackWindow", "initFirstPage", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById4.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/finder/view/FinderPromotionFeedbackWindow", "initFirstPage", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById5, arrayList2.toArray(), "com/tencent/mm/plugin/finder/view/FinderPromotionFeedbackWindow", "initFirstPage", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById5.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById5, "com/tencent/mm/plugin/finder/view/FinderPromotionFeedbackWindow", "initFirstPage", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        getContentView().findViewById(R.id.gdv).setOnClickListener(new og(this));
    }

    public final View a(String str, int i16) {
        Context context = this.f125179c;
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
        boolean zL0 = com.tencent.mm.sdk.platformtools.x8.L0(this.f125187k);
        Context context = this.f125179c;
        if (zL0) {
            textView.setText(context.getResources().getString(R.string.coz));
            textView.setBackground(context.getResources().getDrawable(R.drawable.f37866jr));
            textView.setTextColor(context.getResources().getColor(R.color.FG_0));
        } else {
            textView.setText(context.getResources().getString(R.string.coy));
            textView.setBackground(context.getResources().getDrawable(R.drawable.f37860jk));
            textView.setTextColor(context.getResources().getColor(R.color.f35332c));
        }
    }

    @Override // tw4.d5, android.widget.PopupWindow
    public void dismiss() {
        Window window;
        Context context = this.f125179c;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null && (window = activity.getWindow()) != null) {
            window.clearFlags(2);
        }
        super.dismiss();
    }
}
