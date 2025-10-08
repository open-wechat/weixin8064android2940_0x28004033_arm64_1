package com.tencent.mm.plugin.sns.ui.item;

import android.graphics.Bitmap;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class j implements mx3.e0 {

    /* renamed from: a */
    public final /* synthetic */ m f159451a;

    public j(n nVar, m mVar) {
        this.f159451a = mVar;
    }

    @Override // mx3.e0
    public void b(String str) {
        Bitmap bitmapF;
        SnsMethodCalculate.markStartTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem$2");
        m2.j("MiroMsg.CardAdTimeLineItem", "download img %s", str);
        m mVar = this.f159451a;
        if (!x8.N0((String) mVar.O0.getTag(), str) && str.equals(mx3.t0.l("adId", (String) mVar.O0.getTag())) && (bitmapF = com.tencent.mm.sdk.platformtools.x.F(str, null)) != null) {
            View view = mVar.O0;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/item/CardAdTimeLineItem$2", "onDownloaded", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/item/CardAdTimeLineItem$2", "onDownloaded", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            mVar.P0.setImageBitmap(bitmapF);
            mVar.P0.setVisibility(0);
        }
        SnsMethodCalculate.markEndTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem$2");
    }

    @Override // mx3.e0
    public void c() {
        SnsMethodCalculate.markStartTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem$2");
        SnsMethodCalculate.markEndTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem$2");
    }

    @Override // mx3.e0
    public void d() {
        SnsMethodCalculate.markStartTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem$2");
        SnsMethodCalculate.markEndTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem$2");
    }
}
