package k82;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.m2;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes3.dex */
public final class n extends m2 {

    /* renamed from: d */
    public final /* synthetic */ q f287212d;

    public n(q qVar) {
        this.f287212d = qVar;
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, e3 state) {
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        int iB = ((RecyclerView.LayoutParams) layoutParams).b();
        com.tencent.mm.sdk.platformtools.m2.j("GiftBatchSelectToastWidget", "getItemOffsets: pos: " + iB, null);
        q qVar = this.f287212d;
        qVar.f287228f.size();
        outRect.left = iB > 0 ? qVar.f287228f.size() > 5 ? a3.f181960a.getResources().getDimensionPixelSize(R.dimen.cz) : a3.f181960a.getResources().getDimensionPixelSize(R.dimen.d1) : 0;
        outRect.right = 0;
        outRect.bottom = 0;
        outRect.top = 0;
    }
}
