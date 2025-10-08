package se2;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.lottery.card.FinderLiveLotteryCardGiftWidget;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Map;
import qe2.z2;
import wq4.tr1;
import wq4.xr1;
import zd2.f2;

/* loaded from: classes3.dex */
public final class l1 {

    /* renamed from: a, reason: collision with root package name */
    public final i0 f355047a;

    /* renamed from: b, reason: collision with root package name */
    public final ViewGroup f355048b;

    /* renamed from: c, reason: collision with root package name */
    public final View f355049c;

    /* renamed from: d, reason: collision with root package name */
    public final View f355050d;

    /* renamed from: e, reason: collision with root package name */
    public final String f355051e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f355052f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f355053g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f355054h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f355055i;

    /* renamed from: j, reason: collision with root package name */
    public final oh5.g f355056j;

    /* renamed from: k, reason: collision with root package name */
    public TextView f355057k;

    /* renamed from: l, reason: collision with root package name */
    public TextView f355058l;

    /* renamed from: m, reason: collision with root package name */
    public TextView f355059m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f355060n;

    /* renamed from: o, reason: collision with root package name */
    public View f355061o;

    /* renamed from: p, reason: collision with root package name */
    public TextView f355062p;

    /* renamed from: q, reason: collision with root package name */
    public TextView f355063q;

    /* renamed from: r, reason: collision with root package name */
    public TextView f355064r;

    /* renamed from: s, reason: collision with root package name */
    public View f355065s;

    /* renamed from: t, reason: collision with root package name */
    public ImageView f355066t;

    /* renamed from: u, reason: collision with root package name */
    public View f355067u;

    /* renamed from: v, reason: collision with root package name */
    public FinderLiveLotteryCardGiftWidget f355068v;

    public l1(i0 visitorCardPlugin, ViewGroup runningContainer, View cardContainer, View card) {
        kotlin.jvm.internal.o.g(visitorCardPlugin, "visitorCardPlugin");
        kotlin.jvm.internal.o.g(runningContainer, "runningContainer");
        kotlin.jvm.internal.o.g(cardContainer, "cardContainer");
        kotlin.jvm.internal.o.g(card, "card");
        this.f355047a = visitorCardPlugin;
        this.f355048b = runningContainer;
        this.f355049c = cardContainer;
        this.f355050d = card;
        this.f355051e = "VisitorLotteryCardRunningUI";
        this.f355052f = oh5.h.a(j1.f355039d);
        this.f355053g = oh5.h.a(b1.f355001d);
        this.f355054h = oh5.h.a(k1.f355043d);
        this.f355055i = oh5.h.a(d1.f355009d);
        this.f355056j = oh5.h.a(c1.f355006d);
    }

