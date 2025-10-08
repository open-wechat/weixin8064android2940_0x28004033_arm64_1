package dr0;

import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.shoot_composing.more_template.MoreTemplateFakeView;
import kotlin.jvm.internal.q;

/* loaded from: classes6.dex */
public final class e extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ MoreTemplateFakeView f215663d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(MoreTemplateFakeView moreTemplateFakeView) {
        super(0);
        this.f215663d = moreTemplateFakeView;
    }

    @Override // di5.a
    public Object invoke() {
        return this.f215663d.findViewById(R.id.mlv);
    }
}
