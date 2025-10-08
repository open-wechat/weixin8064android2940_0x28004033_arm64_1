package ef4;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;

/* loaded from: classes.dex */
public final class p1 implements af4.h {

    /* renamed from: a, reason: collision with root package name */
    public final Context f221058a;

    /* renamed from: b, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.o3 f221059b;

    /* renamed from: c, reason: collision with root package name */
    public View f221060c;

    /* renamed from: d, reason: collision with root package name */
    public af4.g f221061d;

    public p1(Context context, boolean z16) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f221058a = context;
        com.tencent.mm.ui.widget.dialog.o3 o3Var = new com.tencent.mm.ui.widget.dialog.o3(context, 2, 0, true, z16);
        this.f221059b = o3Var;
        o3Var.w(context.getString(R.string.l9_));
        com.tencent.mm.ui.widget.dialog.o3 o3Var2 = this.f221059b;
        if (o3Var2 == null) {
            kotlin.jvm.internal.o.o("mBottomSheet");
            throw null;
        }
        o3Var2.F = new n1(this);
        o3Var2.l(new o1(this));
        View viewInflate = View.inflate(context, R.layout.bpq, null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        this.f221060c = viewInflate;
        TextView textView = (TextView) viewInflate.findViewById(R.id.pku);
        oj.o0(textView.getPaint(), 0.8f);
        View view = this.f221060c;
        if (view == null) {
            kotlin.jvm.internal.o.o("mCustomView");
            throw null;
        }
        ImageView imageView = (ImageView) view.findViewById(R.id.pjx);
        View view2 = this.f221060c;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("mCustomView");
            throw null;
        }
        TextView textView2 = (TextView) view2.findViewById(R.id.pkv);
        oj.o0(textView2.getPaint(), 0.8f);
        String strS = nt0.w1.s();
        String strM = nt0.w1.m();
        strM = strM.length() == 0 ? nt0.w1.c() : strM;
        strM = strM == null || strM.length() == 0 ? strS : strM;
        if (!(strS == null || strS.length() == 0) && rg0.j1.a()) {
            ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(imageView, strS);
        }
        textView2.setText(strM);
        if (z16) {
            View view3 = this.f221060c;
            if (view3 == null) {
                kotlin.jvm.internal.o.o("mCustomView");
                throw null;
            }
            view3.findViewById(R.id.pkt).setBackgroundResource(R.drawable.ci9);
            textView.setTextColor(context.getResources().getColor(R.color.BW_100_Alpha_0_8));
            textView2.setTextColor(context.getResources().getColor(R.color.BW_100_Alpha_0_8));
        }
        com.tencent.mm.ui.widget.dialog.o3 o3Var3 = this.f221059b;
        if (o3Var3 == null) {
            kotlin.jvm.internal.o.o("mBottomSheet");
            throw null;
        }
        View view4 = this.f221060c;
        if (view4 == null) {
            kotlin.jvm.internal.o.o("mCustomView");
            throw null;
        }
        o3Var3.j(view4);
        com.tencent.mm.ui.widget.dialog.o3 o3Var4 = this.f221059b;
        if (o3Var4 != null) {
            o3Var4.A();
        } else {
            kotlin.jvm.internal.o.o("mBottomSheet");
            throw null;
        }
    }
}
