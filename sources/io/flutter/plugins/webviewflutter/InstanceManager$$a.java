package io.flutter.plugins.webviewflutter;

/* loaded from: classes14.dex */
public final /* synthetic */ class InstanceManager$$a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ InstanceManager f271452d;

    public /* synthetic */ InstanceManager$$a(InstanceManager instanceManager) {
        this.f271452d = instanceManager;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f271452d.releaseAllFinalizedInstances();
    }
}
