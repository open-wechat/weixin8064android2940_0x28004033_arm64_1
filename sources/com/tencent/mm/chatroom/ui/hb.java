package com.tencent.mm.chatroom.ui;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public class hb implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ib f61280d;

    public hb(ib ibVar) {
        this.f61280d = ibVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f61280d.f61300d.f61394i = false;
        View view = this.f61280d.f61300d.f61396n.f61050g;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/chatroom/ui/SelectServiceNotifySenderUI$ServiceNotifyAdapter$1$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/chatroom/ui/SelectServiceNotifySenderUI$ServiceNotifyAdapter$1$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f61280d.f61300d.notifyDataSetChanged();
    }
}
