package com.tencent.mm.plugin.taskbar.ui;

import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;

/* loaded from: classes9.dex */
public class d0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ z f162683d;

    public d0(z zVar) {
        this.f162683d = zVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        z zVar = this.f162683d;
        zVar.f162862m = nk.a(zVar.f162855d) + nk.h(zVar.f162855d);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarAnimController", "[run] mScrollOffset:%d UIUtilsStatusBar:%d WeUIToolHelperStatusBar:%d", Integer.valueOf(zVar.f162862m), Integer.valueOf(oj.p(zVar.f162855d)), Integer.valueOf(nk.h(zVar.f162855d)));
    }
}
