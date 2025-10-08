package dr0;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.shoot_composing.more_template.MoreTemplateFakeView;
import kotlin.jvm.internal.q;

/* loaded from: classes6.dex */
public final class a extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ MoreTemplateFakeView f215660d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(MoreTemplateFakeView moreTemplateFakeView) {
        super(0);
        this.f215660d = moreTemplateFakeView;
    }

    @Override // di5.a
    public Object invoke() {
        return (ConstraintLayout) this.f215660d.findViewById(R.id.jfh);
    }
}
