package com.tencent.mm.plugin.webview.ui.tools.media;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class h implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MPVideoPlayFullScreenView f175724d;

    public h(MPVideoPlayFullScreenView mPVideoPlayFullScreenView) {
        this.f175724d = mPVideoPlayFullScreenView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/media/MPVideoPlayFullScreenView$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = MPVideoPlayFullScreenView.f175646y0;
        MPVideoPlayFullScreenView mPVideoPlayFullScreenView = this.f175724d;
        if (mPVideoPlayFullScreenView.E) {
            com.tencent.xweb.o0 o0Var = mPVideoPlayFullScreenView.f175668y;
            if (o0Var != null) {
                o0Var.c();
            }
        } else {
            com.tencent.xweb.o0 o0Var2 = mPVideoPlayFullScreenView.f175668y;
            if (o0Var2 != null) {
                o0Var2.h();
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/media/MPVideoPlayFullScreenView$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
