package p41;

import com.tencent.mm.plugin.appbrand.jsapi.media.p7;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;

/* loaded from: classes8.dex */
public class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f324177d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s f324178e;

    public q(s sVar, String str) {
        this.f324178e = sVar;
        this.f324177d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        String strE;
        try {
            strE = p7.e(this.f324177d);
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            m2.e("MicroMsg.AppBrandCameraView", "stopRecord, remux failed, callback with origin videoexp = %s", c4.c(e16));
            strE = null;
        }
        if (w6.k(strE)) {
            zc1.k0.b(new p(this, strE));
        } else {
            m2.j("MicroMsg.AppBrandCameraView", "compressed file not exist", null);
            this.f324178e.i(-1, "compressed file not exist", null, null);
        }
    }
}
