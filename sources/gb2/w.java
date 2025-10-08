package gb2;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.pg;
import com.tencent.mm.ui.qg;
import java.util.ArrayList;
import md2.k4;
import v72.g0;
import wa2.o0;

/* loaded from: classes3.dex */
public final class w extends wa2.i implements View.OnClickListener {

    /* renamed from: i, reason: collision with root package name */
    public final o0 f237123i;

    /* renamed from: m, reason: collision with root package name */
    public int f237124m;

    /* renamed from: n, reason: collision with root package name */
    public final g0 f237125n;

    /* renamed from: o, reason: collision with root package name */
    public final TextView f237126o;

    /* renamed from: p, reason: collision with root package name */
    public int f237127p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f237128q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(Context context, o0 o0Var, int i16, kotlin.jvm.internal.i iVar) {
        super(context);
        o0Var = (i16 & 2) != 0 ? null : o0Var;
        kotlin.jvm.internal.o.g(context, "context");
        this.f237123i = o0Var;
        g0 g0VarA = g0.a(ad.b(context), this, false);
        this.f237125n = g0VarA;
        TextView tagTextView = g0VarA.f379721b.f379926b;
        kotlin.jvm.internal.o.f(tagTextView, "tagTextView");
        this.f237126o = tagTextView;
        qg.a(a3.f181960a);
        System.nanoTime();
        if (!oj.y() && !oj.Q()) {
            oj.A();
        }
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        ConstraintLayout constraintLayout = g0VarA.f379720a;
        addView(constraintLayout);
        if (k4.f304092a.A1() || o0Var == null) {
            return;
        }
        constraintLayout.setOnClickListener(this);
    }

    private final float getEndViewSize() {
        boolean z16;
        float f16;
        float f17;
        int i16;
        int i17;
        if (getCurWidgetMode() == be2.a.f14706m) {
            pg pgVarA = qg.a(a3.f181960a);
            System.nanoTime();
            z16 = oj.y() || oj.Q() || oj.A();
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            int i18 = pgVarA.f196354a;
            if (!z16 && i18 > (i17 = pgVarA.f196355b)) {
                i18 = i17;
            }
            f16 = i18;
            f17 = 3.0f;
        } else {
            pg pgVarA2 = qg.a(a3.f181960a);
            System.nanoTime();
            z16 = oj.y() || oj.Q() || oj.A();
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            int i19 = pgVarA2.f196354a;
            if (!z16 && i19 > (i16 = pgVarA2.f196355b)) {
                i19 = i16;
            }
            f16 = i19;
            f17 = 4.0f;
        }
        return f16 / f17;
    }

    public final o0 getService() {
        return this.f237123i;
    }

    @Override // wa2.i
    public String getTagString() {
        return "GrabRequestWidget";
    }

    @Override // wa2.i
    public void l(be2.a widgetMode, l92.a data) {
        kotlin.jvm.internal.o.g(widgetMode, "widgetMode");
        kotlin.jvm.internal.o.g(data, "data");
        super.l(widgetMode, data);
        this.f237124m = data.f296807b.f296835e;
        this.f237125n.f379723d.setText(getContext().getResources().getString(R.string.dw8));
        s(this.f237126o);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        o0 o0Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/mic/widget/normal/FinderLiveMicGrabRequestWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int id6 = this.f237125n.f379720a.getId();
        if (numValueOf != null && numValueOf.intValue() == id6 && (o0Var = this.f237123i) != null) {
            o0Var.R(this.f237124m);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/widget/normal/FinderLiveMicGrabRequestWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        int i26 = i18 - i16;
        if (!this.f237128q || this.f237127p == i26) {
            return;
        }
        this.f237127p = i26;
        setAlpha(0.0f);
        setScale(i26 / getEndViewSize());
    }

    public final void setNeedAutoAdjust(boolean z16) {
        this.f237128q = z16;
    }

    public final void setScale(float f16) {
        if (f16 < 0.2f) {
            f16 = 0.3f;
        }
        post(new v(this, f16));
    }

    public final void w(int i16, float f16) {
        g0 g0Var = this.f237125n;
        g0Var.f379723d.setTextSize(1, f16);
        ViewGroup.LayoutParams layoutParams = g0Var.f379722c.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = i16;
            layoutParams.height = i16;
        }
        setAlpha(1.0f);
        g0Var.f379720a.requestLayout();
    }
}
