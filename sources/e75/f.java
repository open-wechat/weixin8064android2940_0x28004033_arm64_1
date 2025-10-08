package e75;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public abstract class f {

    /* renamed from: a */
    public static final Rect f219596a = new Rect();

    public static final int a(RecyclerView recyclerView, float f16, float f17) {
        o.g(recyclerView, "<this>");
        View viewJ0 = recyclerView.j0(Math.max(Math.min(f16, recyclerView.getWidth()), 0.0f), Math.max(Math.min(f17, recyclerView.getHeight()), 0.0f));
        if (viewJ0 == null) {
            return -1;
        }
        Rect rect = f219596a;
        if (viewJ0.getGlobalVisibleRect(rect) && ((float) rect.height()) >= (((float) viewJ0.getMeasuredHeight()) / 4.0f) * ((float) 3)) {
            return recyclerView.t0(viewJ0);
        }
        return -1;
    }
}
