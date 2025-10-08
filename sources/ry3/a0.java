package ry3;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class a0 implements mx3.e0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d0 f350677a;

    public a0(d0 d0Var) {
        this.f350677a = d0Var;
    }

    @Override // mx3.e0
    public void b(String str) {
        Bitmap bitmapF;
        SnsMethodCalculate.markStartTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ui.detail.item.CardAdDetailItem$5");
        if (!x8.K0(str) && (bitmapF = com.tencent.mm.sdk.platformtools.x.F(str, null)) != null) {
            d0 d0Var = this.f350677a;
            View view = d0Var.A;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/detail/item/CardAdDetailItem$5", "onDownloaded", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/detail/item/CardAdDetailItem$5", "onDownloaded", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ImageView imageView = (ImageView) d0Var.A.findViewById(R.id.n1w);
            imageView.setImageBitmap(bitmapF);
            imageView.setVisibility(0);
        }
        SnsMethodCalculate.markEndTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ui.detail.item.CardAdDetailItem$5");
    }

    @Override // mx3.e0
    public void c() {
        SnsMethodCalculate.markStartTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ui.detail.item.CardAdDetailItem$5");
        SnsMethodCalculate.markEndTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ui.detail.item.CardAdDetailItem$5");
    }

    @Override // mx3.e0
    public void d() {
        SnsMethodCalculate.markStartTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ui.detail.item.CardAdDetailItem$5");
        SnsMethodCalculate.markEndTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ui.detail.item.CardAdDetailItem$5");
    }
}
