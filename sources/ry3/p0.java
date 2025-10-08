package ry3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class p0 implements mx3.e0 {

    /* renamed from: a */
    public final /* synthetic */ q0 f350768a;

    public p0(q0 q0Var) {
        this.f350768a = q0Var;
    }

    @Override // mx3.e0
    public void b(String str) {
        SnsMethodCalculate.markStartTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ui.detail.item.SphereCardAdDetailItem$1$1");
        m2.j("MicroMsg.SphereImageView.SphereCardAdDetailItem", "onDownloaded thumb, path=" + str, null);
        q0 q0Var = this.f350768a;
        if (v0.l(q0Var.f350771c).getVisibility() == 0) {
            try {
                v0.l(q0Var.f350771c).setImageBitmap(com.tencent.mm.graphics.e.c(str));
            } catch (Throwable th6) {
                m2.e("MicroMsg.SphereImageView.SphereCardAdDetailItem", "onDownloaded thumb exp:" + th6.toString(), null);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ui.detail.item.SphereCardAdDetailItem$1$1");
    }

    @Override // mx3.e0
    public void c() {
        SnsMethodCalculate.markStartTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ui.detail.item.SphereCardAdDetailItem$1$1");
        SnsMethodCalculate.markEndTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ui.detail.item.SphereCardAdDetailItem$1$1");
    }

    @Override // mx3.e0
    public void d() {
        SnsMethodCalculate.markStartTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ui.detail.item.SphereCardAdDetailItem$1$1");
        m2.e("MicroMsg.SphereImageView.SphereCardAdDetailItem", "onDownloadError thumb", null);
        SnsMethodCalculate.markEndTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ui.detail.item.SphereCardAdDetailItem$1$1");
    }
}
