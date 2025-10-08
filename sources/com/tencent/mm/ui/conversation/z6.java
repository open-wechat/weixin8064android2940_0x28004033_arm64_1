package com.tencent.mm.ui.conversation;

import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class z6 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f195354d;

    /* renamed from: e */
    public final /* synthetic */ int f195355e;

    /* renamed from: f */
    public final /* synthetic */ b7 f195356f;

    public z6(b7 b7Var, int i16, int i17) {
        this.f195356f = b7Var;
        this.f195354d = i16;
        this.f195355e = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = this.f195354d;
        int i17 = this.f195355e;
        if (i16 != i17) {
            b7 b7Var = this.f195356f;
            if (b7Var.f194584f != i17) {
                return;
            }
            int firstVisiblePosition = b7Var.f194585g.f194433o.getFirstVisiblePosition();
            if (i16 == firstVisiblePosition && Math.abs(i17 - i16) > 2) {
                b7Var.f194585g.f194433o.setSelection(i17);
            } else if (Math.abs(firstVisiblePosition - i17) > 2) {
                ConversationListView conversationListView = b7Var.f194585g.f194433o;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                arrayList.add(Integer.valueOf(i17));
                Collections.reverse(arrayList);
                ie0.a.d(conversationListView, arrayList.toArray(), "com/tencent/mm/ui/conversation/MainUI$3$1", "run", "()V", "Undefined", "smoothScrollToPositionFromTop", "(II)V");
                conversationListView.smoothScrollToPositionFromTop(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
                ie0.a.f(conversationListView, "com/tencent/mm/ui/conversation/MainUI$3$1", "run", "()V", "Undefined", "smoothScrollToPositionFromTop", "(II)V");
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MainUI", "auto pos result:%d, %d, %d", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(firstVisiblePosition));
        }
    }
}
