package ek2;

import android.content.Context;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.v1;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONObject;
import pp2.qa;
import yc2.f3;
import yc2.h0;
import yc2.p0;
import yc2.q3;
import yc2.x0;

/* loaded from: classes.dex */
public final class d extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public final boolean f221895d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f221896e;

    /* renamed from: f, reason: collision with root package name */
    public final long f221897f;

    /* renamed from: g, reason: collision with root package name */
    public View f221898g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f221899h;

    /* renamed from: i, reason: collision with root package name */
    public Button f221900i;

    /* renamed from: m, reason: collision with root package name */
    public Button f221901m;

    /* renamed from: n, reason: collision with root package name */
    public v1 f221902n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context context, boolean z16, boolean z17, long j16) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f221895d = z16;
        this.f221896e = z17;
        this.f221897f = j16;
    }

    public static final void a(d dVar, boolean z16, boolean z17, long j16) {
        String str;
        if (dVar.f221895d) {
            return;
        }
        if (!z17) {
            ((p0) n0.c(p0.class)).Hb(q3.f434377r1, z16 ? 4 : 5, 0L);
            return;
        }
        if (z16) {
            f3[] f3VarArr = f3.f433863d;
            str = "watch_live_new_pay_click";
        } else {
            f3[] f3VarArr2 = f3.f433863d;
            str = "watch_live_new_pay_cancel";
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("object_id", ah0.v.t(j16));
        x0.f434680a.a(jSONObject);
        qa qaVar = (qa) n0.c(qa.class);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        ((h0) qaVar).sd(str, string);
    }

    public final void b(boolean z16, String licenseDescStr, String licenseContentStr, di5.a callback) {
        View viewFindViewById;
        TextView textView;
        TextView textView2;
        kotlin.jvm.internal.o.g(licenseDescStr, "licenseDescStr");
        kotlin.jvm.internal.o.g(licenseContentStr, "licenseContentStr");
        kotlin.jvm.internal.o.g(callback, "callback");
        v1 v1Var = new v1(getContext());
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.ap8, (ViewGroup) this, false);
        this.f221898g = viewInflate;
        TextView textView3 = viewInflate != null ? (TextView) viewInflate.findViewById(R.id.bfe) : null;
        this.f221899h = textView3;
        if (textView3 != null) {
            int I = wk5.n0.I(licenseDescStr, licenseContentStr, 0, false, 6, null);
            int length = licenseContentStr.length() + I;
            SpannableString spannableString = new SpannableString(licenseDescStr);
            spannableString.setSpan(new c(this), I, length, 33);
            textView3.setHighlightColor(getContext().getResources().getColor(android.R.color.transparent));
            textView3.setMovementMethod(LinkMovementMethod.getInstance());
            textView3.setText(spannableString);
        }
        View view = this.f221898g;
        Button button = view != null ? (Button) view.findViewById(R.id.bfc) : null;
        this.f221900i = button;
        if (button != null) {
            button.setOnClickListener(new a(this));
        }
        View view2 = this.f221898g;
        Button button2 = view2 != null ? (Button) view2.findViewById(R.id.bfd) : null;
        this.f221901m = button2;
        if (button2 != null) {
            button2.setOnClickListener(new b(this, callback));
        }
        if (z16) {
            View view3 = this.f221898g;
            View viewFindViewById2 = view3 != null ? view3.findViewById(R.id.bfj) : null;
            if (viewFindViewById2 != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                View view4 = viewFindViewById2;
                ie0.a.d(view4, arrayList.toArray(), "com/tencent/mm/plugin/finder/replay/widget/FinderLiveChargeLicenseWidget", "initView", "(ZLjava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view4, "com/tencent/mm/plugin/finder/replay/widget/FinderLiveChargeLicenseWidget", "initView", "(ZLjava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view5 = this.f221898g;
            if (view5 != null && (textView2 = (TextView) view5.findViewById(R.id.bfe)) != null) {
                textView2.setTextSize(1, 17.0f);
            }
            View view6 = this.f221898g;
            View viewFindViewById3 = view6 != null ? view6.findViewById(R.id.bff) : null;
            if (viewFindViewById3 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                View view7 = viewFindViewById3;
                ie0.a.d(view7, arrayList2.toArray(), "com/tencent/mm/plugin/finder/replay/widget/FinderLiveChargeLicenseWidget", "initView", "(ZLjava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById3.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view7, "com/tencent/mm/plugin/finder/replay/widget/FinderLiveChargeLicenseWidget", "initView", "(ZLjava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view8 = this.f221898g;
            View viewFindViewById4 = view8 != null ? view8.findViewById(R.id.bfg) : null;
            if (viewFindViewById4 != null) {
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(0);
                Collections.reverse(arrayList3);
                ie0.a.d(viewFindViewById4, arrayList3.toArray(), "com/tencent/mm/plugin/finder/replay/widget/FinderLiveChargeLicenseWidget", "initView", "(ZLjava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById4.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/finder/replay/widget/FinderLiveChargeLicenseWidget", "initView", "(ZLjava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view9 = this.f221898g;
            viewFindViewById = view9 != null ? view9.findViewById(R.id.bfh) : null;
            if (viewFindViewById != null) {
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal4 = je0.c.f279565a;
                arrayList4.add(0);
                Collections.reverse(arrayList4);
                ie0.a.d(viewFindViewById, arrayList4.toArray(), "com/tencent/mm/plugin/finder/replay/widget/FinderLiveChargeLicenseWidget", "initView", "(ZLjava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/replay/widget/FinderLiveChargeLicenseWidget", "initView", "(ZLjava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        } else {
            View view10 = this.f221898g;
            View viewFindViewById5 = view10 != null ? view10.findViewById(R.id.bfj) : null;
            if (viewFindViewById5 != null) {
                ArrayList arrayList5 = new ArrayList();
                ThreadLocal threadLocal5 = je0.c.f279565a;
                arrayList5.add(0);
                Collections.reverse(arrayList5);
                View view11 = viewFindViewById5;
                ie0.a.d(view11, arrayList5.toArray(), "com/tencent/mm/plugin/finder/replay/widget/FinderLiveChargeLicenseWidget", "initView", "(ZLjava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById5.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(view11, "com/tencent/mm/plugin/finder/replay/widget/FinderLiveChargeLicenseWidget", "initView", "(ZLjava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view12 = this.f221898g;
            if (view12 != null && (textView = (TextView) view12.findViewById(R.id.bfe)) != null) {
                textView.setTextSize(1, 15.0f);
            }
            View view13 = this.f221898g;
            View viewFindViewById6 = view13 != null ? view13.findViewById(R.id.bff) : null;
            if (viewFindViewById6 != null) {
                ArrayList arrayList6 = new ArrayList();
                ThreadLocal threadLocal6 = je0.c.f279565a;
                arrayList6.add(8);
                Collections.reverse(arrayList6);
                View view14 = viewFindViewById6;
                ie0.a.d(view14, arrayList6.toArray(), "com/tencent/mm/plugin/finder/replay/widget/FinderLiveChargeLicenseWidget", "initView", "(ZLjava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById6.setVisibility(((Integer) arrayList6.get(0)).intValue());
                ie0.a.f(view14, "com/tencent/mm/plugin/finder/replay/widget/FinderLiveChargeLicenseWidget", "initView", "(ZLjava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view15 = this.f221898g;
            View viewFindViewById7 = view15 != null ? view15.findViewById(R.id.bfg) : null;
            if (viewFindViewById7 != null) {
                ArrayList arrayList7 = new ArrayList();
                ThreadLocal threadLocal7 = je0.c.f279565a;
                arrayList7.add(8);
                Collections.reverse(arrayList7);
                View view16 = viewFindViewById7;
                ie0.a.d(view16, arrayList7.toArray(), "com/tencent/mm/plugin/finder/replay/widget/FinderLiveChargeLicenseWidget", "initView", "(ZLjava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById7.setVisibility(((Integer) arrayList7.get(0)).intValue());
                ie0.a.f(view16, "com/tencent/mm/plugin/finder/replay/widget/FinderLiveChargeLicenseWidget", "initView", "(ZLjava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view17 = this.f221898g;
            viewFindViewById = view17 != null ? view17.findViewById(R.id.bfh) : null;
            if (viewFindViewById != null) {
                ArrayList arrayList8 = new ArrayList();
                ThreadLocal threadLocal8 = je0.c.f279565a;
                arrayList8.add(8);
                Collections.reverse(arrayList8);
                View view18 = viewFindViewById;
                ie0.a.d(view18, arrayList8.toArray(), "com/tencent/mm/plugin/finder/replay/widget/FinderLiveChargeLicenseWidget", "initView", "(ZLjava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList8.get(0)).intValue());
                ie0.a.f(view18, "com/tencent/mm/plugin/finder/replay/widget/FinderLiveChargeLicenseWidget", "initView", "(ZLjava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        v1Var.k(this.f221898g);
        v1Var.B.setBackgroundResource(R.drawable.b8p);
        v1Var.q();
        this.f221902n = v1Var;
    }

    public final v1 getBottomSheet() {
        return this.f221902n;
    }

    public final Button getCancelBtn() {
        return this.f221900i;
    }

    public final Button getConfirmBtn() {
        return this.f221901m;
    }

    public final TextView getLicenseDesc() {
        return this.f221899h;
    }

    public final long getObjId() {
        return this.f221897f;
    }

    public final View getRoot() {
        return this.f221898g;
    }

    public final void setBottomSheet(v1 v1Var) {
        this.f221902n = v1Var;
    }

    public final void setCancelBtn(Button button) {
        this.f221900i = button;
    }

    public final void setConfirmBtn(Button button) {
        this.f221901m = button;
    }

    public final void setLicenseDesc(TextView textView) {
        this.f221899h = textView;
    }

    public final void setRoot(View view) {
        this.f221898g = view;
    }
}
