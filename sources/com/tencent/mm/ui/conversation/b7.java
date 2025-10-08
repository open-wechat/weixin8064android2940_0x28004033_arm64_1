package com.tencent.mm.ui.conversation;

import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class b7 implements at4.a {

    /* renamed from: d, reason: collision with root package name */
    public long f194582d = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f194583e = -1;

    /* renamed from: f, reason: collision with root package name */
    public int f194584f = 0;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ MainUI f194585g;

    public b7(MainUI mainUI) {
        this.f194585g = mainUI;
    }

    public static void a(b7 b7Var, int i16) {
        MainUI mainUI = b7Var.f194585g;
        int firstVisiblePosition = mainUI.f194433o.getFirstVisiblePosition();
        ConversationListView conversationListView = mainUI.f194433o;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(conversationListView, arrayList.toArray(), "com/tencent/mm/ui/conversation/MainUI$3", "scrollToFromTop", "(I)V", "Undefined", "smoothScrollToPositionFromTop", "(II)V");
        conversationListView.smoothScrollToPositionFromTop(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
        ie0.a.f(conversationListView, "com/tencent/mm/ui/conversation/MainUI$3", "scrollToFromTop", "(I)V", "Undefined", "smoothScrollToPositionFromTop", "(II)V");
        b7Var.f194584f = i16;
        mainUI.f194433o.postOnAnimationDelayed(new z6(b7Var, firstVisiblePosition, i16), 250L);
    }

    @Override // at4.a
    public void onChanged(Object obj) {
        this.f194585g.f194433o.postDelayed(new a7(this, (Integer) obj), 100L);
    }
}
