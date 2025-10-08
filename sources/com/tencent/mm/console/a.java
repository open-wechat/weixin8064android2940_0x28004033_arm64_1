package com.tencent.mm.console;

/* loaded from: classes9.dex */
public class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ w f61705d;

    public a(w wVar) {
        this.f61705d = wVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        co.a.makeText(this.f61705d.f61761d, "clear xlog success", 0).show();
    }
}
