package pi2;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.m2;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class h0 extends m2 {

    /* renamed from: d */
    public final /* synthetic */ Context f327486d;

    public h0(Context context) {
        this.f327486d = context;
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, e3 state) {
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        Context context = this.f327486d;
        int dimension = (int) context.getResources().getDimension(R.dimen.dv);
        int dimension2 = (int) context.getResources().getDimension(R.dimen.xh);
        outRect.left = dimension;
        outRect.right = dimension;
        outRect.bottom = dimension2;
        outRect.top = dimension2;
    }
}
