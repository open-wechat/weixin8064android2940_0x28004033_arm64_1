package vi1;

import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.biz.scheme.BizComSchIntermediateUI;

/* loaded from: classes4.dex */
public final class k extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizComSchIntermediateUI f382158d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(BizComSchIntermediateUI bizComSchIntermediateUI) {
        super(0);
        this.f382158d = bizComSchIntermediateUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (ImageView) this.f382158d.findViewById(R.id.ajx);
    }
}
