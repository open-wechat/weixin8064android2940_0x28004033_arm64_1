package com.tencent.mm.ui;

/* loaded from: classes12.dex */
public class q1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseActivity f196371d;

    public q1(BaseActivity baseActivity) {
        this.f196371d = baseActivity;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f196371d.supportInvalidateOptionsMenu();
    }
}
