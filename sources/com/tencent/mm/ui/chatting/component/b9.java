package com.tencent.mm.ui.chatting.component;

import android.widget.ImageButton;
import com.tencent.mm.pluginsdk.ui.chat.ChatFooter;

/* loaded from: classes7.dex */
public class b9 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c9 f187041d;

    public b9(c9 c9Var) {
        this.f187041d = c9Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        ChatFooter chatFooter = this.f187041d.f187169d.f187257c.f187816e;
        ImageButton imageButton = chatFooter.f179777w;
        if (imageButton == null || imageButton.getVisibility() != 0) {
            return;
        }
        chatFooter.Q0(true);
    }
}
