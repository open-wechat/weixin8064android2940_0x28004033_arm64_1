package com.tencent.mm.ui.tools;

/* loaded from: classes3.dex */
public class ya implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ za f197534d;

    public ya(za zaVar) {
        this.f197534d = zaVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        za zaVar = this.f197534d;
        zaVar.f197572a.finish();
        zaVar.f197572a.overridePendingTransition(0, 0);
    }
}
