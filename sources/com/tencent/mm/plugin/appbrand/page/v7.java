package com.tencent.mm.plugin.appbrand.page;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class v7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f82065d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h7 f82066e;

    public v7(h7 h7Var, boolean z16) {
        this.f82066e = h7Var;
        this.f82065d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16 = this.f82065d;
        int i16 = z16 ? 0 : 4;
        h7 h7Var = this.f82066e;
        View viewFindViewById = h7Var.F1.U().findViewById(R.id.hqb);
        View viewFindViewById2 = h7Var.F1.U().findViewById(R.id.ham);
        if (viewFindViewById == null || viewFindViewById2 == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandPageViewWC", "setLiteGameCapsule widget visible(%b) but null", Boolean.valueOf(z16));
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/page/AppBrandPageViewWC$21", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/appbrand/page/AppBrandPageViewWC$21", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Integer.valueOf(i16));
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/appbrand/page/AppBrandPageViewWC$21", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/appbrand/page/AppBrandPageViewWC$21", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
