package ws0;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.vfs.q7;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.q;
import kotlinx.coroutines.r;

/* loaded from: classes6.dex */
public final class b implements CdnLogic.DownloadCallback {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f416838d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f416839e;

    public b(q qVar, String str) {
        this.f416838d = qVar;
        this.f416839e = str;
    }

    @Override // com.tencent.mars.cdn.CdnLogic.DownloadCallback
    public void onC2CDownloadCompleted(String str, CdnLogic.C2CDownloadResult c2CDownloadResult) {
        boolean z16 = false;
        if (c2CDownloadResult != null && c2CDownloadResult.errorCode == 0) {
            z16 = true;
        }
        q qVar = this.f416838d;
        if (!z16) {
            ((r) qVar).r("", null);
            return;
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(q7.b("maas_template_cover") + '/');
        char[] cArr = z2.f182641a;
        String strB = z2.b(this.f416839e.getBytes());
        o.f(strB, "getMD5String(...)");
        sb6.append(strB);
        ((r) qVar).r(sb6.toString(), null);
    }

    @Override // com.tencent.mars.cdn.CdnLogic.DownloadCallback
    public void onDownloadProgressChanged(String str, long j16, long j17, boolean z16) {
    }
}
