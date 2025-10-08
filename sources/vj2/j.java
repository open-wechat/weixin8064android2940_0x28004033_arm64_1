package vj2;

import bv4.n0;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import js0.o7;
import ph5.b1;
import zj0.m0;

/* loaded from: classes6.dex */
public final class j implements CdnLogic.DownloadCallback {

    /* renamed from: d */
    public final /* synthetic */ hi3.o f383409d;

    /* renamed from: e */
    public final /* synthetic */ kotlinx.coroutines.q f383410e;

    /* renamed from: f */
    public final /* synthetic */ String f383411f;

    public j(hi3.o oVar, kotlinx.coroutines.q qVar, String str) {
        this.f383409d = oVar;
        this.f383410e = qVar;
        this.f383411f = str;
    }

    @Override // com.tencent.mars.cdn.CdnLogic.DownloadCallback
    public void onC2CDownloadCompleted(String str, CdnLogic.C2CDownloadResult c2CDownloadResult) {
        StringBuilder sb6 = new StringBuilder("[onC2CDownloadCompleted] templateId:");
        hi3.o oVar = this.f383409d;
        sb6.append(oVar.f261957b);
        sb6.append(" errorCode:");
        sb6.append(c2CDownloadResult != null ? Integer.valueOf(c2CDownloadResult.errorCode) : null);
        m2.j("ShootComposingTemplateManager", sb6.toString(), null);
        boolean z16 = c2CDownloadResult != null && c2CDownloadResult.errorCode == 0;
        kotlinx.coroutines.q qVar = this.f383410e;
        if (!z16) {
            u uVar = u.f383463a;
            ((o7) ((m0) n0.c(m0.class))).ga("mjpublisher_sc_download_template", oVar.f261957b, "Error", b1.d(new oh5.l(StateEvent.Name.ERROR_CODE, Integer.valueOf(c2CDownloadResult != null ? c2CDownloadResult.errorCode : 0))));
            ((kotlinx.coroutines.r) qVar).r(null, null);
            return;
        }
        u uVar2 = u.f383463a;
        String str2 = oVar.f261957b;
        m0 m0Var = (m0) n0.c(m0.class);
        kotlin.jvm.internal.o.d(m0Var);
        m0.Pf(m0Var, "mjpublisher_sc_download_template", str2, "Completed", null, 8, null);
        ((kotlinx.coroutines.r) qVar).r(this.f383411f, null);
    }

    @Override // com.tencent.mars.cdn.CdnLogic.DownloadCallback
    public void onDownloadProgressChanged(String str, long j16, long j17, boolean z16) {
    }
}
