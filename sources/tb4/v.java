package tb4;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class v extends androidx.recyclerview.widget.m2 {

    /* renamed from: d, reason: collision with root package name */
    public final float f363333d = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimension(R.dimen.f36506cn);

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x f363334e;

    public v(x xVar) {
        this.f363334e = xVar;
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, androidx.recyclerview.widget.e3 state) {
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        super.e(outRect, view, parent, state);
        int adapterPosition = parent.v0(view).getAdapterPosition();
        float f16 = this.f363333d;
        outRect.left = (int) f16;
        if (adapterPosition + 1 == this.f363334e.f363345g.size()) {
            outRect.right = (int) f16;
        }
    }
}
