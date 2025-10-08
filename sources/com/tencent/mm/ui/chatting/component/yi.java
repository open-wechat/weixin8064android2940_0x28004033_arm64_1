package com.tencent.mm.ui.chatting.component;

import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class yi implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f188388d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ bj f188389e;

    public yi(bj bjVar, int i16) {
        this.f188389e = bjVar;
        this.f188388d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        bj bjVar = this.f188389e;
        com.tencent.mm.ui.chatting.adapter.k kVar = (com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) bjVar.f186947d.f315255c.a(hx4.w.class));
        int i16 = this.f188388d;
        com.tencent.mm.storage.i8 item = kVar.getItem(i16);
        if (item != null) {
            if (((bj) ((hx4.y1) bjVar.f186947d.f315255c.a(hx4.y1.class))).k0(item.getMsgId())) {
                nx4.c cVar = bjVar.f186947d;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(i16));
                Collections.reverse(arrayList);
                ie0.a.d(cVar, arrayList.toArray(), "com/tencent/mm/ui/chatting/component/TransformComponent$3", "run", "()V", "Undefined", "scrollToPosition", "(I)V");
                cVar.K(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(cVar, "com/tencent/mm/ui/chatting/component/TransformComponent$3", "run", "()V", "Undefined", "scrollToPosition", "(I)V");
            }
            bjVar.f187149o = ((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) bjVar.f186947d.f315255c.a(hx4.w.class))).K0(i16);
        }
    }
}
