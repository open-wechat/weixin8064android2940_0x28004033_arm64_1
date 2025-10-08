package oz2;

import com.tencent.mm.R;
import com.tencent.mm.plugin.label.ui.ContactLabelRecommendUI;
import com.tencent.mm.ui.widget.MMEditText;

/* loaded from: classes.dex */
public final class n2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ContactLabelRecommendUI f323377d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n2(ContactLabelRecommendUI contactLabelRecommendUI) {
        super(0);
        this.f323377d = contactLabelRecommendUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (MMEditText) this.f323377d.findViewById(R.id.so7);
    }
}
