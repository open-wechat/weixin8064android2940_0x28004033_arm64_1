package com.tencent.mm.plugin.wepkg.model;

/* loaded from: classes6.dex */
public class g0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WepkgCrossProcessTask f178207d;

    public g0(WepkgCrossProcessTask wepkgCrossProcessTask) {
        this.f178207d = wepkgCrossProcessTask;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f178207d.w();
    }
}
