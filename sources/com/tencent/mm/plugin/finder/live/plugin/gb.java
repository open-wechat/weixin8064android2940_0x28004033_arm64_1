package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes.dex */
public final class gb implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kb f106728d;

    public gb(kb kbVar) {
        this.f106728d = kbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kb kbVar = this.f106728d;
        kbVar.f3734d.animate().setListener(new fb(kbVar)).alpha(0.0f).start();
    }
}
