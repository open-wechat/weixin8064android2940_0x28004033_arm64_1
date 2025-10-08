package f94;

import com.tencent.mm.R;
import com.tencent.mm.plugin.ting.widget.TingCategoryView;
import kotlin.jvm.internal.q;

/* loaded from: classes4.dex */
public final class e extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ TingCategoryView f227538d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(TingCategoryView tingCategoryView) {
        super(0);
        this.f227538d = tingCategoryView;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f227538d.getContext().getResources().getDimensionPixelSize(R.dimen.bl));
    }
}
