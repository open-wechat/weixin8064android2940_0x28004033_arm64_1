package uy2;

import wk.w;

/* loaded from: classes13.dex */
public class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public w f376893d;

    public g(h hVar, w wVar) {
        this.f376893d = wVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        w wVar = this.f376893d;
        if (wVar != null) {
            wVar.l();
            this.f376893d = null;
        }
    }
}
