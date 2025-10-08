package com.tencent.mm.chatroom.ui;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class sa implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ta f61528d;

    public sa(ta taVar) {
        this.f61528d = taVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f61528d.f61544d.f61103m = false;
        View view = this.f61528d.f61544d.f61105o.f61034h;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/chatroom/ui/SelectMemberUI$SelectMemberAdapter$1$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/chatroom/ui/SelectMemberUI$SelectMemberAdapter$1$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f61528d.f61544d.notifyDataSetChanged();
    }
}
