package ky2;

import com.tencent.mm.plugin.hp.tinker.TinkerPatchResultService;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes15.dex */
public class u extends com.tencent.matrix.lifecycle.h {

    /* renamed from: b, reason: collision with root package name */
    public static final ExecutorService f294572b = Executors.newSingleThreadExecutor(new u$$c());

    /* renamed from: a, reason: collision with root package name */
    public volatile w f294573a = null;

    public u(r rVar) {
    }

    @Override // com.tencent.matrix.lifecycle.h
    public void onEnterForeground() {
        f294572b.execute(new Runnable() { // from class: ky2.u$$b
            @Override // java.lang.Runnable
            public final void run() {
                u uVar = this.f294575d;
                uVar.getClass();
                m2.j("Tinker.TinkerPatchResultService", "async suicide: foreground in", null);
                w wVar = uVar.f294573a;
                uVar.f294573a = null;
                if (wVar != null) {
                    m2.j("Tinker.TinkerPatchResultService", "kill check executor %d", Integer.valueOf(wVar.hashCode()));
                    synchronized (wVar.f294579b) {
                        wVar.f294580c = false;
                        wVar.f294578a.shutdownNow();
                    }
                }
            }
        });
    }

    @Override // com.tencent.matrix.lifecycle.h
    public void onExitForeground() {
        f294572b.execute(new Runnable() { // from class: ky2.u$$a
            @Override // java.lang.Runnable
            public final void run() {
                u uVar = this.f294574d;
                uVar.getClass();
                m2.j("Tinker.TinkerPatchResultService", "async suicide: foreground out", null);
                if (TinkerPatchResultService.e() == 0) {
                    return;
                }
                w wVar = uVar.f294573a;
                if (wVar != null) {
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                    m2.s("Tinker.TinkerPatchResultService", "kill unexpected check executor %d", Integer.valueOf(wVar.hashCode()));
                    synchronized (wVar.f294579b) {
                        wVar.f294580c = false;
                        wVar.f294578a.shutdownNow();
                    }
                }
                w wVar2 = new w(null);
                uVar.f294573a = wVar2;
                m2.j("Tinker.TinkerPatchResultService", "start check executor %d", Integer.valueOf(wVar2.hashCode()));
                v vVar = new v(uVar, wVar2);
                synchronized (wVar2.f294579b) {
                    if (wVar2.f294580c) {
                        wVar2.f294578a.execute(vVar);
                    }
                }
            }
        });
    }
}
