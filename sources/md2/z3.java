package md2;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

/* loaded from: classes.dex */
public final class z3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f304320d;

    /* renamed from: e */
    public final /* synthetic */ View f304321e;

    /* renamed from: f */
    public final /* synthetic */ boolean f304322f;

    public z3(String str, View view, boolean z16) {
        this.f304320d = str;
        this.f304321e = view;
        this.f304322f = z16;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        String resourceEntryName;
        View view = this.f304321e;
        String str = this.f304320d;
        if (str != null) {
            kotlin.jvm.internal.o.g(view, "<this>");
            try {
                resourceEntryName = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getResourceEntryName(view.getId());
                kotlin.jvm.internal.o.d(resourceEntryName);
            } catch (Exception unused) {
                resourceEntryName = "";
            }
            com.tencent.mm.sdk.platformtools.m2.j(str, "[withOutScale] View:".concat(resourceEntryName), null);
        }
        k4 k4Var = k4.f304092a;
        Context context = view.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        int iU0 = (int) k4Var.u0(context, view.getPaddingLeft());
        Context context2 = view.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        int iU02 = (int) k4Var.u0(context2, view.getPaddingRight());
        Context context3 = view.getContext();
        kotlin.jvm.internal.o.f(context3, "getContext(...)");
        int iU03 = (int) k4Var.u0(context3, view.getPaddingTop());
        Context context4 = view.getContext();
        kotlin.jvm.internal.o.f(context4, "getContext(...)");
        view.setPadding(iU0, iU03, iU02, (int) k4Var.u0(context4, view.getPaddingBottom()));
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams.width > 0) {
            Context context5 = view.getContext();
            kotlin.jvm.internal.o.f(context5, "getContext(...)");
            layoutParams.width = (int) k4Var.u0(context5, layoutParams.width);
        }
        if (layoutParams.height > 0) {
            Context context6 = view.getContext();
            kotlin.jvm.internal.o.f(context6, "getContext(...)");
            layoutParams.height = (int) k4Var.u0(context6, layoutParams.height);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            Context context7 = view.getContext();
            kotlin.jvm.internal.o.f(context7, "getContext(...)");
            marginLayoutParams.leftMargin = (int) k4Var.u0(context7, marginLayoutParams.leftMargin);
            Context context8 = view.getContext();
            kotlin.jvm.internal.o.f(context8, "getContext(...)");
            marginLayoutParams.rightMargin = (int) k4Var.u0(context8, marginLayoutParams.rightMargin);
            Context context9 = view.getContext();
            kotlin.jvm.internal.o.f(context9, "getContext(...)");
            marginLayoutParams.topMargin = (int) k4Var.u0(context9, marginLayoutParams.topMargin);
            Context context10 = view.getContext();
            kotlin.jvm.internal.o.f(context10, "getContext(...)");
            marginLayoutParams.bottomMargin = (int) k4Var.u0(context10, marginLayoutParams.bottomMargin);
        }
        if (!this.f304322f && (view instanceof TextView)) {
            ((TextView) view).setTextSize(0, ((TextView) view).getTextSize() / is4.a.q(((TextView) view).getContext()));
        }
        view.setLayoutParams(layoutParams);
    }
}
