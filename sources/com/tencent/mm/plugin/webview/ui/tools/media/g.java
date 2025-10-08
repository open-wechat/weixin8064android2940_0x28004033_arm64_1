package com.tencent.mm.plugin.webview.ui.tools.media;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;
import com.tencent.mm.pluginsdk.ui.tools.z8;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class g implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f175718d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MPVideoPlayFullScreenView f175719e;

    public g(Context context, MPVideoPlayFullScreenView mPVideoPlayFullScreenView) {
        this.f175718d = context;
        this.f175719e = mPVideoPlayFullScreenView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/media/MPVideoPlayFullScreenView$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Context context = this.f175718d;
        boolean z16 = context instanceof WebViewUI;
        MPVideoPlayFullScreenView mPVideoPlayFullScreenView = this.f175719e;
        if (!z16 || mPVideoPlayFullScreenView.f175666x == null) {
            m2.s(mPVideoPlayFullScreenView.f175648d, "should not be here", null);
        } else {
            if (z8.l()) {
                v0 v0Var = v0.f175767a;
                rn0.g1 g1Var = mPVideoPlayFullScreenView.f175666x;
                kotlin.jvm.internal.o.d(g1Var);
                v0Var.a(context, g1Var, 5);
            } else {
                n0 n0Var = ((WebViewUI) context).S2;
                rn0.g1 g1Var2 = mPVideoPlayFullScreenView.f175666x;
                n0Var.f175745a = g1Var2;
                j0 j0Var = j0.f175731a;
                kotlin.jvm.internal.o.d(g1Var2);
                String str = g1Var2.f399818h;
                rn0.g1 g1Var3 = mPVideoPlayFullScreenView.f175666x;
                kotlin.jvm.internal.o.d(g1Var3);
                String str2 = g1Var3.f399817g;
                rn0.g1 g1Var4 = mPVideoPlayFullScreenView.f175666x;
                kotlin.jvm.internal.o.d(g1Var4);
                j0Var.b(context, str, "", str2, g1Var4.f399814d, 2);
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(18589, 16, 3);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/media/MPVideoPlayFullScreenView$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
