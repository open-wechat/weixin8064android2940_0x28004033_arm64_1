package kk3;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* loaded from: classes3.dex */
public final class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ View f290899d;

    public a(View view) {
        this.f290899d = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b bVar = b.f290901a;
        View view = this.f290899d;
        Context context = view.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        int iA = (int) bVar.a(context, view.getPaddingLeft());
        Context context2 = view.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        int iA2 = (int) bVar.a(context2, view.getPaddingRight());
        Context context3 = view.getContext();
        kotlin.jvm.internal.o.f(context3, "getContext(...)");
        int iA3 = (int) bVar.a(context3, view.getPaddingTop());
        Context context4 = view.getContext();
        kotlin.jvm.internal.o.f(context4, "getContext(...)");
        view.setPadding(iA, iA3, iA2, (int) bVar.a(context4, view.getPaddingBottom()));
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams.width > 0) {
            Context context5 = view.getContext();
            kotlin.jvm.internal.o.f(context5, "getContext(...)");
            layoutParams.width = (int) bVar.a(context5, layoutParams.width);
        }
        if (layoutParams.height > 0) {
            Context context6 = view.getContext();
            kotlin.jvm.internal.o.f(context6, "getContext(...)");
            layoutParams.height = (int) bVar.a(context6, layoutParams.height);
        }
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            Context context7 = view.getContext();
            kotlin.jvm.internal.o.f(context7, "getContext(...)");
            layoutParams2.leftMargin = (int) bVar.a(context7, layoutParams2.leftMargin);
            Context context8 = view.getContext();
            kotlin.jvm.internal.o.f(context8, "getContext(...)");
            layoutParams2.rightMargin = (int) bVar.a(context8, layoutParams2.rightMargin);
            Context context9 = view.getContext();
            kotlin.jvm.internal.o.f(context9, "getContext(...)");
            layoutParams2.topMargin = (int) bVar.a(context9, layoutParams2.topMargin);
            Context context10 = view.getContext();
            kotlin.jvm.internal.o.f(context10, "getContext(...)");
            layoutParams2.bottomMargin = (int) bVar.a(context10, layoutParams2.bottomMargin);
        }
        view.setLayoutParams(layoutParams);
    }
}
