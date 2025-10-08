package com.tencent.mm.ui.tools;

import android.os.Message;
import android.view.MotionEvent;

/* loaded from: classes13.dex */
public class f2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MotionEvent f197114d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g2 f197115e;

    public f2(g2 g2Var, MotionEvent motionEvent) {
        this.f197115e = g2Var;
        this.f197114d = motionEvent;
    }

    @Override // java.lang.Runnable
    public void run() {
        g2 g2Var = this.f197115e;
        if (g2Var.f197133d.f196803u) {
            Message message = new Message();
            message.what = 4661;
            message.obj = this.f197114d;
            g2Var.f197133d.f196805w.sendMessage(message);
            g2Var.f197133d.f196803u = false;
        }
    }
}
