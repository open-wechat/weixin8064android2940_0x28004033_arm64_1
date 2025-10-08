package h12;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes3.dex */
public final class e extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f257986d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f257987e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f257988f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(View view, boolean z16, boolean z17) {
        super(0);
        this.f257986d = view;
        this.f257987e = z16;
        this.f257988f = z17;
    }

    @Override // di5.a
    public Object invoke() {
        f fVar = f.f257991a;
        View view = this.f257986d;
        Context context = view.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        float paddingLeft = view.getPaddingLeft();
        boolean z16 = this.f257987e;
        int iC = (int) fVar.c(context, paddingLeft, z16);
        Context context2 = view.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        int iC2 = (int) fVar.c(context2, view.getPaddingRight(), z16);
        Context context3 = view.getContext();
        kotlin.jvm.internal.o.f(context3, "getContext(...)");
        int iC3 = (int) fVar.c(context3, view.getPaddingTop(), z16);
        Context context4 = view.getContext();
        kotlin.jvm.internal.o.f(context4, "getContext(...)");
        view.setPadding(iC, iC3, iC2, (int) fVar.c(context4, view.getPaddingBottom(), z16));
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (this.f257988f) {
            if (layoutParams.width > 0) {
                Context context5 = view.getContext();
                kotlin.jvm.internal.o.f(context5, "getContext(...)");
                layoutParams.width = (int) fVar.c(context5, layoutParams.width, z16);
            }
            if (layoutParams.height > 0) {
                Context context6 = view.getContext();
                kotlin.jvm.internal.o.f(context6, "getContext(...)");
                layoutParams.height = (int) fVar.c(context6, layoutParams.height, z16);
            }
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            Context context7 = view.getContext();
            kotlin.jvm.internal.o.f(context7, "getContext(...)");
            marginLayoutParams.leftMargin = (int) fVar.c(context7, marginLayoutParams.leftMargin, z16);
            Context context8 = view.getContext();
            kotlin.jvm.internal.o.f(context8, "getContext(...)");
            marginLayoutParams.rightMargin = (int) fVar.c(context8, marginLayoutParams.rightMargin, z16);
            Context context9 = view.getContext();
            kotlin.jvm.internal.o.f(context9, "getContext(...)");
            marginLayoutParams.topMargin = (int) fVar.c(context9, marginLayoutParams.topMargin, z16);
            Context context10 = view.getContext();
            kotlin.jvm.internal.o.f(context10, "getContext(...)");
            marginLayoutParams.bottomMargin = (int) fVar.c(context10, marginLayoutParams.bottomMargin, z16);
            Context context11 = view.getContext();
            kotlin.jvm.internal.o.f(context11, "getContext(...)");
            marginLayoutParams.setMarginStart((int) fVar.c(context11, marginLayoutParams.getMarginStart(), z16));
            Context context12 = view.getContext();
            kotlin.jvm.internal.o.f(context12, "getContext(...)");
            marginLayoutParams.setMarginEnd((int) fVar.c(context12, marginLayoutParams.getMarginEnd(), z16));
        }
        view.setLayoutParams(layoutParams);
        return oh5.f0.f319900a;
    }
}
