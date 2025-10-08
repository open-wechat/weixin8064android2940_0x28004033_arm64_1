package rv2;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.ui.lk;

/* loaded from: classes2.dex */
public class l0 extends androidx.recyclerview.widget.m2 {

    /* renamed from: d, reason: collision with root package name */
    public final int f349886d = lk.a(com.tencent.mm.sdk.platformtools.a3.f181960a, 4);

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect rect, View view, RecyclerView recyclerView, androidx.recyclerview.widget.e3 e3Var) {
        GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
        recyclerView.t0(view);
        GridLayoutManager.LayoutParams layoutParams = (GridLayoutManager.LayoutParams) view.getLayoutParams();
        int i16 = gridLayoutManager.f7537w;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameHaowanRecycleView", "getItemOffsets, spanSize = %d, spanCount = %d, index = %d", Integer.valueOf(layoutParams.f7542i), Integer.valueOf(i16), Integer.valueOf(layoutParams.f7541h));
        if (layoutParams.f7542i == i16) {
            rect.set(0, 0, 0, 0);
            return;
        }
        int i17 = layoutParams.f7541h;
        int i18 = this.f349886d;
        if (i17 == 0) {
            rect.set(i18 * 2, i18 / 2, i18 / 2, i18 / 2);
        } else {
            rect.set(i18 / 2, i18 / 2, i18 * 2, i18 / 2);
        }
    }
}
