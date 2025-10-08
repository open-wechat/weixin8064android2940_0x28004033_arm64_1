package com.tencent.mm.plugin.webview.ui.tools.media;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class f implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MPVideoPlayFullScreenView f175712d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f175713e;

    public f(MPVideoPlayFullScreenView mPVideoPlayFullScreenView, Context context) {
        this.f175712d = mPVideoPlayFullScreenView;
        this.f175713e = context;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/media/MPVideoPlayFullScreenView$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        rn0.g1 g1Var = this.f175712d.f175666x;
        if (g1Var != null) {
            v0.f175767a.a(this.f175713e, g1Var, 4);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/media/MPVideoPlayFullScreenView$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
