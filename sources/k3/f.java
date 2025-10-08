package k3;

import android.view.View;
import android.view.ViewGroup;
import java.util.List;
import o2.s0;
import o2.t0;
import o2.u0;
import o2.w0;

/* loaded from: classes12.dex */
public final class f implements s0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f285871a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q2.w f285872b;

    public f(o oVar, q2.w wVar) {
        this.f285871a = oVar;
        this.f285872b = wVar;
    }

    @Override // o2.s0
    public int a(o2.u uVar, List measurables, int i16) {
        kotlin.jvm.internal.o.g(uVar, "<this>");
        kotlin.jvm.internal.o.g(measurables, "measurables");
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        o oVar = this.f285871a;
        ViewGroup.LayoutParams layoutParams = oVar.getLayoutParams();
        kotlin.jvm.internal.o.d(layoutParams);
        oVar.measure(iMakeMeasureSpec, o.a(oVar, 0, i16, layoutParams.height));
        return oVar.getMeasuredWidth();
    }

    @Override // o2.s0
    public t0 b(w0 measure, List measurables, long j16) {
        kotlin.jvm.internal.o.g(measure, "$this$measure");
        kotlin.jvm.internal.o.g(measurables, "measurables");
        int iJ = i3.c.j(j16);
        o oVar = this.f285871a;
        if (iJ != 0) {
            oVar.getChildAt(0).setMinimumWidth(i3.c.j(j16));
        }
        if (i3.c.i(j16) != 0) {
            oVar.getChildAt(0).setMinimumHeight(i3.c.i(j16));
        }
        int iJ2 = i3.c.j(j16);
        int iH = i3.c.h(j16);
        ViewGroup.LayoutParams layoutParams = oVar.getLayoutParams();
        kotlin.jvm.internal.o.d(layoutParams);
        int iA = o.a(oVar, iJ2, iH, layoutParams.width);
        int i16 = i3.c.i(j16);
        int iG = i3.c.g(j16);
        ViewGroup.LayoutParams layoutParams2 = oVar.getLayoutParams();
        kotlin.jvm.internal.o.d(layoutParams2);
        oVar.measure(iA, o.a(oVar, i16, iG, layoutParams2.height));
        return u0.b(measure, oVar.getMeasuredWidth(), oVar.getMeasuredHeight(), null, new e(oVar, this.f285872b), 4, null);
    }

    @Override // o2.s0
    public int c(o2.u uVar, List measurables, int i16) {
        kotlin.jvm.internal.o.g(uVar, "<this>");
        kotlin.jvm.internal.o.g(measurables, "measurables");
        o oVar = this.f285871a;
        ViewGroup.LayoutParams layoutParams = oVar.getLayoutParams();
        kotlin.jvm.internal.o.d(layoutParams);
        oVar.measure(o.a(oVar, 0, i16, layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
        return oVar.getMeasuredHeight();
    }

    @Override // o2.s0
    public int d(o2.u uVar, List measurables, int i16) {
        kotlin.jvm.internal.o.g(uVar, "<this>");
        kotlin.jvm.internal.o.g(measurables, "measurables");
        o oVar = this.f285871a;
        ViewGroup.LayoutParams layoutParams = oVar.getLayoutParams();
        kotlin.jvm.internal.o.d(layoutParams);
        oVar.measure(o.a(oVar, 0, i16, layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
        return oVar.getMeasuredHeight();
    }

    @Override // o2.s0
    public int e(o2.u uVar, List measurables, int i16) {
        kotlin.jvm.internal.o.g(uVar, "<this>");
        kotlin.jvm.internal.o.g(measurables, "measurables");
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        o oVar = this.f285871a;
        ViewGroup.LayoutParams layoutParams = oVar.getLayoutParams();
        kotlin.jvm.internal.o.d(layoutParams);
        oVar.measure(iMakeMeasureSpec, o.a(oVar, 0, i16, layoutParams.height));
        return oVar.getMeasuredWidth();
    }
}
