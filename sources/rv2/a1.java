package rv2;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.game.media.GameLocalGalleryView;
import com.tencent.mm.ui.lk;

/* loaded from: classes2.dex */
public class a1 extends androidx.recyclerview.widget.m2 {

    /* renamed from: d */
    public final int f349736d = lk.a(com.tencent.mm.sdk.platformtools.a3.f181960a, 3);

    public a1(GameLocalGalleryView gameLocalGalleryView) {
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect rect, View view, RecyclerView recyclerView, androidx.recyclerview.widget.e3 e3Var) {
        GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
        GridLayoutManager.LayoutParams layoutParams = (GridLayoutManager.LayoutParams) view.getLayoutParams();
        int i16 = gridLayoutManager.f7537w;
        int iT0 = recyclerView.t0(view);
        int i17 = layoutParams.f7541h;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameLocalMediaView", "getItemOffsets, spanSize = %d, spanCount = %d, index = %d", Integer.valueOf(layoutParams.f7542i), Integer.valueOf(i16), Integer.valueOf(i17));
        int i18 = this.f349736d;
        if (iT0 < i16) {
            if (i17 == 0) {
                rect.set(0, 0, 0, 0);
                return;
            } else {
                rect.set(i18, 0, 0, 0);
                return;
            }
        }
        if (i17 == 0) {
            rect.set(0, i18, 0, 0);
        } else {
            rect.set(i18, i18, 0, 0);
        }
    }
}
