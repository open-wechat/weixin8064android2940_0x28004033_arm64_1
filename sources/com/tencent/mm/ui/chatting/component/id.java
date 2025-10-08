package com.tencent.mm.ui.chatting.component;

import android.widget.ImageButton;
import com.tencent.mm.pluginsdk.ui.chat.ChatFooter;
import com.tencent.mm.ui.widget.imageview.WeImageButton;

/* loaded from: classes7.dex */
public class id implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ jd f187542d;

    public id(jd jdVar) {
        this.f187542d = jdVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        nx4.c cVar = this.f187542d.f186947d;
        if (cVar != null) {
            n8 n8Var = (n8) ((hx4.k0) cVar.f315255c.a(hx4.k0.class));
            n8Var.f187816e.setLbsMode(false);
            ChatFooter chatFooter = n8Var.f187816e;
            chatFooter.J1 = false;
            chatFooter.m0();
            ChatFooter chatFooter2 = n8Var.f187816e;
            chatFooter2.L1 = false;
            ImageButton imageButton = chatFooter2.f179777w;
            if (imageButton != null) {
                imageButton.setVisibility(0);
            }
            chatFooter2.Q0(true);
            WeImageButton weImageButton = n8Var.f187816e.f179741q;
            if (weImageButton != null) {
                weImageButton.setVisibility(0);
            }
        }
    }
}
