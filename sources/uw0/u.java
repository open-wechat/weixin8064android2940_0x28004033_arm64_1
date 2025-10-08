package uw0;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ View f376387d;

    /* renamed from: e */
    public final /* synthetic */ Context f376388e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(View view, Context context) {
        super(0);
        this.f376387d = view;
        this.f376388e = context;
    }

    @Override // di5.a
    public Object invoke() {
        View view = this.f376387d;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Context context = this.f376388e;
        kotlin.jvm.internal.o.f(context, "$context");
        int measuredWidth = view.getMeasuredWidth();
        int iB = fi5.d.b(context.getResources().getDisplayMetrics().density * 375);
        int iMax = Math.max(iB, context.getResources().getDisplayMetrics().widthPixels / 2);
        if (measuredWidth < iB) {
            measuredWidth = iB;
        } else if (measuredWidth > iMax) {
            measuredWidth = iMax;
        }
        layoutParams.width = Math.min(measuredWidth, context.getResources().getDisplayMetrics().widthPixels);
        x3.h(new y(view));
        return oh5.f0.f319900a;
    }
}
