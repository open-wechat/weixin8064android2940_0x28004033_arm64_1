package com.tencent.mm.ui.chatting;

import android.text.method.LinkMovementMethod;

/* loaded from: classes7.dex */
public class fd implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ gd f188543d;

    public fd(gd gdVar) {
        this.f188543d = gdVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f188543d.f189575d.f186690e.setMovementMethod(LinkMovementMethod.getInstance());
    }
}
