package se2;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.lottery.card.FinderLiveLotteryCardGiftWidget;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import md2.j4;
import wq4.k91;
import wq4.pr1;
import wq4.tr1;
import yc2.c4;

/* loaded from: classes3.dex */
public final class v0 {
    public final Integer[] A;

    /* renamed from: a, reason: collision with root package name */
    public final i0 f355132a;

    /* renamed from: b, reason: collision with root package name */
    public final ViewGroup f355133b;

    /* renamed from: c, reason: collision with root package name */
    public final View f355134c;

    /* renamed from: d, reason: collision with root package name */
    public final View f355135d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f355136e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f355137f;

    /* renamed from: g, reason: collision with root package name */
    public ImageView f355138g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f355139h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f355140i;

    /* renamed from: j, reason: collision with root package name */
    public ImageView f355141j;

    /* renamed from: k, reason: collision with root package name */
    public ImageView f355142k;

    /* renamed from: l, reason: collision with root package name */
    public TextView f355143l;

    /* renamed from: m, reason: collision with root package name */
    public TextView f355144m;

    /* renamed from: n, reason: collision with root package name */
    public FinderLiveLotteryCardGiftWidget f355145n;

    /* renamed from: o, reason: collision with root package name */
    public View f355146o;

    /* renamed from: p, reason: collision with root package name */
    public View f355147p;

    /* renamed from: q, reason: collision with root package name */
    public ImageView f355148q;

    /* renamed from: r, reason: collision with root package name */
    public TextView f355149r;

    /* renamed from: s, reason: collision with root package name */
    public View f355150s;

    /* renamed from: t, reason: collision with root package name */
    public TextView f355151t;

    /* renamed from: u, reason: collision with root package name */
    public View f355152u;

    /* renamed from: v, reason: collision with root package name */
    public View f355153v;

    /* renamed from: w, reason: collision with root package name */
    public View f355154w;

    /* renamed from: x, reason: collision with root package name */
    public TextView f355155x;

