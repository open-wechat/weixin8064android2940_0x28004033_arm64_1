package ky2;

import com.tencent.mm.plugin.hp.tinker.TinkerPatchResultService;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes15.dex */
public class v implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final w f294576d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u f294577e;

    public v(u uVar, w wVar) {
        this.f294577e = uVar;
        this.f294576d = wVar;
    }

    @Override // java.lang.Runnable
    public void run() throws InterruptedException {
        m2.j("Tinker.TinkerPatchResultService", "start check can suicide or not, owner: %d", Integer.valueOf(this.f294576d.hashCode()));
        if (this.f294577e.f294573a == this.f294576d && TinkerPatchResultService.e() != 0) {
            try {
                Thread.sleep(5000L);
                w wVar = this.f294576d;
                synchronized (wVar.f294579b) {
                    if (wVar.f294580c) {
                        wVar.f294578a.execute(this);
                    }
                }
            } catch (InterruptedException e16) {
                m2.s("Tinker.TinkerPatchResultService", "suicide check thread is interrupted", e16);
            }
        }
    }
}
