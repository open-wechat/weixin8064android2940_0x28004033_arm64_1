package com.tencent.mm.ui.chatting.component;

import android.view.View;
import com.tencent.mm.autogen.mmdata.rpt.TranslateMsgStruct;
import java.util.ArrayList;
import java.util.UUID;

/* loaded from: classes7.dex */
public final class uj implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kk f188223d;

    public uj(kk kkVar) {
        this.f188223d = kkVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String string;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/component/TranslateWhileWriteComponent$createChooseLanHalfDialog$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        kk kkVar = this.f188223d;
        ((com.tencent.mm.ui.widget.dialog.o3) ((oh5.n) kkVar.f187682p).getValue()).z();
        kkVar.r0(-1);
        String strV = kkVar.f186947d.v();
        TranslateMsgStruct translateMsgStruct = new TranslateMsgStruct();
        if (ha4.v.f260367a.length() == 0) {
            string = UUID.randomUUID().toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            ha4.v.f260367a = string;
        } else {
            string = ha4.v.f260367a;
        }
        translateMsgStruct.r(string);
        translateMsgStruct.f58429f = 2;
        translateMsgStruct.p("100");
        translateMsgStruct.q(strV);
        translateMsgStruct.k();
        kkVar.s0(true);
        ie0.a.h(this, "com/tencent/mm/ui/chatting/component/TranslateWhileWriteComponent$createChooseLanHalfDialog$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
