package n43;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public abstract class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public boolean f308688d;

    @Override // java.lang.Runnable
    public void run() {
        if (this.f308688d) {
            m2.e("MediaGallery.BottomBarOperationLayer", "SafeRunnable was removed, but still be executed.", null);
            return;
        }
        e eVar = (e) this;
        g gVar = eVar.f308678e;
        gVar.K("autoHideRunnable exec + " + eVar, new Object[0]);
        gVar.t();
    }
}
