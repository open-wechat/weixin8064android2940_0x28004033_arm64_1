package com.tencent.mm.ui.conversation;

import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.taskbar.ui.TaskBarContainer;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public class b3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Configuration f194551d;

    /* renamed from: e */
    public final /* synthetic */ ConversationListView f194552e;

    public b3(ConversationListView conversationListView, Configuration configuration) {
        this.f194552e = conversationListView;
        this.f194551d = configuration;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        ConversationListView conversationListView = this.f194552e;
        Resources resources = conversationListView.getResources();
        if (oj.A() && (resources instanceof js4.i)) {
            ((js4.i) conversationListView.getResources()).i(this.f194551d);
            int i16 = ConversationListView.f194369x0;
            conversationListView.h(true);
            conversationListView.f();
        }
        if (oj.C()) {
            int color = conversationListView.getResources().getColor(R.color.j7);
            int color2 = conversationListView.getResources().getColor(R.color.by);
            int i17 = ConversationListView.f194369x0;
            conversationListView.x(1.0f, color, color2);
        } else {
            int color3 = conversationListView.getResources().getColor(R.color.a07);
            int color4 = conversationListView.getResources().getColor(R.color.bx);
            int i18 = ConversationListView.f194369x0;
            conversationListView.x(1.0f, color3, color4);
        }
        com.tencent.mm.plugin.taskbar.ui.r rVar = conversationListView.f194377m;
        if (rVar != null) {
            com.tencent.mm.plugin.taskbar.ui.z zVar = (com.tencent.mm.plugin.taskbar.ui.z) rVar;
            zVar.U = zVar.f162855d.getResources().getColor(R.color.a);
        }
        com.tencent.mm.plugin.taskbar.ui.s sVar = conversationListView.f194376i;
        if (sVar != null) {
            ((TaskBarContainer) sVar).g();
        }
        conversationListView.setSelection(1);
        int childCount = conversationListView.getChildCount();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationListView", "resetListAlpha first: %d, last: %d", 1, Integer.valueOf(childCount));
        for (int i19 = 1; i19 <= childCount; i19++) {
            View childAt = conversationListView.getChildAt(i19);
            if (childAt != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Float.valueOf(1.0f));
                Collections.reverse(arrayList);
                ie0.a.d(childAt, arrayList.toArray(), "com/tencent/mm/ui/conversation/ConversationListView", "resetListAlpha", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                childAt.setAlpha(((Float) arrayList.get(0)).floatValue());
                ie0.a.f(childAt, "com/tencent/mm/ui/conversation/ConversationListView", "resetListAlpha", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            }
        }
    }
}
