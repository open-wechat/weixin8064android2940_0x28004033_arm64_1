package androidx.recyclerview.widget;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes3.dex */
public abstract class m2 {
    public void d(Rect rect, int i16, RecyclerView recyclerView) {
        rect.set(0, 0, 0, 0);
    }

    public void e(Rect rect, View view, RecyclerView recyclerView, e3 e3Var) {
        d(rect, ((RecyclerView.LayoutParams) view.getLayoutParams()).b(), recyclerView);
    }

    public void f(Canvas canvas, RecyclerView recyclerView, e3 e3Var) {
    }

    public void g(Canvas canvas, RecyclerView recyclerView, e3 e3Var) {
    }
}
