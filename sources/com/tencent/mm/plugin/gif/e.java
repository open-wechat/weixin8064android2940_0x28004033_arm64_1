package com.tencent.mm.plugin.gif;

/* loaded from: classes14.dex */
public class e implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ k f133664d;

    public e(k kVar) {
        this.f133664d = kVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        x xVar = this.f133664d.F;
        if (xVar != null) {
            xVar.onAnimationEnd();
        }
    }
}
