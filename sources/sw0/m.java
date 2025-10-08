package sw0;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ tw0.b f359404d;

    public m(tw0.b bVar) {
        this.f359404d = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        tw0.b bVar = this.f359404d;
        if (bVar.f367409d) {
            m2.j("MicroMsg.SubscribeMsgStorageTaskManager", "task %s has cancelled", bVar.b());
        } else {
            bVar.run();
        }
    }
}
