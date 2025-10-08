package ce2;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.ui.FinderLiveVisitorWhiteListUI;
import com.tencent.mm.plugin.finder.feed.ui.yc;
import com.tencent.mm.plugin.finder.view.to;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import com.tencent.mm.ui.widget.dialog.o3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.regex.Pattern;
import wq4.bh1;
import wq4.i35;
import wq4.s62;

/* loaded from: classes.dex */
public final class t extends UIComponent {
    public com.tencent.mm.ui.widget.picker.b0 A;
    public final LinkedList B;
    public bh1 C;
    public boolean D;
    public final boolean E;
    public boolean F;
    public int G;

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f23216d;

    /* renamed from: e, reason: collision with root package name */
    public ViewGroup f23217e;

    /* renamed from: f, reason: collision with root package name */
    public View f23218f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f23219g;

    /* renamed from: h, reason: collision with root package name */
    public View f23220h;

    /* renamed from: i, reason: collision with root package name */
    public View f23221i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f23222m;

    /* renamed from: n, reason: collision with root package name */
    public View f23223n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f23224o;

    /* renamed from: p, reason: collision with root package name */
    public View f23225p;

    /* renamed from: q, reason: collision with root package name */
    public View f23226q;

    /* renamed from: r, reason: collision with root package name */
    public TextView f23227r;

    /* renamed from: s, reason: collision with root package name */
    public View f23228s;

    /* renamed from: t, reason: collision with root package name */
    public TextView f23229t;

    /* renamed from: u, reason: collision with root package name */
    public View f23230u;

    /* renamed from: v, reason: collision with root package name */
    public View f23231v;

    /* renamed from: w, reason: collision with root package name */
    public TextView f23232w;

    /* renamed from: x, reason: collision with root package name */
    public MMSwitchBtn f23233x;

    /* renamed from: y, reason: collision with root package name */
    public View f23234y;

