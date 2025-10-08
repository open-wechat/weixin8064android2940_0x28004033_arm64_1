package hs1;

import android.content.Context;
import bv4.w;
import com.tencent.mm.sdk.platformtools.m2;
import hx.r1;
import rg0.j1;

@cv4.b
/* loaded from: classes9.dex */
public class g extends w implements com.tencent.mm.plugin.downloader.api.g {

    /* renamed from: d */
    public os1.b f264692d;

    /* renamed from: e */
    public long f264693e = 0;

    public r1 aa() {
        requireAccountInitialized();
        return this.f264692d;
    }

    public void da(boolean z16) {
        m2.j("MicroMsg.FileDownloaderService", "active: " + z16, null);
        if (z16 || (System.currentTimeMillis() - this.f264693e) / 1000 <= 1800) {
            return;
        }
        ot4.d.b(new f(this), "checkDownloadFile");
        this.f264693e = System.currentTimeMillis();
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        this.f264692d = new os1.b(j1.u().f345459f);
    }
}
