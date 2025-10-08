package com.tencent.mm.ui.chatting.component;

import com.tencent.mm.pluginsdk.ui.chat.ChatFooter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

/* loaded from: classes7.dex */
public class dj implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ej f187282d;

    public dj(ej ejVar) {
        this.f187282d = ejVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        cj cjVar = this.f187282d.f187348f;
        HashMap map = cj.f187201u;
        ChatFooter chatFooter = ((n8) ((hx4.k0) cjVar.f186947d.f315255c.a(hx4.k0.class))).f187816e;
        if (cjVar.f187207i || chatFooter.o0()) {
            cjVar.r0(cjVar.f187208m, 1, cjVar.q0(cjVar.f187205g));
            return;
        }
        if (cjVar.f187205g < 0) {
            cjVar.r0(cjVar.f187208m, 0, 0);
            return;
        }
        com.tencent.mm.storage.i8 item = ((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) cjVar.f186947d.f315255c.a(hx4.w.class))).getItem(cjVar.f187205g + 1);
        if (!cjVar.s0(item)) {
            cjVar.f187205g = -1;
            cjVar.r0(cjVar.f187208m, 0, 0);
            return;
        }
        cjVar.k0(item, cjVar.f187205g + 1, false);
        int i16 = cjVar.f187205g;
        if (!cjVar.f187206h || i16 == -1) {
            return;
        }
        nx4.c cVar = cjVar.f186947d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(cVar, arrayList.toArray(), "com/tencent/mm/ui/chatting/component/TranslateComponent", "scrollTo", "(I)V", "Undefined", "scrollToPosition", "(I)V");
        cVar.K(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(cVar, "com/tencent/mm/ui/chatting/component/TranslateComponent", "scrollTo", "(I)V", "Undefined", "scrollToPosition", "(I)V");
    }
}
