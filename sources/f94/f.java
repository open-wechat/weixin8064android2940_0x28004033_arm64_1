package f94;

import com.tencent.mm.R;
import com.tencent.mm.plugin.ting.widget.TingCategoryView;
import kotlin.jvm.internal.q;

/* loaded from: classes4.dex */
public final class f extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ TingCategoryView f227539d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(TingCategoryView tingCategoryView) {
        super(0);
        this.f227539d = tingCategoryView;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f227539d.getContext().getResources().getDimensionPixelSize(R.dimen.c7));
    }
}
