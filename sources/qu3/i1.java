package qu3;

import android.text.TextUtils;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class i1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f340321d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.sns.storage.n f340322e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ImageView f340323f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f340324g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ImageView f340325h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f340326i;

    public i1(int i16, com.tencent.mm.plugin.sns.storage.n nVar, ImageView imageView, int i17, ImageView imageView2, int i18) {
        this.f340321d = i16;
        this.f340322e = nVar;
        this.f340323f = imageView;
        this.f340324g = i17;
        this.f340325h = imageView2;
        this.f340326i = i18;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.helper.FullCardCoverImageHelper$1");
        com.tencent.mm.plugin.sns.storage.n nVar = this.f340322e;
        int i16 = nVar.f156335i;
        try {
            boolean zIsEmpty = TextUtils.isEmpty(nVar.frontCoverUrl);
            int i17 = this.f340321d;
            ImageView imageView = this.f340323f;
            if (zIsEmpty) {
                SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.timeline.helper.FullCardCoverImageHelper");
                SnsMethodCalculate.markStartTimeMs("clearCover", "com.tencent.mm.plugin.sns.ad.timeline.helper.FullCardCoverImageHelper");
                imageView.setVisibility(4);
                imageView.setImageDrawable(null);
                imageView.setTag(R.id.n1z, "");
                SnsMethodCalculate.markEndTimeMs("clearCover", "com.tencent.mm.plugin.sns.ad.timeline.helper.FullCardCoverImageHelper");
                SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.timeline.helper.FullCardCoverImageHelper");
            } else {
                bv3.m.a(nVar.frontCoverUrl, imageView);
                int i18 = this.f340324g;
                if (i17 >= i18 && i18 > 0) {
                    j1.a(imageView);
                } else if (imageView.getVisibility() != 0) {
                    imageView.setVisibility(0);
                    imageView.hashCode();
                }
            }
            boolean zIsEmpty2 = TextUtils.isEmpty(nVar.endCoverUrl);
            ImageView imageView2 = this.f340325h;
            if (zIsEmpty2) {
                SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.timeline.helper.FullCardCoverImageHelper");
                SnsMethodCalculate.markStartTimeMs("clearCover", "com.tencent.mm.plugin.sns.ad.timeline.helper.FullCardCoverImageHelper");
                imageView2.setVisibility(4);
                imageView2.setImageDrawable(null);
                imageView2.setTag(R.id.n1z, "");
                SnsMethodCalculate.markEndTimeMs("clearCover", "com.tencent.mm.plugin.sns.ad.timeline.helper.FullCardCoverImageHelper");
                SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.timeline.helper.FullCardCoverImageHelper");
            } else {
                bv3.m.a(nVar.endCoverUrl, imageView2);
                if (i17 >= this.f340326i) {
                    j1.b(imageView2);
                } else if (imageView2.getVisibility() == 0) {
                    imageView2.setVisibility(4);
                    imageView2.hashCode();
                }
            }
        } catch (Exception e16) {
            m2.e("FullCardCoverImageHelper", "checkCoverImageState exp=" + e16.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.helper.FullCardCoverImageHelper$1");
    }
}
