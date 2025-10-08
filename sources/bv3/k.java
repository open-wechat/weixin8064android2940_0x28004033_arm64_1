package bv3;

import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes4.dex */
public class k implements com.tencent.mm.plugin.sns.model.h0 {

    /* renamed from: d, reason: collision with root package name */
    public final String f18305d;

    /* renamed from: e, reason: collision with root package name */
    public final String f18306e;

    /* renamed from: f, reason: collision with root package name */
    public final String f18307f;

    /* renamed from: g, reason: collision with root package name */
    public final mx3.e0 f18308g;

    public k(String str, String str2, String str3, mx3.e0 e0Var) {
        this.f18305d = str;
        this.f18308g = e0Var;
        this.f18306e = str2;
        this.f18307f = str3;
    }

    @Override // com.tencent.mm.plugin.sns.model.h0
    public void onImageFinish(String str, int i16, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onImageFinish", "com.tencent.mm.plugin.sns.ad.utils.AdCdnImageLoaderMM$CDNMediaDownloadListener");
        if (!x8.N0(str, this.f18305d) && str.equals(this.f18305d)) {
            m2.j("SnsAd.AdCdnImageLoaderMM", "onImageFinish, mediaId=" + str + ", isOk=" + z16, null);
            l4.Zb().w(this);
            if (this.f18308g == null) {
                SnsMethodCalculate.markEndTimeMs("onImageFinish", "com.tencent.mm.plugin.sns.ad.utils.AdCdnImageLoaderMM$CDNMediaDownloadListener");
                return;
            }
            ((rd5.t0) rd5.t0.f344539d).B(new j(this, z16));
            if (z16) {
                qu3.t.b(0, 0, 1, this.f18307f);
                or3.d.d("AdCdnImageLoaderMM", this.f18307f, this.f18306e);
            } else {
                qu3.t.b(1, 0, 1, this.f18307f);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onImageFinish", "com.tencent.mm.plugin.sns.ad.utils.AdCdnImageLoaderMM$CDNMediaDownloadListener");
    }

    @Override // com.tencent.mm.plugin.sns.model.h0
    public void onSetbg() {
        SnsMethodCalculate.markStartTimeMs("onSetbg", "com.tencent.mm.plugin.sns.ad.utils.AdCdnImageLoaderMM$CDNMediaDownloadListener");
        SnsMethodCalculate.markEndTimeMs("onSetbg", "com.tencent.mm.plugin.sns.ad.utils.AdCdnImageLoaderMM$CDNMediaDownloadListener");
    }

    @Override // com.tencent.mm.plugin.sns.model.h0
    public void onSightFinish(String str, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onSightFinish", "com.tencent.mm.plugin.sns.ad.utils.AdCdnImageLoaderMM$CDNMediaDownloadListener");
        String str2 = this.f18305d;
        if (!x8.N0(str, str2) && str.equals(str2)) {
            m2.j("SnsAd.AdCdnImageLoaderMM", "onSightFinish, mediaId=" + str + ", isOk=" + z16, null);
            l4.Zb().w(this);
        }
        SnsMethodCalculate.markEndTimeMs("onSightFinish", "com.tencent.mm.plugin.sns.ad.utils.AdCdnImageLoaderMM$CDNMediaDownloadListener");
    }

    @Override // com.tencent.mm.plugin.sns.model.h0
    public void onThumbFinish(String str) {
        SnsMethodCalculate.markStartTimeMs("onThumbFinish", "com.tencent.mm.plugin.sns.ad.utils.AdCdnImageLoaderMM$CDNMediaDownloadListener");
        String str2 = this.f18305d;
        if (!x8.N0(str, str2) && str.equals(str2)) {
            m2.j("SnsAd.AdCdnImageLoaderMM", "onThumbFinish, mediaId=".concat(str), null);
            l4.Zb().w(this);
        }
        SnsMethodCalculate.markEndTimeMs("onThumbFinish", "com.tencent.mm.plugin.sns.ad.utils.AdCdnImageLoaderMM$CDNMediaDownloadListener");
    }
}
