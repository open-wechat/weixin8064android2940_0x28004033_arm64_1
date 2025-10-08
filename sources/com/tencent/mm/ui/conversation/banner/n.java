package com.tencent.mm.ui.conversation.banner;

import android.view.View;
import java.util.ArrayList;
import nt0.n8;

/* loaded from: classes7.dex */
public class n implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ m f194653d;

    public n(m mVar) {
        this.f194653d = mVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/conversation/banner/ChattingSecurityBanner$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m mVar = this.f194653d;
        mVar.n();
        n8.b().p().b(mVar.f194644m);
        n8.b().p().b(mVar.f194645n);
        ie0.a.h(this, "com/tencent/mm/ui/conversation/banner/ChattingSecurityBanner$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