    /* renamed from: y, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.view.u0 f355156y;

    /* renamed from: z, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.g0 f355157z;

    public v0(i0 visitorCardPlugin, ViewGroup doneContainer, View cardContainer, View card) {
        kotlin.jvm.internal.o.g(visitorCardPlugin, "visitorCardPlugin");
        kotlin.jvm.internal.o.g(doneContainer, "doneContainer");
        kotlin.jvm.internal.o.g(cardContainer, "cardContainer");
        kotlin.jvm.internal.o.g(card, "card");
        this.f355132a = visitorCardPlugin;
        this.f355133b = doneContainer;
        this.f355134c = cardContainer;
        this.f355135d = card;
        this.A = new Integer[]{3, 5};
    }

    public static final void e(tr1 tr1Var, v0 v0Var, k91 k91Var) {
        pr1 pr1Var = (pr1) tr1Var.getCustom(13);
        ImageView imageView = pr1Var != null && pr1Var.getInteger(0) == 4 ? v0Var.f355148q : v0Var.f355138g;
        pr1 pr1Var2 = (pr1) tr1Var.getCustom(13);
        TextView textView = pr1Var2 != null && pr1Var2.getInteger(0) == 4 ? v0Var.f355149r : v0Var.f355139h;
        if (imageView != null) {
            int integer = k91Var.getInteger(2);
            oe2.p1 p1Var = oe2.p1.f319052a;
            if (integer == 3) {
                fj0.d dVarA = p1Var.a();
                String string = k91Var.getString(1);
                boolean z16 = x8.f182599a;
                dVarA.c(new oe2.w(string != null ? string : "", null, 2, null), imageView, p1Var.h(oe2.o1.f319029h));
            } else {
                fj0.d dVarL = p1Var.l();
                String string2 = k91Var.getString(1);
                boolean z17 = x8.f182599a;
                dVarL.c(new oe2.w(string2 != null ? string2 : "", null, 2, null), imageView, p1Var.h(oe2.o1.f319033o));
            }
            if (textView == null) {
                return;
            }
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            Context context = v0Var.f355133b.getContext();
            String string3 = k91Var.getString(0);
            ((w90.e) xVar).getClass();
            textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, string3));
        }
    }

    public final void a(TextView textView, pr1 claimMethod) {
        oh5.f0 f0Var;
        kotlin.jvm.internal.o.g(claimMethod, "claimMethod");
        if (textView != null) {
            m2.j("VisitorLotteryCardDoneWidget", "set claim, text = " + claimMethod.getString(2) + ", status = " + claimMethod.getInteger(3), null);
            if (claimMethod.getInteger(5) != 1) {
                String string = claimMethod.getString(2);
                if (string == null) {
                    string = "";
                }
                textView.setText(string);
                if (claimMethod.getInteger(3) != 0) {
                    if (!ph5.z.E(this.A, Integer.valueOf(claimMethod.getInteger(0)))) {
                        textView.setBackground(null);
                        textView.setTextColor(textView.getContext().getResources().getColor(R.color.UN_BW_0_Alpha_0_3, null));
                        textView.setEnabled(false);
                    }
                }
                textView.setBackgroundResource(R.drawable.a09);
                textView.setTextColor(textView.getContext().getResources().getColor(R.color.f35393an, null));
                textView.setEnabled(true);
                bv4.m mVarC = bv4.n0.c(yc2.p0.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                yc2.p0 p0Var = (yc2.p0) mVarC;
                c4 c4Var = c4.f433792t;
                int integer = claimMethod.getInteger(0);
                yc2.p0.Md(p0Var, c4Var, integer != 1 ? integer != 2 ? integer != 3 ? "1" : "4" : "3" : "2", null, 0, null, 28, null);
            } else {
                textView.setText(textView.getContext().getResources().getString(R.string.dqh));
                textView.setBackground(null);
                textView.setTextColor(textView.getContext().getResources().getColor(R.color.f35902p1, null));
                textView.setEnabled(false);
            }
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.e("LotteryUtil", "setClaim " + ah0.b0.g(claimMethod) + " but claimPrizeTip is null!", null);
        }
    }

    public final void b() {
        TextView textView = this.f355136e;
        if (textView != null) {
            textView.setVisibility(0);
        }
        TextView textView2 = this.f355137f;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        TextView textView3 = this.f355140i;
        if (textView3 != null) {
            textView3.setVisibility(8);
        }
        c(false);
        TextView textView4 = this.f355143l;
        if (textView4 != null) {
            textView4.setVisibility(8);
        }
        ImageView imageView = this.f355138g;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        TextView textView5 = this.f355139h;
        if (textView5 != null) {
            textView5.setVisibility(8);
        }
        View view = this.f355146o;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/lottery/card/VisitorLotteryCardDoneWidget", "setDoneNoWinnerUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/lottery/card/VisitorLotteryCardDoneWidget", "setDoneNoWinnerUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view2 = this.f355147p;
        if (view2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/lottery/card/VisitorLotteryCardDoneWidget", "setDoneNoWinnerUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/lottery/card/VisitorLotteryCardDoneWidget", "setDoneNoWinnerUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        FinderLiveLotteryCardGiftWidget finderLiveLotteryCardGiftWidget = this.f355145n;
        if (finderLiveLotteryCardGiftWidget != null) {
            finderLiveLotteryCardGiftWidget.setVisibility(8);
        }
        TextView textView6 = this.f355144m;
        if (textView6 == null) {
            return;
        }
        textView6.setVisibility(8);
    }

    public final void c(boolean z16) {
        if (j4.f304079a.E()) {
            m2.o("VisitorLotteryCardDoneWidget", "setRainbowVisible visible:" + z16, new Object[0]);
        }
        if (z16) {
            ImageView imageView = this.f355141j;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            ImageView imageView2 = this.f355142k;
            if (imageView2 == null) {
                return;
            }
            imageView2.setVisibility(0);
            return;
        }
        ImageView imageView3 = this.f355141j;
        if (imageView3 != null) {
            imageView3.setVisibility(8);
        }
        ImageView imageView4 = this.f355142k;
        if (imageView4 == null) {
            return;
        }
        imageView4.setVisibility(8);
    }

    /* JADX WARN: Removed duplicated region for block: B:200:0x052d  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0530  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x057b  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x05c7  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0617  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(wq4.tr1 r34, boolean r35) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1636
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: se2.v0.d(wq4.tr1, boolean):void");
    }
}
