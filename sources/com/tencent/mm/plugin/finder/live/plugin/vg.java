package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes.dex */
public final class vg implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ yg f108701d;

    public vg(yg ygVar) {
        this.f108701d = ygVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        yg ygVar = this.f108701d;
        if (ygVar.Z0()) {
            return;
        }
        yg.s1(ygVar);
    }
}
