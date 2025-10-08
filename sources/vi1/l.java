package vi1;

import android.widget.Button;
import com.tencent.mm.R;
import com.tencent.mm.plugin.biz.scheme.BizComSchIntermediateUI;

/* loaded from: classes4.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizComSchIntermediateUI f382159d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(BizComSchIntermediateUI bizComSchIntermediateUI) {
        super(0);
        this.f382159d = bizComSchIntermediateUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (Button) this.f382159d.findViewById(R.id.ajv);
    }
}
