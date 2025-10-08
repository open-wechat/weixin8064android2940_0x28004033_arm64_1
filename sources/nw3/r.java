package nw3;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import oh5.f0;

/* loaded from: classes4.dex */
public final class r extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsVideoBackPreview f314906d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(SnsVideoBackPreview snsVideoBackPreview) {
        super(1);
        this.f314906d = snsVideoBackPreview;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview$1");
        Bitmap it = (Bitmap) obj;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview$1");
        kotlin.jvm.internal.o.g(it, "it");
        SnsVideoBackPreview.access$getFoldThumbView(this.f314906d).setImageBitmap(it);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview$1");
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview$1");
        return f0Var;
    }
}
