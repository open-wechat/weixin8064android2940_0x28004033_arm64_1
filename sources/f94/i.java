package f94;

import android.graphics.Bitmap;
import android.view.View;
import com.tencent.mm.plugin.ting.widget.TingCategoryView;
import com.tencent.mm.view.MMPAGView;
import kotlin.jvm.internal.o;
import qa0.v;
import wq4.b96;

/* loaded from: classes9.dex */
public final class i implements v {

    /* renamed from: a */
    public final /* synthetic */ TingCategoryView f227545a;

    /* renamed from: b */
    public final /* synthetic */ b96 f227546b;

    /* renamed from: c */
    public final /* synthetic */ MMPAGView f227547c;

    public i(TingCategoryView tingCategoryView, b96 b96Var, MMPAGView mMPAGView) {
        this.f227545a = tingCategoryView;
        this.f227546b = b96Var;
        this.f227547c = mMPAGView;
    }

    @Override // qa0.v
    public void a(String str, View view, Bitmap bitmap, boolean z16) {
        int i16 = TingCategoryView.f164880t;
        TingCategoryView tingCategoryView = this.f227545a;
        tingCategoryView.getClass();
        boolean z17 = (!z16 || bitmap == null || bitmap.isRecycled()) ? false : true;
        b96 b96Var = this.f227546b;
        if (b96Var.f395382g == 2) {
            MMPAGView mMPAGView = this.f227547c;
            if (z17) {
                tingCategoryView.f(mMPAGView, bitmap);
                String str2 = b96Var.f395381f;
                if (str2 == null) {
                    str2 = "";
                }
                tingCategoryView.e(str2, bitmap);
                return;
            }
            tingCategoryView.f(mMPAGView, bitmap);
            View view2 = tingCategoryView.f164892r;
            if (view2 != null) {
                view2.setBackground(null);
            } else {
                o.o("mTingCategoryPagCoverBg");
                throw null;
            }
        }
    }
}
