package dr0;

import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.shoot_composing.more_template.MoreTemplateFakeView;
import kotlin.jvm.internal.q;

/* loaded from: classes6.dex */
public final class c extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ MoreTemplateFakeView f215662d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(MoreTemplateFakeView moreTemplateFakeView) {
        super(0);
        this.f215662d = moreTemplateFakeView;
    }

    @Override // di5.a
    public Object invoke() {
        return (ImageView) this.f215662d.findViewById(R.id.mls);
    }
}
