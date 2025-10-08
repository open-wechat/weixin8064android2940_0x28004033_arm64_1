package com.tencent.mm.plugin.taskbar.ui;

/* loaded from: classes9.dex */
public class g0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f162709d;

    /* renamed from: e */
    public final /* synthetic */ z f162710e;

    public g0(z zVar, int i16) {
        this.f162710e = zVar;
        this.f162709d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        z zVar = this.f162710e;
        int bottom = zVar.f162857f.getBottom() - zVar.f162862m;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarAnimController", "closeHeader distance: %d, bottom: %d", Integer.valueOf(bottom), Integer.valueOf(zVar.f162857f.getBottom()));
        int i16 = zVar.f162854J ? 10 : 600;
        zVar.f162856e.smoothScrollBy(bottom, i16);
        zVar.F = !zVar.f162854J;
        zVar.f162854J = false;
        int i17 = zVar.I;
        if (i17 != 0) {
            zVar.I = 0;
        } else {
            i17 = this.f162709d;
        }
        zVar.i(false, false, i17, i16);
    }
}
