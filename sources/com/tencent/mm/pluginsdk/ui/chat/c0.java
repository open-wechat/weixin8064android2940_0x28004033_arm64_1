package com.tencent.mm.pluginsdk.ui.chat;

import com.tencent.mm.R;

/* loaded from: classes.dex */
public class c0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatFooter f179914d;

    public c0(ChatFooter chatFooter) {
        this.f179914d = chatFooter;
    }

    @Override // java.lang.Runnable
    public void run() {
        ChatFooter chatFooter = this.f179914d;
        chatFooter.f179712k4.setTextColor(chatFooter.getResources().getColor(R.color.adh));
        chatFooter.f179712k4.setText(chatFooter.getResources().getString(R.string.o1h));
        chatFooter.f179712k4.setTextSize(0, is4.a.f(chatFooter.getContext(), R.dimen.f36730iy));
    }
}
