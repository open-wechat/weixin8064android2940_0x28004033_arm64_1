package qu3;

import android.text.TextUtils;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public abstract class c2 {
    public static void a(ImageView imageView, String str, int i16) {
        SnsMethodCalculate.markStartTimeMs("fillUserAvatarAsyncWithCdn", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimelineAdUserAvatarHelper");
        try {
            b(imageView, str, i16);
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("fillUserAvatarAsyncWithCdn", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimelineAdUserAvatarHelper");
    }

    public static void b(ImageView imageView, String str, int i16) {
        SnsMethodCalculate.markStartTimeMs("fillUserAvatarAsyncWithCdnInternal", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimelineAdUserAvatarHelper");
        if (imageView == null || TextUtils.isEmpty(str)) {
            m2.s("AdUserAvatarHelper", "fillUserAvatarAsyncWithCdn: the avatar url is empty or image view is empty", null);
            SnsMethodCalculate.markEndTimeMs("fillUserAvatarAsyncWithCdnInternal", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimelineAdUserAvatarHelper");
            return;
        }
        imageView.toString();
        if (str.equalsIgnoreCase((String) bv3.y0.d(imageView, R.id.nae))) {
            mx3.t0.d("adId", str, new a2(imageView, i16, str));
            SnsMethodCalculate.markEndTimeMs("fillUserAvatarAsyncWithCdnInternal", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimelineAdUserAvatarHelper");
        } else {
            m2.s("AdUserAvatarHelper", "fillUserAvatarAsyncWithCdn: the input avatarUrl is not same as the tag url in the ImageView", null);
            SnsMethodCalculate.markEndTimeMs("fillUserAvatarAsyncWithCdnInternal", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimelineAdUserAvatarHelper");
        }
    }

    public static void c(ImageView imageView, String str, int i16) {
        SnsMethodCalculate.markStartTimeMs("fillUserAvatarWhenFileExisted", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimelineAdUserAvatarHelper");
        try {
            mt3.m1.f306743c.d(imageView, str, i16);
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("fillUserAvatarWhenFileExisted", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimelineAdUserAvatarHelper");
    }

    public static boolean d() {
        SnsMethodCalculate.markStartTimeMs("useCdnDownloadUserAvatar", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimelineAdUserAvatarHelper");
        try {
            int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_ad_timeline_use_cdn_download_user_avatar, 1);
            m2.j("AdUserAvatarHelper", "useCdnDownloadUserAvatar value is " + iSa, null);
            boolean z16 = iSa > 0;
            SnsMethodCalculate.markEndTimeMs("useCdnDownloadUserAvatar", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimelineAdUserAvatarHelper");
            return z16;
        } catch (Throwable unused) {
            SnsMethodCalculate.markEndTimeMs("useCdnDownloadUserAvatar", "com.tencent.mm.plugin.sns.ad.timeline.helper.TimelineAdUserAvatarHelper");
            return false;
        }
    }
}
