package pg3;

import com.tencent.mm.plugin.profile.ui.widget.SayHiItemView;
import hl.l2;
import kotlin.jvm.internal.q;

/* loaded from: classes13.dex */
public final class h extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ SayHiItemView f327111d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(SayHiItemView sayHiItemView) {
        super(0);
        this.f327111d = sayHiItemView;
    }

    @Override // di5.a
    public Object invoke() {
        return new l2(this.f327111d.getRootView());
    }
}
