package com.tencent.mm.pluginsdk.ui.chat;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class b0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatFooter f179886d;

    public b0(ChatFooter chatFooter) {
        this.f179886d = chatFooter;
    }

    @Override // java.lang.Runnable
    public void run() {
        ChatFooter chatFooter = this.f179886d;
        View view = chatFooter.f179708j4;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/chat/ChatFooter$100", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter$100", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        chatFooter.f179712k4.setTextColor(chatFooter.getResources().getColor(R.color.UN_BW_0_Alpha_0_9));
        chatFooter.f179712k4.setText(chatFooter.getResources().getString(R.string.h8z));
        chatFooter.f179712k4.setTextSize(0, is4.a.f(chatFooter.getContext(), R.dimen.f36392r));
    }
}
