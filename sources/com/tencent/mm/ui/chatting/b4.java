package com.tencent.mm.ui.chatting;

import android.content.res.Resources;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class b4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ hx4.w f186849d;

    public b4(c4 c4Var, hx4.w wVar) {
        this.f186849d = wVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/ChattingExposeMode$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ((com.tencent.mm.ui.chatting.adapter.k) this.f186849d).S0((g73.a) view.getTag());
        ie0.a.h(this, "com/tencent/mm/ui/chatting/ChattingExposeMode$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