    /* renamed from: z, reason: collision with root package name */
    public o3 f23235z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        oh5.g gVarA = oh5.h.a(f.f23199d);
        this.f23216d = gVarA;
        this.B = new LinkedList();
        this.C = new bh1();
        this.F = true;
        Pattern pattern = ah0.v.f3296a;
        this.G = 3;
        q12.b bVarV2 = k12.a.v2(k12.b.f285577e, false, 1, null);
        int integer = bVarV2 != null ? bVarV2.D0().getInteger(6) : 0;
        this.E = ah0.v.y(integer, 8);
        Boolean boolValueOf = Boolean.valueOf(activity.getIntent().getBooleanExtra("KEY_PARAMS_LIVE_CHARGE_HIDE", false));
        boolValueOf = boolValueOf.booleanValue() ? boolValueOf : null;
        if (boolValueOf != null) {
            boolValueOf.booleanValue();
            this.E = false;
        }
        this.G = activity.getIntent().getIntExtra("KEY_PARAMS_FREE_OF_CHARGE_FLAG", this.G);
        m2.j("FinderLiveChargeWhiteListUIC", "init liveFlag:" + integer + ",livePurchaseEnable:" + this.E + ",enableChooseChargeMode:" + ((Boolean) ((oh5.n) gVarA).getValue()).booleanValue() + '!', null);
    }

    public void B3(boolean z16) {
        boolean z17 = true;
        if (!z16) {
            ViewGroup viewGroup = this.f23217e;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
            s62 s62Var = (s62) this.C.getCustom(2);
            if (s62Var != null) {
                s62Var.getList(0).clear();
                s62Var.getList(1).clear();
                s62Var.getList(2).clear();
                s62Var.getList(3).clear();
            }
            G3();
            I3();
            return;
        }
        D3(this.C.getInteger(1));
        F3();
        G3();
        I3();
        boolean zY = ah0.v.y(this.G, 1);
        boolean zY2 = ah0.v.y(this.G, 2);
        boolean booleanExtra = getIntent().getBooleanExtra("KEY_PARAMS_IS_SUPER_FANS_CLUB", false);
        MMSwitchBtn mMSwitchBtn = this.f23233x;
        if (mMSwitchBtn != null) {
            if (!zY && !zY2) {
                z17 = false;
            }
            mMSwitchBtn.setCheck(z17);
        }
        MMSwitchBtn mMSwitchBtn2 = this.f23233x;
        if (mMSwitchBtn2 != null) {
            mMSwitchBtn2.setSwitchListener(new s(this, booleanExtra));
        }
        ViewGroup viewGroup2 = this.f23217e;
        if (viewGroup2 == null) {
            return;
        }
        viewGroup2.setVisibility(0);
    }

    public final int C3() {
        i35 i35Var = (i35) this.C.getCustom(3);
        if (i35Var != null && i35Var.getInteger(0) == 2) {
            i35 i35Var2 = (i35) this.C.getCustom(3);
            if (i35Var2 != null) {
                return i35Var2.getInteger(2);
            }
            return 0;
        }
        i35 i35Var3 = (i35) this.C.getCustom(3);
        if (i35Var3 != null) {
            return i35Var3.getInteger(1);
        }
        return 0;
    }

    public final void D3(int i16) {
        this.C.set(1, Integer.valueOf(i16));
        if (i16 > 0) {
            TextView textView = this.f23227r;
            if (textView != null) {
                textView.setText(String.valueOf(this.C.getInteger(1)));
            }
            TextView textView2 = this.f23227r;
            if (textView2 != null) {
                textView2.setTextColor(getContext().getResources().getColor(R.color.BW_0_Alpha_0_9));
            }
            View view = this.f23226q;
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/state/FinderLiveChargeWhiteListUIC", "setChargeCost", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/live/viewmodel/state/FinderLiveChargeWhiteListUIC", "setChargeCost", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            this.C.set(0, 2);
        } else {
            TextView textView3 = this.f23227r;
            if (textView3 != null) {
                textView3.setText(getContext().getResources().getString(R.string.d9v));
            }
            TextView textView4 = this.f23227r;
            if (textView4 != null) {
                textView4.setTextColor(getContext().getResources().getColor(R.color.BW_0_Alpha_0_3));
            }
            View view2 = this.f23226q;
            if (view2 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/state/FinderLiveChargeWhiteListUIC", "setChargeCost", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/viewmodel/state/FinderLiveChargeWhiteListUIC", "setChargeCost", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            this.C.set(0, 0);
        }
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.ui.FinderLiveVisitorWhiteListUI");
        ((FinderLiveVisitorWhiteListUI) activity).V6();
    }

    public final void E3() {
        new to(getActivity(), new o(this)).a(ph5.c0.i(10, 500, 1000, 2000));
    }

    public final void F3() {
        int integer;
        i35 i35Var = (i35) this.C.getCustom(3);
        boolean z16 = false;
        if (i35Var != null && i35Var.getInteger(0) == 2) {
            z16 = true;
        }
        if (z16) {
            TextView textView = this.f23229t;
            if (textView != null) {
                textView.setText(getString(R.string.d8t));
            }
            i35 i35Var2 = (i35) this.C.getCustom(3);
            integer = i35Var2 != null ? i35Var2.getInteger(2) : 180;
            TextView textView2 = this.f23232w;
            if (textView2 != null) {
                textView2.setText(l62.c.f296145a.a(getActivity(), integer, 2));
            }
        } else {
            TextView textView3 = this.f23229t;
            if (textView3 != null) {
                textView3.setText(getString(R.string.d8r));
            }
            i35 i35Var3 = (i35) this.C.getCustom(3);
            integer = i35Var3 != null ? i35Var3.getInteger(1) : 180;
            TextView textView4 = this.f23232w;
            if (textView4 != null) {
                textView4.setText(l62.c.f296145a.a(getActivity(), integer, 1));
            }
        }
        if (this.D) {
            TextView textView5 = this.f23232w;
            if (textView5 != null) {
                textView5.setTextColor(getContext().getResources().getColor(R.color.BW_0_Alpha_0_9));
                return;
            }
            return;
        }
        TextView textView6 = this.f23232w;
        if (textView6 != null) {
            textView6.setTextColor(getContext().getResources().getColor(R.color.BW_0_Alpha_0_5));
        }
    }

    public final void G3() {
        yc ycVar = FinderLiveVisitorWhiteListUI.C;
        s62 s62Var = (s62) this.C.getCustom(2);
        LinkedList list = s62Var != null ? s62Var.getList(2) : null;
        if (list == null) {
            list = new LinkedList();
        }
        String strB = ycVar.b(list);
        if (strB.length() == 0) {
            TextView textView = this.f23219g;
            if (textView != null) {
                textView.setText(getContext().getResources().getString(R.string.e3h));
            }
            TextView textView2 = this.f23219g;
            if (textView2 != null) {
                textView2.setTextColor(getContext().getResources().getColor(R.color.BW_0_Alpha_0_3));
                return;
            }
            return;
        }
        TextView textView3 = this.f23219g;
        if (textView3 != null) {
            textView3.setText(strB);
        }
        TextView textView4 = this.f23219g;
        if (textView4 != null) {
            textView4.setTextColor(getContext().getResources().getColor(R.color.BW_0_Alpha_0_9));
        }
    }

    public final void I3() {
        if (this.B.size() > 0) {
            TextView textView = this.f23222m;
            if (textView != null) {
                textView.setVisibility(0);
            }
            View view = this.f23223n;
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/state/FinderLiveChargeWhiteListUIC", "updateWhiteList", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/live/viewmodel/state/FinderLiveChargeWhiteListUIC", "updateWhiteList", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            TextView textView2 = this.f23224o;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
        } else {
            TextView textView3 = this.f23222m;
            if (textView3 != null) {
                textView3.setVisibility(4);
            }
            View view2 = this.f23223n;
            if (view2 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(4);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/state/FinderLiveChargeWhiteListUIC", "updateWhiteList", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/viewmodel/state/FinderLiveChargeWhiteListUIC", "updateWhiteList", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            TextView textView4 = this.f23224o;
            if (textView4 != null) {
                textView4.setVisibility(0);
            }
        }
        yc ycVar = FinderLiveVisitorWhiteListUI.C;
        s62 s62Var = (s62) this.C.getCustom(2);
        String strA = ycVar.a(s62Var != null ? s62Var.getList(3) : null);
        if (strA.length() == 0) {
            TextView textView5 = this.f23222m;
            if (textView5 != null) {
                textView5.setText(getContext().getResources().getString(R.string.ekh));
            }
            TextView textView6 = this.f23222m;
            if (textView6 != null) {
                textView6.setTextColor(getContext().getResources().getColor(R.color.BW_0_Alpha_0_3));
                return;
            }
            return;
        }
        TextView textView7 = this.f23222m;
        if (textView7 != null) {
            textView7.setText(strA);
        }
        TextView textView8 = this.f23222m;
        if (textView8 != null) {
            textView8.setTextColor(getContext().getResources().getColor(R.color.BW_0_Alpha_0_9));
        }
    }
}
