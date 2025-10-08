package to0;

import android.content.Context;
import android.widget.FrameLayout;
import ao0.c0;
import ao0.g0;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;

/* loaded from: classes6.dex */
public final class c extends bp0.f {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel, com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.q
    public g0 b() {
        return new c0(false, 1, null);
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.q
    public void c(Context context, FrameLayout bodyContainerLayout) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(bodyContainerLayout, "bodyContainerLayout");
        ad.b(context).inflate(R.layout.dvb, bodyContainerLayout);
    }

    @Override // bp0.f
    public String getToolbarTitle() {
        String strB = js4.m.b(getContext(), R.string.mt7);
        kotlin.jvm.internal.o.f(strB, "safeGetString(...)");
        return strB;
    }
}
