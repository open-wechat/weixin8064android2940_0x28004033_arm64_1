package com.tencent.mm.plugin.finder.live.widget;

/* loaded from: classes.dex */
public final class ut implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ku f113345d;

    public ut(ku kuVar) {
        this.f113345d = kuVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ku kuVar = this.f113345d;
        Object obj = kuVar.f111732d;
        i40.z zVar = obj instanceof i40.z ? (i40.z) obj : null;
        if (zVar != null) {
            zVar.U2(new tt(kuVar));
        }
    }
}
