package ef4;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes9.dex */
public final class c4 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f220932a;

    /* renamed from: b, reason: collision with root package name */
    public final di5.a f220933b;

    /* renamed from: c, reason: collision with root package name */
    public final com.tencent.mm.ui.widget.dialog.v1 f220934c;

    /* renamed from: d, reason: collision with root package name */
    public View f220935d;

    /* renamed from: e, reason: collision with root package name */
    public LinearLayout f220936e;

    public c4(Context context, ge4.e parameter, di5.a onBack) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(parameter, "parameter");
        kotlin.jvm.internal.o.g(onBack, "onBack");
        this.f220932a = context;
        this.f220933b = onBack;
        com.tencent.mm.ui.widget.dialog.v1 v1Var = new com.tencent.mm.ui.widget.dialog.v1(context);
        this.f220934c = v1Var;
        View viewInflate = View.inflate(context, R.layout.dds, null);
        View viewFindViewById = viewInflate.findViewById(R.id.aa9);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f220935d = viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.o_w);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f220936e = (LinearLayout) viewFindViewById2;
        v1Var.k(viewInflate);
        v1Var.f198628s = new a4(this);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        List<String> list = parameter.f237825f;
        int i16 = 0;
        for (String str : list) {
            int i17 = i16 + 1;
            LinearLayout linearLayout = this.f220936e;
            if (linearLayout == null) {
                kotlin.jvm.internal.o.o("tips");
                throw null;
            }
            View viewInflate2 = layoutInflaterFrom.inflate(R.layout.ddr, (ViewGroup) linearLayout, false);
            View viewFindViewById3 = viewInflate2.findViewById(R.id.o_1);
            kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
            TextView textView = (TextView) viewFindViewById3;
            if (i16 != ph5.c0.h(list)) {
                ViewGroup.LayoutParams layoutParams = viewInflate2.getLayoutParams();
                kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                ((LinearLayout.LayoutParams) layoutParams).bottomMargin = is4.a.b(context, 8);
            }
            ff4.h.b(textView, str);
            LinearLayout linearLayout2 = this.f220936e;
            if (linearLayout2 == null) {
                kotlin.jvm.internal.o.o("tips");
                throw null;
            }
            linearLayout2.addView(viewInflate2);
            i16 = i17;
        }
        View view = this.f220935d;
        if (view == null) {
            kotlin.jvm.internal.o.o("back_button");
            throw null;
        }
        view.setOnClickListener(new b4(this));
    }
}
