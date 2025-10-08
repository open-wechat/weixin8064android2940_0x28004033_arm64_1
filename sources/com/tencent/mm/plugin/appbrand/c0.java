package com.tencent.mm.plugin.appbrand;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.report.quality.QualitySessionRuntime;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public final class c0 {

    /* renamed from: a, reason: collision with root package name */
    public static final c0 f72602a = new c0();

    /* renamed from: b, reason: collision with root package name */
    public static final LinkedList f72603b = new LinkedList();

    /* renamed from: c, reason: collision with root package name */
    public static final SparseArray f72604c = new SparseArray();

    /* JADX WARN: Multi-variable type inference failed */
    public static final void b(com.tencent.mm.plugin.appbrand.page.h7 h7Var) {
        kotlin.jvm.internal.o.g(h7Var, "<this>");
        if (h7Var.T1() == null || h7Var.T1().q0() || h7Var.T1().L1()) {
            return;
        }
        k6 k6VarT1 = h7Var.T1();
        c71.b2.a(k6VarT1 != null ? k6VarT1.f70470m : null);
        if (!h7Var.Z || h7Var.T1().a0().n() == h21.f3.TRANSPARENT || (h7Var.T1().f70480s instanceof com.tencent.mm.plugin.appbrand.ui.sc)) {
            return;
        }
        if (h7Var.T1().w2()) {
            com.tencent.mm.plugin.appbrand.ui.tc tcVar = h7Var.T1().f70480s;
            com.tencent.mm.plugin.appbrand.ui.e6 e6Var = tcVar instanceof com.tencent.mm.plugin.appbrand.ui.e6 ? (com.tencent.mm.plugin.appbrand.ui.e6) tcVar : null;
            if (e6Var != null) {
                boolean zL = e6Var.L();
                String str = h7Var.T1().f70470m;
                ue.z zVar = ue.y.f372556b;
                if (zL != (zVar != null ? zVar.i(str) : false)) {
                    return;
                }
            }
        } else {
            if ((!h7Var.H.f344380w || (h7Var.W instanceof com.tencent.mm.plugin.appbrand.page.x1)) == false) {
                QualitySessionRuntime qualitySessionRuntimeB = com.tencent.mm.plugin.appbrand.report.quality.c.b(h7Var.getAppId(), true);
                if ((qualitySessionRuntimeB != null ? qualitySessionRuntimeB.E : null) != com.tencent.mm.plugin.appbrand.report.quality.m0.PreloadOnProcessCreated) {
                    return;
                }
            }
        }
        SparseArray sparseArray = f72604c;
        if (((Runnable) sparseArray.get(h7Var.hashCode())) != null) {
            return;
        }
        Boolean[] boolArr = {Boolean.FALSE};
        View[] viewArr = new View[1];
        Long[] lArr = {0L};
        sparseArray.put(h7Var.hashCode(), new z(boolArr, lArr, h7Var, viewArr));
        h7Var.h0(new a0(h7Var));
        ViewGroup viewGroup = h7Var.F;
        if (viewGroup != null) {
            viewGroup.post(new b0(boolArr, h7Var, viewArr, lArr));
        }
    }

    public static final void c(com.tencent.mm.plugin.appbrand.page.h7 h7Var) {
        kotlin.jvm.internal.o.g(h7Var, "<this>");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandEntryPageFastLoadHelper", "tryHideEntryPage " + h7Var, null);
        SparseArray sparseArray = f72604c;
        Runnable runnable = (Runnable) sparseArray.get(h7Var.hashCode());
        if (runnable != null) {
            runnable.run();
        }
        sparseArray.put(h7Var.hashCode(), null);
    }

    public final ProgressBar a() {
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ProgressBar progressBar = new ProgressBar(new com.tencent.mm.ui.pb(context, R.style.f50310w9));
        Context context2 = progressBar.getContext();
        Object obj = u3.j.f369215a;
        progressBar.setIndeterminateDrawable(u3.e.b(context2, R.drawable.avi));
        return progressBar;
    }
}
