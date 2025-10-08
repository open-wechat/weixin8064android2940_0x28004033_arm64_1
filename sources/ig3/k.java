package ig3;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.m2;

/* loaded from: classes.dex */
public final class k extends m2 {

    /* renamed from: d */
    public final Context f269982d;

    public k(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f269982d = context;
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, e3 state) {
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        Context context = this.f269982d;
        outRect.top = is4.a.b(context, 8);
        outRect.bottom = is4.a.b(context, 8);
        outRect.left = is4.a.b(context, 8);
        outRect.right = is4.a.b(context, 8);
    }
}
