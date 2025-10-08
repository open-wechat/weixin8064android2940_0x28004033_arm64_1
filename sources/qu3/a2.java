package qu3;

import android.widget.ImageView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public class a2 extends b2 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f340247b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f340248c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(ImageView imageView, int i16, String str) {
        super(imageView);
        this.f340247b = i16;
        this.f340248c = str;
    }

    @Override // qu3.b2, mx3.e0
    public void b(String str) {
        SnsMethodCalculate.markStartTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimelineAdUserAvatarHelper$1");
        super.b(str);
        m2.j("AdUserAvatarHelper", "fillUserAvatarAsyncWithCdn: download is success, it is going to set image view", null);
        WeakReference weakReference = this.f340255a;
        if (weakReference != null) {
            ImageView imageView = (ImageView) weakReference.get();
            if (imageView != null) {
                mt3.m1.f306743c.d(imageView, str, this.f340247b);
            } else {
                m2.s("AdUserAvatarHelper", "fillUserAvatarAsyncWithCdn, imageViewRef released, url=" + this.f340248c, null);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimelineAdUserAvatarHelper$1");
    }

    @Override // qu3.b2, mx3.e0
    public void d() {
        SnsMethodCalculate.markStartTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimelineAdUserAvatarHelper$1");
        m2.s("AdUserAvatarHelper", "fillUserAvatarAsyncWithCdn: download has something error", null);
        SnsMethodCalculate.markEndTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimelineAdUserAvatarHelper$1");
    }
}
