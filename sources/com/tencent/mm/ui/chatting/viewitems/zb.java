package com.tencent.mm.ui.chatting.viewitems;

import android.widget.FrameLayout;

/* loaded from: classes7.dex */
public class zb implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ xb f193185d;

    public zb(yb ybVar, xb xbVar) {
        this.f193185d = xbVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        xb xbVar = this.f193185d;
        xbVar.f193029b.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        xbVar.f193035h.setLayoutParams(new FrameLayout.LayoutParams(xbVar.f193029b.getWidth(), xbVar.f193029b.getHeight()));
    }
}
