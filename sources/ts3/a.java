package ts3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import di5.l;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes.dex */
public final class a extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f366854d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(l lVar) {
        super(1);
        this.f366854d = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.helper.download.DownloadDialogHelper$showDeletionConfirmDialog$1");
        int iIntValue = ((Number) obj).intValue();
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.helper.download.DownloadDialogHelper$showDeletionConfirmDialog$1");
        l lVar = this.f366854d;
        if (lVar != null) {
            lVar.invoke(Integer.valueOf(iIntValue));
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.helper.download.DownloadDialogHelper$showDeletionConfirmDialog$1");
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.helper.download.DownloadDialogHelper$showDeletionConfirmDialog$1");
        return f0Var;
    }
}
