package com.tencent.mm.ui.conversation;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class f5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o5 f194791d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ yp4.b f194792e;

    public f5(o5 o5Var, yp4.b bVar) {
        this.f194791d = o5Var;
        this.f194792e = bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/conversation/FolderHelper$initBanner$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        long jCurrentTimeMillis = System.currentTimeMillis();
        o5 o5Var = this.f194791d;
        if (jCurrentTimeMillis - o5Var.G < 1000) {
            ie0.a.h(this, "com/tencent/mm/ui/conversation/FolderHelper$initBanner$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        o5Var.G = jCurrentTimeMillis;
        if (this.f194792e.j()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FolderHelper", "fold banner clicked !", null);
            o5Var.w();
        }
        ie0.a.h(this, "com/tencent/mm/ui/conversation/FolderHelper$initBanner$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
