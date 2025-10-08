package com.tencent.mm.plugin.appbrand.appcache;

import android.widget.Toast;
import com.tencent.mm.R;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.plugin.appbrand.appcache.NotifyWxaCommLibUpdatedEvent;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import java.util.Objects;

/* loaded from: classes8.dex */
public class d5 implements ea {

    /* renamed from: a */
    public final /* synthetic */ boolean f71104a;

    /* renamed from: b */
    public final /* synthetic */ Runnable f71105b;

    /* renamed from: c */
    public final /* synthetic */ b5 f71106c;

    public d5(b5 b5Var, boolean z16, int i16, Runnable runnable) {
        this.f71106c = b5Var;
        this.f71104a = z16;
        this.f71105b = runnable;
    }

    @Override // k11.d
    public /* bridge */ /* synthetic */ void a(Object obj) {
    }

    @Override // k11.d
    public void c(String str, k11.c cVar, Object obj) throws InterruptedException {
        final ICommLibReader wxaCommLibRuntimeReader$PkgReader;
        fa faVar = (fa) obj;
        if (com.tencent.mm.plugin.appbrand.ui.d4.g() && com.tencent.mm.plugin.appbrand.ui.d4.b()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.PkgDownloadService", "ENABLE_COMM_LIB_DOWNLOAD_PKG_WEAKNET_MOCK", null);
            try {
                Thread.sleep(60000L);
            } catch (InterruptedException e16) {
                throw new RuntimeException(e16);
            }
        }
        if (!this.f71104a) {
            this.f71106c.f71072g = null;
        }
        if (k11.c.OK == cVar) {
            c7.a();
            try {
                Object objInvoke = new n7().invoke(IPCVoid.f64407d);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PkgDownloadService", "onPkgUpdateResult, IPC_ReadLib returns %s", objInvoke);
                if (objInvoke instanceof ICommLibReader) {
                    wxaCommLibRuntimeReader$PkgReader = (ICommLibReader) objInvoke;
                } else {
                    if (!(objInvoke instanceof WxaPkgWrappingInfo)) {
                        NotifyWxaCommLibUpdatedEvent.f(new NotifyWxaCommLibUpdatedEvent(new NotifyWxaCommLibUpdatedEvent.UpdateResult.Failed()));
                        Runnable runnable = this.f71105b;
                        if (runnable != null) {
                            runnable.run();
                            return;
                        }
                        return;
                    }
                    WxaPkgWrappingInfo wxaPkgWrappingInfo = (WxaPkgWrappingInfo) objInvoke;
                    wxaCommLibRuntimeReader$PkgReader = wxaPkgWrappingInfo.f71038f ? AssetReader.f71010m : new WxaCommLibRuntimeReader$PkgReader(wxaPkgWrappingInfo);
                }
                Objects.requireNonNull(wxaCommLibRuntimeReader$PkgReader);
                NotifyWxaCommLibUpdatedEvent.f(new NotifyWxaCommLibUpdatedEvent(new NotifyWxaCommLibUpdatedEvent.UpdateResult.Succeed(wxaCommLibRuntimeReader$PkgReader)));
                if (!this.f71104a && !this.f71106c.f71071f) {
                    ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.appcache.d5$$a
                        @Override // java.lang.Runnable
                        public final void run() {
                            Toast.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, com.tencent.mm.sdk.platformtools.a3.k(R.string.a0g, wxaCommLibRuntimeReader$PkgReader.c1()), 0).show();
                        }
                    });
                }
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.PkgDownloadService", "onPkgUpdateResult download(version: %d) succeed, publish get exception %s", Integer.valueOf(faVar.f71152b), e17);
            }
        } else {
            NotifyWxaCommLibUpdatedEvent.f(new NotifyWxaCommLibUpdatedEvent(new NotifyWxaCommLibUpdatedEvent.UpdateResult.Failed()));
            if (!this.f71104a && !this.f71106c.f71071f) {
                ((rd5.t0) rd5.t0.f344539d).B(new d5$$b());
            }
        }
        Runnable runnable2 = this.f71105b;
        if (runnable2 != null) {
            runnable2.run();
        }
    }
}
