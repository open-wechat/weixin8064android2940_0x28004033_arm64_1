package com.tencent.mm.pluginsdk.ui.chat;

import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes7.dex */
public class o2 implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatFooter f180151d;

    public o2(ChatFooter chatFooter) {
        this.f180151d = chatFooter;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/chat/ChatFooter$58", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        ChatFooter chatFooter = this.f180151d;
        if (chatFooter.f179776v5) {
            chatFooter.f179776v5 = false;
            com.tencent.mm.plugin.transvoice.model.e eVar = chatFooter.f179746q5;
            if (eVar != null) {
                eVar.b(false, true);
            }
            chatFooter.f179764t5.d();
            chatFooter.D3.setText((CharSequence) ((HashMap) chatFooter.f179713k5).get(Integer.valueOf(chatFooter.f179782w5)));
            com.tencent.mm.plugin.transvoice.model.g gVar = chatFooter.f179744q3;
            gVar.f165421s = 0;
            gVar.f165417o = System.currentTimeMillis();
            chatFooter.f179740p5 = false;
        }
        chatFooter.f179744q3.f165423u = 1;
        ie0.a.i(false, this, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter$58", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
