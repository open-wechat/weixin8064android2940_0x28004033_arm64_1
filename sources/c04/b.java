package c04;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tencent.mm.plugin.sns.model.c2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.jvm.internal.o;
import wq4.q84;

/* loaded from: classes4.dex */
public final class b implements c2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q84 f18973a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ImageView f18974b;

    public b(q84 q84Var, ImageView imageView) {
        this.f18973a = q84Var;
        this.f18974b = imageView;
    }

    @Override // com.tencent.mm.plugin.sns.model.c2
    public final void a(Bitmap bitmap) {
        SnsMethodCalculate.markStartTimeMs("onImgDecodeFin", "com.tencent.mm.plugin.sns.ui.item.improve.loader.BizPicMsgCardHelper$updateCardView$1");
        String str = this.f18973a.f408099d;
        ImageView imageView = this.f18974b;
        if (!o.b(str, imageView.getTag())) {
            SnsMethodCalculate.markEndTimeMs("onImgDecodeFin", "com.tencent.mm.plugin.sns.ui.item.improve.loader.BizPicMsgCardHelper$updateCardView$1");
        } else {
            imageView.setImageBitmap(bitmap);
            SnsMethodCalculate.markEndTimeMs("onImgDecodeFin", "com.tencent.mm.plugin.sns.ui.item.improve.loader.BizPicMsgCardHelper$updateCardView$1");
        }
    }
}
