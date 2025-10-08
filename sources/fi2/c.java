package fi2;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.nearby.ui.special.view.FrameworkCircleAnimView;

/* loaded from: classes3.dex */
public final class c extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FrameworkCircleAnimView f229513d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(FrameworkCircleAnimView frameworkCircleAnimView) {
        super(0);
        this.f229513d = frameworkCircleAnimView;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f229513d.getContext().getResources().getColor(R.color.BW_100_Alpha_0_0_3));
    }
}
