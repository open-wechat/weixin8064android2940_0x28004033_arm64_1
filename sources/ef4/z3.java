package ef4;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.ui.mk;
import io.flutter.embedding.android.KeyboardMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class z3 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f221133a;

    /* renamed from: b, reason: collision with root package name */
    public final ge4.e f221134b;

    /* renamed from: c, reason: collision with root package name */
    public final com.tencent.mm.ui.widget.dialog.v1 f221135c;

    /* renamed from: d, reason: collision with root package name */
    public LinearLayout f221136d;

    /* renamed from: e, reason: collision with root package name */
    public View f221137e;

    /* renamed from: f, reason: collision with root package name */
    public View f221138f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f221139g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f221140h;

    /* renamed from: i, reason: collision with root package name */
    public View f221141i;

    /* renamed from: j, reason: collision with root package name */
    public View f221142j;

    /* renamed from: k, reason: collision with root package name */
    public TextView f221143k;

    /* renamed from: l, reason: collision with root package name */
    public View f221144l;

    /* renamed from: m, reason: collision with root package name */
    public CheckBox f221145m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f221146n;

    /* renamed from: o, reason: collision with root package name */
    public Button f221147o;

    /* renamed from: p, reason: collision with root package name */
    public int f221148p;

    /* renamed from: q, reason: collision with root package name */
    public Continuation f221149q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f221150r;

    public z3(Context context, ge4.e parameter) throws NoSuchMethodException, SecurityException {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(parameter, "parameter");
        this.f221133a = context;
        this.f221134b = parameter;
        com.tencent.mm.ui.widget.dialog.v1 v1Var = new com.tencent.mm.ui.widget.dialog.v1(context, 0, true, false);
        v1Var.E = new mk(context);
        this.f221135c = v1Var;
        View viewInflate = View.inflate(context, R.layout.ddp, null);
        View viewFindViewById = viewInflate.findViewById(R.id.cgr);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f221136d = (LinearLayout) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.puq);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f221137e = viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.pxf);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f221138f = viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R.id.obc);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById4;
        this.f221139g = textView;
        ff4.h.m(textView, 17);
        View viewFindViewById5 = viewInflate.findViewById(R.id.nrk);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById5;
        this.f221140h = textView2;
        ff4.h.m(textView2, 14);
        View viewFindViewById6 = viewInflate.findViewById(R.id.pzl);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f221141i = viewFindViewById6;
        View viewFindViewById7 = viewInflate.findViewById(R.id.pzm);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f221142j = viewFindViewById7;
        View viewFindViewById8 = viewInflate.findViewById(R.id.krc);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        this.f221143k = (TextView) viewFindViewById8;
        View viewFindViewById9 = viewInflate.findViewById(R.id.f39530o2);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        this.f221144l = viewFindViewById9;
        View viewFindViewById10 = viewInflate.findViewById(R.id.btf);
        kotlin.jvm.internal.o.f(viewFindViewById10, "findViewById(...)");
        this.f221145m = (CheckBox) viewFindViewById10;
        View viewFindViewById11 = viewInflate.findViewById(R.id.f39524nw);
        kotlin.jvm.internal.o.f(viewFindViewById11, "findViewById(...)");
        TextView textView3 = (TextView) viewFindViewById11;
        this.f221146n = textView3;
        ff4.h.m(textView3, 14);
        View viewFindViewById12 = viewInflate.findViewById(R.id.c_3);
        kotlin.jvm.internal.o.f(viewFindViewById12, "findViewById(...)");
        this.f221147o = (Button) viewFindViewById12;
        v1Var.k(viewInflate);
        v1Var.m(new p3(this));
        a();
        View view = this.f221137e;
        if (view == null) {
            kotlin.jvm.internal.o.o("closeButton");
            throw null;
        }
        view.setOnClickListener(new q3(this));
        View view2 = this.f221138f;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("infoButton");
            throw null;
        }
        view2.setOnClickListener(new s3(this));
        View view3 = this.f221141i;
        if (view3 == null) {
            kotlin.jvm.internal.o.o("pay_option_left_layout");
            throw null;
        }
        view3.setOnClickListener(new t3(this));
        View view4 = this.f221142j;
        if (view4 == null) {
            kotlin.jvm.internal.o.o("pay_option_right_layout");
            throw null;
        }
        view4.setOnClickListener(new u3(this));
        TextView textView4 = this.f221146n;
        if (textView4 == null) {
            kotlin.jvm.internal.o.o("agreement");
            throw null;
        }
        textView4.setOnClickListener(new v3(this));
        Button button = this.f221147o;
        if (button == null) {
            kotlin.jvm.internal.o.o("confirm_button");
            throw null;
        }
        button.setOnClickListener(new w3(this));
        String str = parameter.f237827h;
        kotlin.jvm.internal.o.g(str, "<set-?>");
        af4.r.f2939b = str;
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        LinearLayout linearLayout = this.f221136d;
        if (linearLayout == null) {
            kotlin.jvm.internal.o.o("contentView");
            throw null;
        }
        kq1.a aVar = (kq1.a) vVar;
        aVar.pe(linearLayout, "tyt_vip_pay_panel");
        LinearLayout linearLayout2 = this.f221136d;
        if (linearLayout2 == null) {
            kotlin.jvm.internal.o.o("contentView");
            throw null;
        }
        aVar.lb(linearLayout2);
        LinearLayout linearLayout3 = this.f221136d;
        if (linearLayout3 == null) {
            kotlin.jvm.internal.o.o("contentView");
            throw null;
        }
        aVar.Xd(linearLayout3, ph5.b1.d(new oh5.l("buy_vip_session", af4.r.f2939b)));
        LinearLayout linearLayout4 = this.f221136d;
        if (linearLayout4 == null) {
            kotlin.jvm.internal.o.o("contentView");
            throw null;
        }
        aVar.ae(linearLayout4, 32, 25955);
        lq1.v vVar2 = (lq1.v) bv4.n0.c(lq1.v.class);
        Button button2 = this.f221147o;
        if (button2 == null) {
            kotlin.jvm.internal.o.o("confirm_button");
            throw null;
        }
        kq1.a aVar2 = (kq1.a) vVar2;
        aVar2.pe(button2, "tyt_vip_pay_panel_open");
        Button button3 = this.f221147o;
        if (button3 == null) {
            kotlin.jvm.internal.o.o("confirm_button");
            throw null;
        }
        aVar2.Xd(button3, ph5.b1.d(new oh5.l("buy_vip_session", af4.r.f2939b)));
        Button button4 = this.f221147o;
        if (button4 == null) {
            kotlin.jvm.internal.o.o("confirm_button");
            throw null;
        }
        aVar2.da(button4, new x3(this));
        Button button5 = this.f221147o;
        if (button5 != null) {
            aVar2.ae(button5, 8, 25955);
        } else {
            kotlin.jvm.internal.o.o("confirm_button");
            throw null;
        }
    }

    public final void a() {
        ge4.e eVar = this.f221134b;
        View view = eVar.f237826g;
        Context context = this.f221133a;
        boolean z16 = true;
        if (view != null && view.getParent() == null) {
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(view.getLayoutParams().width, view.getLayoutParams().height);
            layoutParams.bottomMargin = is4.a.b(context, 8);
            layoutParams.topMargin = is4.a.b(context, 8);
            layoutParams.gravity = 1;
            view.setLayoutParams(layoutParams);
            LinearLayout linearLayout = this.f221136d;
            if (linearLayout == null) {
                kotlin.jvm.internal.o.o("contentView");
                throw null;
            }
            TextView textView = this.f221139g;
            if (textView == null) {
                kotlin.jvm.internal.o.o(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
                throw null;
            }
            int iIndexOfChild = linearLayout.indexOfChild(textView);
            if (iIndexOfChild != -1) {
                LinearLayout linearLayout2 = this.f221136d;
                if (linearLayout2 == null) {
                    kotlin.jvm.internal.o.o("contentView");
                    throw null;
                }
                linearLayout2.addView(view, iIndexOfChild);
            }
        }
        TextView textView2 = this.f221139g;
        if (textView2 == null) {
            kotlin.jvm.internal.o.o(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
            throw null;
        }
        textView2.setText(eVar.f237821b);
        String str = eVar.f237822c;
        if (str == null || wk5.n0.K(str)) {
            TextView textView3 = this.f221140h;
            if (textView3 == null) {
                kotlin.jvm.internal.o.o("subtitle");
                throw null;
            }
            textView3.setVisibility(8);
            TextView textView4 = this.f221139g;
            if (textView4 == null) {
                kotlin.jvm.internal.o.o(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
                throw null;
            }
            ViewGroup.LayoutParams layoutParams2 = textView4.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams2, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            ((LinearLayout.LayoutParams) layoutParams2).bottomMargin = is4.a.b(context, 16);
        } else {
            TextView textView5 = this.f221140h;
            if (textView5 == null) {
                kotlin.jvm.internal.o.o("subtitle");
                throw null;
            }
            textView5.setVisibility(0);
            TextView textView6 = this.f221140h;
            if (textView6 == null) {
                kotlin.jvm.internal.o.o("subtitle");
                throw null;
            }
            textView6.setText(str);
        }
        List list = eVar.f237823d;
        ge4.h hVar = (ge4.h) list.get(0);
        View view2 = this.f221141i;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("pay_option_left_layout");
            throw null;
        }
        b(hVar, view2);
        boolean z17 = this.f221148p == 0;
        View view3 = this.f221141i;
        if (view3 == null) {
            kotlin.jvm.internal.o.o("pay_option_left_layout");
            throw null;
        }
        c(z17, view3);
        ge4.h hVar2 = (ge4.h) list.get(1);
        View view4 = this.f221142j;
        if (view4 == null) {
            kotlin.jvm.internal.o.o("pay_option_right_layout");
            throw null;
        }
        b(hVar2, view4);
        boolean z18 = 1 == this.f221148p;
        View view5 = this.f221142j;
        if (view5 == null) {
            kotlin.jvm.internal.o.o("pay_option_right_layout");
            throw null;
        }
        c(z18, view5);
        TextView textView7 = this.f221143k;
        if (textView7 == null) {
            kotlin.jvm.internal.o.o("pay_tips");
            throw null;
        }
        textView7.setText(((ge4.h) eVar.f237823d.get(this.f221148p)).f237840g);
        TextView textView8 = this.f221146n;
        if (textView8 == null) {
            kotlin.jvm.internal.o.o("agreement");
            throw null;
        }
        ff4.h.b(textView8, eVar.f237824e);
        if (this.f221148p != 0) {
            hVar = hVar2;
        }
        String str2 = hVar.f237841h;
        if (str2 != null && !wk5.n0.K(str2)) {
            z16 = false;
        }
        if (z16) {
            return;
        }
        Button button = this.f221147o;
        if (button != null) {
            button.setText(hVar.f237841h);
        } else {
            kotlin.jvm.internal.o.o("confirm_button");
            throw null;
        }
    }

    public final void b(ge4.h priceTier, View layout) {
        kotlin.jvm.internal.o.g(priceTier, "priceTier");
        kotlin.jvm.internal.o.g(layout, "layout");
        View viewFindViewById = layout.findViewById(R.id.pzp);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById;
        View viewFindViewById2 = layout.findViewById(R.id.q0w);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById2;
        ff4.h.m(textView, 14);
        ff4.h.m(textView2, 32);
        textView.setText(priceTier.f237834a);
        textView2.setText(Long.toString(priceTier.f237835b & KeyboardMap.kValueMask, 10));
        View viewFindViewById3 = layout.findViewById(R.id.pzi);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        View viewFindViewById4 = layout.findViewById(R.id.pzn);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        TextView textView3 = (TextView) viewFindViewById4;
        if (priceTier.f237838e) {
            textView3.setVisibility(0);
            textView3.post(new y3(textView3));
            View viewFindViewById5 = viewFindViewById3.findViewById(R.id.kme);
            kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
            TextView textView4 = (TextView) viewFindViewById5;
            ff4.h.m(textView4, 16);
            textView4.setText(Long.toString(priceTier.f237839f & KeyboardMap.kValueMask, 10));
        } else {
            textView3.setVisibility(8);
        }
        if (Integer.compare(priceTier.f237839f ^ Integer.MIN_VALUE, Integer.MIN_VALUE) <= 0) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById3, arrayList.toArray(), "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinSubscribePanel", "setPriceData", "(Lcom/tencent/mm/plugin/wallet/api/WCCoinSubscribePriceTier;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById3.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinSubscribePanel", "setPriceData", "(Lcom/tencent/mm/plugin/wallet/api/WCCoinSubscribePriceTier;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById3, arrayList2.toArray(), "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinSubscribePanel", "setPriceData", "(Lcom/tencent/mm/plugin/wallet/api/WCCoinSubscribePriceTier;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById3.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinSubscribePanel", "setPriceData", "(Lcom/tencent/mm/plugin/wallet/api/WCCoinSubscribePriceTier;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewFindViewById6 = viewFindViewById3.findViewById(R.id.kme);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        TextView textView5 = (TextView) viewFindViewById6;
        ff4.h.m(textView5, 16);
        textView5.setText(Long.toString(priceTier.f237839f & KeyboardMap.kValueMask, 10));
    }

    public final void c(boolean z16, View view) {
        View viewFindViewById = view.findViewById(R.id.pzp);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.q0w);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById2;
        Context context = this.f221133a;
        if (!z16) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(context.getResources().getDimensionPixelSize(R.dimen.f36550dv));
            gradientDrawable.setStroke(context.getResources().getDimensionPixelSize(R.dimen.f36457bh), context.getColor(R.color.aci));
            view.setBackground(gradientDrawable);
            textView.setTextColor(context.getColor(R.color.t_));
            textView2.setTextColor(context.getColor(R.color.t_));
            return;
        }
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(0);
        gradientDrawable2.setCornerRadius(context.getResources().getDimensionPixelSize(R.dimen.f36550dv));
        gradientDrawable2.setStroke(context.getResources().getDimensionPixelSize(R.dimen.f36457bh), context.getColor(R.color.f35342m));
        gradientDrawable2.setColor(context.getColor(R.color.ach));
        view.setBackground(gradientDrawable2);
        textView.setTextColor(context.getColor(R.color.FG_0));
        textView2.setTextColor(context.getColor(R.color.FG_0));
    }
}
