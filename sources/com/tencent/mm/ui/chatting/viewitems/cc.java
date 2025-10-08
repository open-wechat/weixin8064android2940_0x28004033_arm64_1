package com.tencent.mm.ui.chatting.viewitems;

import android.widget.FrameLayout;

/* loaded from: classes7.dex */
public class cc implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ xb f190717d;

    public cc(dc dcVar, xb xbVar) {
        this.f190717d = xbVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        xb xbVar = this.f190717d;
        xbVar.f193029b.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        xbVar.f193035h.setLayoutParams(new FrameLayout.LayoutParams(xbVar.f193029b.getWidth(), xbVar.f193029b.getHeight()));
    }
}
