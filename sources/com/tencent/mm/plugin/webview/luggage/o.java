package com.tencent.mm.plugin.webview.luggage;

/* loaded from: classes6.dex */
public class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f172551d;

    public o(r rVar) {
        this.f172551d = rVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        r rVar = this.f172551d;
        if (!rVar.f172576h || rVar.f172574f) {
            return;
        }
        int webScrollY = rVar.f172572d.getWebScrollY();
        r rVar2 = this.f172551d;
        if (rVar2.f172578m != webScrollY) {
            rVar2.f172578m = webScrollY;
            rVar2.post(new n(this));
            ((rd5.t0) rd5.t0.f344539d).j(this.f172551d.f172577i, 100L);
        }
    }
}
