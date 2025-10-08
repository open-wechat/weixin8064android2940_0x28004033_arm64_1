package com.tencent.mm.ui.chatting.component;

import android.view.View;
import com.tencent.mm.autogen.mmdata.rpt.TranslateMsgStruct;
import java.util.ArrayList;
import java.util.Map;
import java.util.UUID;

/* loaded from: classes7.dex */
public final class vj implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kk f188253d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gd f188254e;

    public vj(kk kkVar, gd gdVar) {
        this.f188253d = kkVar;
        this.f188254e = gdVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String string;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/component/TranslateWhileWriteComponent$createChooseLanRecyclerView$1$1$getItemConvert$1$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = this.f188254e.f187432d;
        Map map = kk.E;
        kk kkVar = this.f188253d;
        kkVar.r0(i16);
        String strV = kkVar.f186947d.v();
        String strI0 = kkVar.i0();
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
        translateMsgStruct.p(strI0);
        translateMsgStruct.q(strV);
        translateMsgStruct.k();
        ((com.tencent.mm.ui.widget.dialog.o3) ((oh5.n) kkVar.f187682p).getValue()).z();
        ie0.a.h(this, "com/tencent/mm/ui/chatting/component/TranslateWhileWriteComponent$createChooseLanRecyclerView$1$1$getItemConvert$1$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
