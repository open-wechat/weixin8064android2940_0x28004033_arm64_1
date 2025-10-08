package com.tencent.mm.ui.chatting;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class k5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f189678d;

    public k5(View view) {
        this.f189678d = view;
    }

    @Override // java.lang.Runnable
    public void run() {
        View view = this.f189678d;
        Object tag = view.getTag(R.id.bpk);
        if (tag != null && !((Boolean) tag).booleanValue()) {
            View view2 = this.f189678d;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/ui/chatting/ChattingItemHelper$4", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/ui/chatting/ChattingItemHelper$4", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view3 = this.f189678d;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/ui/chatting/ChattingItemHelper$4", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/ui/chatting/ChattingItemHelper$4", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setTag(R.id.bpk, Boolean.TRUE);
    }
}
