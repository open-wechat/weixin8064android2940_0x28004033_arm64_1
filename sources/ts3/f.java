package ts3;

import android.view.MenuItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import di5.l;
import tw4.t4;

/* loaded from: classes.dex */
public final class f implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f366859d;

    public f(l lVar) {
        this.f366859d = lVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        SnsMethodCalculate.markStartTimeMs("onMMMenuItemSelected", "com.tencent.mm.plugin.sns.ad.landingpage.helper.download.DownloadDialogHelper$showRetentionDialogInner$sheet$1$2");
        if (menuItem != null) {
            m2.j("SnsAd.DownloadDialog", "the item id is " + menuItem.getItemId() + ", item content is " + ((Object) menuItem.getTitle()) + ", the index is " + i16, null);
            this.f366859d.invoke(Integer.valueOf(menuItem.getItemId()));
        }
        SnsMethodCalculate.markEndTimeMs("onMMMenuItemSelected", "com.tencent.mm.plugin.sns.ad.landingpage.helper.download.DownloadDialogHelper$showRetentionDialogInner$sheet$1$2");
    }
}
