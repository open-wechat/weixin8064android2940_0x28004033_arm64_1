package c81;

import android.os.RemoteException;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class l implements vk4.r {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f20724a;

    public l(m mVar) {
        this.f20724a = mVar;
    }

    @Override // vk4.r
    public void a(String str) {
        m mVar = this.f20724a;
        try {
            if (mVar.f20652f != null) {
                mVar.f20729i = System.currentTimeMillis();
                mVar.f20652f.T7(str, new int[]{3}, 0, 0);
            } else {
                m2.j("MicroMsg.AppBrand.HTMLViewScanHelper", "viewCaptureCallback, invoker is null", null);
            }
        } catch (RemoteException unused) {
            m2.e("MicroMsg.AppBrand.HTMLViewScanHelper", "recog failed", null);
        }
    }
}
