package nw3;

import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.cover.preview.SnsWeComImageBackPreview;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ SnsWeComImageBackPreview f314873d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(SnsWeComImageBackPreview snsWeComImageBackPreview) {
        super(0);
        this.f314873d = snsWeComImageBackPreview;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.preview.SnsWeComImageBackPreview$coverFoldImageView$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.preview.SnsWeComImageBackPreview$coverFoldImageView$2");
        ImageView imageView = (ImageView) this.f314873d.findViewById(R.id.cl2);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.preview.SnsWeComImageBackPreview$coverFoldImageView$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.preview.SnsWeComImageBackPreview$coverFoldImageView$2");
        return imageView;
    }
}
