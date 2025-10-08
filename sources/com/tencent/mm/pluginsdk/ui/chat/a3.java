package com.tencent.mm.pluginsdk.ui.chat;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class a3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q4 f179862d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ChatFooter f179863e;

    public a3(ChatFooter chatFooter, q4 q4Var) {
        this.f179863e = chatFooter;
        this.f179862d = q4Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        ChatFooter chatFooter = this.f179863e;
        chatFooter.f179734p.setBackgroundResource(R.drawable.ahj);
        chatFooter.f179734p.setText(R.string.azr);
        if (chatFooter.f179774v3) {
            int iOrdinal = this.f179862d.ordinal();
            if ((iOrdinal == 0 || iOrdinal == 5 || iOrdinal == 2 || iOrdinal == 3) && chatFooter.f179799z3 != null) {
                ChatFooter.o(chatFooter);
                return;
            }
            return;
        }
        tw4.d5 d5Var = chatFooter.f179778w1;
        if (d5Var != null) {
            d5Var.dismiss();
            tw4.d5 d5Var2 = chatFooter.f179738p3;
            if (d5Var2 != null) {
                d5Var2.getContentView().animate().alpha(0.0f).setDuration(300L).withEndAction(chatFooter.f179690f5).start();
            }
            chatFooter.f179785x1.setVisibility(0);
            View view = chatFooter.C1;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/chat/ChatFooter$69", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter$69", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = chatFooter.D1;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/pluginsdk/ui/chat/ChatFooter$69", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter$69", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view3 = chatFooter.B1;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/pluginsdk/ui/chat/ChatFooter$69", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter$69", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view4 = chatFooter.f179678d3;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/pluginsdk/ui/chat/ChatFooter$69", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter$69", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view5 = chatFooter.f179792y1;
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(0);
            Collections.reverse(arrayList5);
            ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/pluginsdk/ui/chat/ChatFooter$69", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter$69", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        chatFooter.getClass();
        chatFooter.getClass();
    }
}