    public static void e(l1 l1Var, Integer num, Integer num2, Integer num3, Integer num4, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            num = null;
        }
        if ((i16 & 4) != 0) {
            num2 = null;
        }
        if ((i16 & 8) != 0) {
            num3 = null;
        }
        if ((i16 & 16) != 0) {
            num4 = null;
        }
        View view = l1Var.f355065s;
        Object layoutParams = view != null ? view.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            if (num != null) {
                marginLayoutParams.leftMargin = num.intValue();
            }
            if (num2 != null) {
                marginLayoutParams.topMargin = num2.intValue();
            }
            if (num3 != null) {
                marginLayoutParams.rightMargin = num3.intValue();
            }
            if (num4 != null) {
                marginLayoutParams.bottomMargin = num4.intValue();
            }
        }
    }

    public static void f(l1 l1Var, Integer num, Integer num2, Integer num3, Integer num4, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            num = null;
        }
        if ((i16 & 2) != 0) {
            num2 = null;
        }
        if ((i16 & 4) != 0) {
            num3 = null;
        }
        if ((i16 & 8) != 0) {
            num4 = null;
        }
        TextView textView = l1Var.f355064r;
        Object layoutParams = textView != null ? textView.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            if (num != null) {
                marginLayoutParams.leftMargin = num.intValue();
            }
            if (num2 != null) {
                marginLayoutParams.topMargin = num2.intValue();
            }
            if (num3 != null) {
                marginLayoutParams.rightMargin = num3.intValue();
            }
            if (num4 != null) {
                marginLayoutParams.bottomMargin = num4.intValue();
            }
        }
    }

    public final Map a(int i16) {
        i0 i0Var = this.f355047a;
        if (i16 != 4) {
            if (i16 == 5 && ((f2) i0Var.P0(f2.class)).f443766f) {
                i16 = 7;
            }
        } else if (((zd2.d) i0Var.P0(zd2.d.class)).A3()) {
            i16 = 6;
        }
        return ph5.c1.k(new oh5.l("lottery_attend_type", Integer.valueOf(i16)));
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x0138  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b() {
        /*
            Method dump skipped, instructions count: 345
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: se2.l1.b():void");
    }

    public final void c(int i16) throws Resources.NotFoundException {
        ViewGroup viewGroup = this.f355048b;
        Drawable drawable = viewGroup.getContext().getResources().getDrawable(i16);
        drawable.setBounds(0, 0, is4.a.b(viewGroup.getContext(), 21), is4.a.b(viewGroup.getContext(), 20));
        TextView textView = this.f355062p;
        if (textView != null) {
            textView.setCompoundDrawablePadding(is4.a.b(viewGroup.getContext(), 4));
        }
        TextView textView2 = this.f355062p;
        if (textView2 != null) {
            textView2.setCompoundDrawables(drawable, null, null, null);
        }
    }

    public final void d(String desc, xr1 prizeMethod) {
        kotlin.jvm.internal.o.g(desc, "desc");
        kotlin.jvm.internal.o.g(prizeMethod, "prizeMethod");
        int integer = prizeMethod.getInteger(0);
        if (integer == 1) {
            TextView textView = this.f355057k;
            if (textView != null) {
                textView.setText(desc);
            }
            TextView textView2 = this.f355057k;
            if (textView2 == null) {
                return;
            }
            textView2.setVisibility(0);
            return;
        }
        if (integer == 2) {
            TextView textView3 = this.f355057k;
            if (textView3 == null) {
                return;
            }
            textView3.setVisibility(8);
            return;
        }
        TextView textView4 = this.f355057k;
        if (textView4 != null) {
            textView4.setText(desc);
        }
        TextView textView5 = this.f355057k;
        if (textView5 == null) {
            return;
        }
        textView5.setVisibility(0);
    }

    public final void g(tr1 lotteryInfo) throws Resources.NotFoundException {
        tr1 tr1Var;
        xr1 xr1Var;
        kotlin.jvm.internal.o.g(lotteryInfo, "lotteryInfo");
        i0 i0Var = this.f355047a;
        xd2.x xVar = ((z2) i0Var.P0(z2.class)).f336339m;
        if (xVar != null && (tr1Var = xVar.f422778d) != null && (xr1Var = (xr1) tr1Var.getCustom(14)) != null) {
            String string = lotteryInfo.getString(4);
            if (string == null) {
                string = "";
            }
            d(string, xr1Var);
        }
        View view = this.f355050d;
        if (view != null) {
            TextView textView = this.f355057k;
            view.setTag(R.id.e6g, textView != null ? textView.getText() : null);
        }
        TextView textView2 = this.f355058l;
        ViewGroup viewGroup = this.f355048b;
        if (textView2 != null) {
            textView2.setText(viewGroup.getContext().getResources().getString(R.string.f47520dp2, Integer.valueOf(lotteryInfo.getInteger(6))));
        }
        if (lotteryInfo.getInteger(7) > 0) {
            TextView textView3 = this.f355060n;
            if (textView3 != null) {
                String string2 = viewGroup.getContext().getResources().getString(R.string.dop);
                kotlin.jvm.internal.o.f(string2, "getString(...)");
                String str = String.format(string2, Arrays.copyOf(new Object[]{Integer.valueOf(lotteryInfo.getInteger(7))}, 1));
                kotlin.jvm.internal.o.f(str, "format(...)");
                textView3.setText(str);
            }
            TextView textView4 = this.f355060n;
            if (textView4 != null) {
                textView4.setVisibility(0);
            }
            View view2 = this.f355061o;
            if (view2 != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/lottery/card/VisitorLotteryCardRunningWidget", "visitorLotteryComputing$updateParticipate$7", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveLotteryInfo;Lcom/tencent/mm/plugin/finder/lottery/card/VisitorLotteryCardRunningWidget;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/lottery/card/VisitorLotteryCardRunningWidget", "visitorLotteryComputing$updateParticipate$7", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveLotteryInfo;Lcom/tencent/mm/plugin/finder/lottery/card/VisitorLotteryCardRunningWidget;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            if (view != null) {
                TextView textView5 = this.f355060n;
                view.setTag(R.id.e6h, textView5 != null ? textView5.getText() : null);
            }
        } else {
            TextView textView6 = this.f355060n;
            if (textView6 != null) {
                textView6.setVisibility(8);
            }
            View view3 = this.f355061o;
            if (view3 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/lottery/card/VisitorLotteryCardRunningWidget", "visitorLotteryComputing$updateParticipate$7", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveLotteryInfo;Lcom/tencent/mm/plugin/finder/lottery/card/VisitorLotteryCardRunningWidget;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/finder/lottery/card/VisitorLotteryCardRunningWidget", "visitorLotteryComputing$updateParticipate$7", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveLotteryInfo;Lcom/tencent/mm/plugin/finder/lottery/card/VisitorLotteryCardRunningWidget;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            if (view != null) {
                view.setTag(R.id.e6h, "");
            }
        }
        TextView textView7 = this.f355059m;
        if (textView7 != null) {
            textView7.setText(viewGroup.getContext().getResources().getString(R.string.dok));
        }
        if (view != null) {
            TextView textView8 = this.f355059m;
            view.setTag(R.id.e6i, textView8 != null ? textView8.getText() : null);
        }
        if (ah0.v.y(lotteryInfo.getInteger(9), 1)) {
            TextView textView9 = this.f355063q;
            if (textView9 != null) {
                textView9.setVisibility(0);
            }
            TextView textView10 = this.f355063q;
            if (textView10 != null) {
                textView10.setText(viewGroup.getContext().getResources().getString(R.string.d6_));
            }
            if (view != null) {
                TextView textView11 = this.f355063q;
                view.setTag(R.id.e6e, textView11 != null ? textView11.getText() : null);
            }
            TextView textView12 = this.f355062p;
            if (textView12 != null) {
                textView12.setVisibility(8);
            }
        } else {
            TextView textView13 = this.f355063q;
            if (textView13 != null) {
                textView13.setVisibility(8);
            }
            if (view != null) {
                view.setTag(R.id.e6e, "");
            }
            b();
            TextView textView14 = this.f355062p;
            if (textView14 != null) {
                textView14.setVisibility(0);
            }
            TextView textView15 = this.f355062p;
            if (textView15 != null) {
                textView15.setEnabled(false);
            }
            TextView textView16 = this.f355062p;
            if (textView16 != null) {
                textView16.setCompoundDrawablePadding(0);
            }
            TextView textView17 = this.f355062p;
            if (textView17 != null) {
                textView17.setCompoundDrawables(null, null, null, null);
            }
            TextView textView18 = this.f355062p;
            if (textView18 != null) {
                textView18.setTextColor(viewGroup.getContext().getResources().getColor(R.color.BW_0_Alpha_0_1_5));
            }
        }
        View view4 = this.f355049c;
        if (view4 != null) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view4, arrayList3.toArray(), "com/tencent/mm/plugin/finder/lottery/card/VisitorLotteryCardRunningWidget", "visitorLotteryComputing", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveLotteryInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/finder/lottery/card/VisitorLotteryCardRunningWidget", "visitorLotteryComputing", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveLotteryInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        i0Var.K0(0);
    }
}
