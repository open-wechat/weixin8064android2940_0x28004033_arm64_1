package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import android.widget.ProgressBar;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public abstract class vo {
    public abstract void a(g0 g0Var, com.tencent.mm.ui.chatting.adapter.q qVar, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, String str);

    public void b(g0 g0Var, com.tencent.mm.ui.chatting.adapter.q qVar, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, String str) {
        wo woVar = (wo) g0Var;
        View view = woVar.f192989d;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemSys$ChattingItemSysInterface", "fillingExtraParts", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/adapter/IChatHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/chatting/viewitems/ChattingItemSys$ChattingItemSysInterface", "fillingExtraParts", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder;Lcom/tencent/mm/ui/chatting/adapter/IChatHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        ProgressBar progressBar = woVar.uploadingPB;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
    }
}
