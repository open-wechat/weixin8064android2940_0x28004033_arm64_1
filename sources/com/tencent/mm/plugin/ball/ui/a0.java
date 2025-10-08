package com.tencent.mm.plugin.ball.ui;

/* loaded from: classes3.dex */
public class a0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fi1.b f87860d;

    public a0(fi1.b bVar) {
        this.f87860d = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        fi1.b bVar = this.f87860d;
        if (bVar != null) {
            bVar.a();
        }
    }
}
