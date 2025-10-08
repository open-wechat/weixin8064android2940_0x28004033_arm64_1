package com.tencent.mm.ui.chatting.component;

import android.app.Activity;
import android.content.Intent;
import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.autogen.mmdata.rpt.TranslateMsgStruct;
import com.tencent.mm.pluginsdk.ui.chat.ChatFooter;
import com.tencent.mm.ui.chatting.TextPreviewUI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.UUID;

/* loaded from: classes7.dex */
public final class zj extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ kk f188423d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zj(kk kkVar) {
        super(2);
        this.f188423d = kkVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        String string;
        View view = (View) obj;
        MotionEvent event = (MotionEvent) obj2;
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(event, "event");
        kk kkVar = this.f188423d;
        LoadableTextView loadableTextView = kkVar.f187679m;
        if (loadableTextView == null) {
            kotlin.jvm.internal.o.o("resultTv");
            throw null;
        }
        String f186927n = loadableTextView.getF186927n();
        Intent intent = new Intent(kkVar.f186947d.g(), (Class<?>) TextPreviewUI.class);
        intent.addFlags(67108864);
        intent.putExtra("key_chat_text", f186927n);
        intent.putExtra("key_chat_preview_hide_toolbar", true);
        Activity activityG = kkVar.f186947d.g();
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(activityG, arrayList.toArray(), "com/tencent/mm/ui/chatting/component/TranslateWhileWriteComponent", "startPreviewUI", "(Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        activityG.startActivity((Intent) arrayList.get(0));
        ie0.a.f(activityG, "com/tencent/mm/ui/chatting/component/TranslateWhileWriteComponent", "startPreviewUI", "(Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        tw4.f.h(kkVar.f186947d.g());
        kkVar.f187690x = true;
        ChatFooter chatFooter = ((n8) ((hx4.k0) kkVar.f186947d.f315255c.a(hx4.k0.class))).f187816e;
        Boolean bool = Boolean.TRUE;
        chatFooter.setIgnoreScroll(bool);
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
        translateMsgStruct.p("5");
        translateMsgStruct.q(strV);
        translateMsgStruct.k();
        return bool;
    }
}
