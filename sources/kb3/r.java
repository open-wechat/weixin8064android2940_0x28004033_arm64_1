package kb3;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.m2;
import com.tencent.mm.plugin.mv.ui.widget.MvTracksEditView;

/* loaded from: classes10.dex */
public final class r extends m2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MvTracksEditView f288244d;

    public r(MvTracksEditView mvTracksEditView) {
        this.f288244d = mvTracksEditView;
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, e3 state) {
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        int iT0 = parent.t0(view);
        MvTracksEditView mvTracksEditView = this.f288244d;
        mvTracksEditView.f143193g.getClass();
        int i16 = iT0 - 1;
        if (i16 >= 0 && i16 < mvTracksEditView.getTracks().size()) {
            if (i16 < mvTracksEditView.getTracks().size() - 1 || mvTracksEditView.getFillingWidth() > 0) {
                outRect.set(0, 0, mvTracksEditView.getSpaceSize(), 0);
            }
        }
    }
}
