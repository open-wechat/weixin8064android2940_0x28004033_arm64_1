package com.tencent.mm.ui;

import android.content.Intent;

/* loaded from: classes9.dex */
public class tf implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public int f196682d = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f196683e;

    /* renamed from: f, reason: collision with root package name */
    public int f196684f;

    /* renamed from: g, reason: collision with root package name */
    public Intent f196685g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ NewChattingTabUI f196686h;

    public tf(NewChattingTabUI newChattingTabUI, ff ffVar) {
        this.f196686h = newChattingTabUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zA = rg0.j1.a();
        NewChattingTabUI newChattingTabUI = this.f196686h;
        if (zA && newChattingTabUI.f185436a != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.NewChattingTabUI", "on post select image job, acc has ready, retry count %d", Integer.valueOf(this.f196682d));
            newChattingTabUI.r(newChattingTabUI.f185442g, null, false);
            com.tencent.mm.sdk.platformtools.x3.h(new sf(this));
        } else {
            if (this.f196682d >= 3) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LauncherUI.NewChattingTabUI", "on post select image job, match max retry count", null);
                return;
            }
            Object[] objArr = new Object[2];
            objArr[0] = Boolean.valueOf(newChattingTabUI.f185436a != null);
            objArr[1] = Integer.valueOf(this.f196682d);
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LauncherUI.NewChattingTabUI", "on post select image job, acc not ready or view init(%B), cur retry count %d", objArr);
            this.f196682d++;
            com.tencent.mm.sdk.platformtools.x3.i(this, 300L);
        }
    }

    public String toString() {
        return super.toString() + "|PostSelectImageJob";
    }
}
