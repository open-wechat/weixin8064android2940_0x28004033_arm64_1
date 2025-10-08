package com.tencent.mm.ui.chatting.component;

import android.view.View;
import com.tencent.mm.autogen.mmdata.rpt.TranslateMsgStruct;
import com.tencent.mm.pluginsdk.ui.chat.ChatFooter;
import java.util.ArrayList;
import java.util.UUID;

/* loaded from: classes7.dex */
public final class bk implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ kk f187151d;

    public bk(kk kkVar) {
        this.f187151d = kkVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String string;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/component/TranslateWhileWriteComponent$initUseLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        kk kkVar = this.f187151d;
        String strV = kkVar.f186947d.v();
        int length = kkVar.f187687u.length();
        LoadableTextView loadableTextView = kkVar.f187679m;
        if (loadableTextView == null) {
            kotlin.jvm.internal.o.o("resultTv");
            throw null;
        }
        int length2 = loadableTextView.getF123717i().toString().length();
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
        translateMsgStruct.p("6");
        translateMsgStruct.f58432i = length;
        translateMsgStruct.f58433j = length2;
        translateMsgStruct.f58435l = translateMsgStruct.b("TargetLanguage", strI0, true);
        translateMsgStruct.q(strV);
        translateMsgStruct.k();
        hx4.b2 b2Var = kkVar.f187674e;
        if (b2Var != null) {
            LoadableTextView loadableTextView2 = kkVar.f187679m;
            if (loadableTextView2 == null) {
                kotlin.jvm.internal.o.o("resultTv");
                throw null;
            }
            String string2 = loadableTextView2.getF123717i().toString();
            kkVar.f187686t = string2;
            ChatFooter chatFooter = ((com.tencent.mm.pluginsdk.ui.chat.u1) b2Var).f180261a;
            com.tencent.mm.pluginsdk.ui.chat.j4 j4Var = chatFooter.D2;
            if (j4Var != null) {
                ((y6) ((hx4.c0) j4Var.a().f315255c.a(hx4.c0.class))).s0(51);
            }
            chatFooter.f179719m.setText(string2);
            chatFooter.f179719m.setSelection(string2.length());
        }
        oj ojVar = kkVar.A;
        ojVar.getClass();
        com.tencent.mm.sdk.platformtools.r4.H(ojVar.f187909a.n0()).putInt(ojVar.a("useTrans"), 0);
        kkVar.q0(nj.f187856d);
        LoadableTextView loadableTextView3 = kkVar.f187679m;
        if (loadableTextView3 == null) {
            kotlin.jvm.internal.o.o("resultTv");
            throw null;
        }
        loadableTextView3.setOriginText("");
        ie0.a.h(this, "com/tencent/mm/ui/chatting/component/TranslateWhileWriteComponent$initUseLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
