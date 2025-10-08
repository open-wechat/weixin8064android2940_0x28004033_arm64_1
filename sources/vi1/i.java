package vi1;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.biz.scheme.BizComSchIntermediateUI;

/* loaded from: classes4.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizComSchIntermediateUI f382156d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(BizComSchIntermediateUI bizComSchIntermediateUI) {
        super(0);
        this.f382156d = bizComSchIntermediateUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f382156d.findViewById(R.id.ajr);
    }
}
