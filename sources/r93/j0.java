package r93;

import com.tencent.mm.plugin.multitask.ui.uic.MultiTaskUIC;

/* loaded from: classes9.dex */
public final class j0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MultiTaskUIC f343593d;

    public j0(MultiTaskUIC multiTaskUIC) {
        this.f343593d = multiTaskUIC;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MultiTaskUIC multiTaskUIC = this.f343593d;
        q93.i iVar = multiTaskUIC.f141775f;
        if (iVar != null) {
            iVar.g("MultiTaskForSnapshotMinusScreen");
        }
        multiTaskUIC.G3(true);
    }
}
