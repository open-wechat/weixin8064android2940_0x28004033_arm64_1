package f94;

import android.view.View;
import com.tencent.mm.plugin.ting.widget.TingCategoryView;
import kotlin.jvm.internal.o;
import qa0.x;
import qa0.z;

/* loaded from: classes9.dex */
public final class j implements x {

    /* renamed from: a */
    public final /* synthetic */ TingCategoryView f227548a;

    public j(TingCategoryView tingCategoryView) {
        this.f227548a = tingCategoryView;
    }

    @Override // qa0.x
    public void a(z zVar) {
        TingCategoryView tingCategoryView = this.f227548a;
        if (zVar != null) {
            View view = tingCategoryView.f164892r;
            if (view != null) {
                view.setBackgroundColor(zVar.f334042a);
                return;
            } else {
                o.o("mTingCategoryPagCoverBg");
                throw null;
            }
        }
        View view2 = tingCategoryView.f164892r;
        if (view2 != null) {
            view2.setBackground(null);
        } else {
            o.o("mTingCategoryPagCoverBg");
            throw null;
        }
    }
}
