package com.tencent.mm.pluginsdk.ui.chat;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class d0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatFooter f179964d;

    public d0(ChatFooter chatFooter) {
        this.f179964d = chatFooter;
    }

    @Override // java.lang.Runnable
    public void run() {
        View view = this.f179964d.f179708j4;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/chat/ChatFooter$102", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter$102", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
