package com.tencent.mm.plugin.ball.ui;

/* loaded from: classes13.dex */
public class x implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ z f87955d;

    public x(z zVar) {
        this.f87955d = zVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        fi1.b bVar = this.f87955d.f87957a;
        if (bVar != null) {
            bVar.a();
        }
    }
}
