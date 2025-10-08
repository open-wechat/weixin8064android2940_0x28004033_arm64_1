package com.tencent.mm.pluginsdk.ui.chat;

import android.view.View;
import android.widget.PopupWindow;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class w2 implements PopupWindow.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatFooter f180289d;

    public w2(ChatFooter chatFooter) {
        this.f180289d = chatFooter;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        View contentView = this.f180289d.f179738p3.getContentView();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(0.0f));
        Collections.reverse(arrayList);
        ie0.a.d(contentView, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/chat/ChatFooter$65", "onDismiss", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        contentView.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(contentView, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter$65", "onDismiss", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }
}
