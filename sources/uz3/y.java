package uz3;

import com.tencent.mm.plugin.sns.ui.item.q0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class y implements mx3.e0 {

    /* renamed from: a */
    public final String f377162a;

    /* renamed from: b */
    public final /* synthetic */ q0 f377163b;

    public y(q0 q0Var) {
        this.f377163b = q0Var;
        this.f377162a = q0Var.f159496c;
    }

    @Override // mx3.e0
    public void b(String str) {
        SnsMethodCalculate.markStartTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ui.item.SphereCardAdTimeLineItem$4$1");
        m2.j("MicroMsg.SphereImageView.SphereCardAdTimeLineItem", "onDownloaded thumb, path=" + str, null);
        q0 q0Var = this.f377163b;
        com.tencent.mm.plugin.sns.storage.p pVar = q0Var.f159497d.f159505u;
        String str2 = pVar != null ? pVar.f156362h : "";
        String str3 = this.f377162a;
        if (str3 == null || !str3.equals(str2)) {
            m2.e("MicroMsg.SphereImageView.SphereCardAdTimeLineItem", "onDownloaded, url != nowUrl", null);
        } else if (q0Var.f159495b.Q0.getVisibility() == 0) {
            try {
                q0Var.f159495b.Q0.setImageBitmap(com.tencent.mm.graphics.e.c(str));
            } catch (Throwable th6) {
                m2.e("MicroMsg.SphereImageView.SphereCardAdTimeLineItem", "onDownloaded thumb exp:" + th6.toString(), null);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ui.item.SphereCardAdTimeLineItem$4$1");
    }

    @Override // mx3.e0
    public void c() {
        SnsMethodCalculate.markStartTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ui.item.SphereCardAdTimeLineItem$4$1");
        SnsMethodCalculate.markEndTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ui.item.SphereCardAdTimeLineItem$4$1");
    }

    @Override // mx3.e0
    public void d() {
        SnsMethodCalculate.markStartTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ui.item.SphereCardAdTimeLineItem$4$1");
        m2.e("MicroMsg.SphereImageView.SphereCardAdTimeLineItem", "onDownloadError thumb", null);
        SnsMethodCalculate.markEndTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ui.item.SphereCardAdTimeLineItem$4$1");
    }
}
