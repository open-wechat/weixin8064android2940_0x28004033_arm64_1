package com.tencent.mm.plugin.fts;

/* loaded from: classes9.dex */
public class f implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ fs2.u f129206d;

    /* renamed from: e */
    public final /* synthetic */ g f129207e;

    public f(g gVar, fs2.u uVar) {
        this.f129207e = gVar;
        this.f129206d = uVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        es2.x xVar = (es2.x) this.f129207e.f129210o.get();
        if (xVar != null) {
            xVar.H0(this.f129206d);
        }
    }
}
