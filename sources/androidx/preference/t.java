package androidx.preference;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.h3;
import androidx.recyclerview.widget.m2;

/* loaded from: classes12.dex */
public class t extends m2 {

    /* renamed from: d, reason: collision with root package name */
    public Drawable f7514d;

    /* renamed from: e, reason: collision with root package name */
    public int f7515e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f7516f = true;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ PreferenceFragmentCompat f7517g;

    public t(PreferenceFragmentCompat preferenceFragmentCompat) {
        this.f7517g = preferenceFragmentCompat;
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect rect, View view, RecyclerView recyclerView, e3 e3Var) {
        if (h(view, recyclerView)) {
            rect.bottom = this.f7515e;
        }
    }

    @Override // androidx.recyclerview.widget.m2
    public void g(Canvas canvas, RecyclerView recyclerView, e3 e3Var) {
        if (this.f7514d == null) {
            return;
        }
        int childCount = recyclerView.getChildCount();
        int width = recyclerView.getWidth();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = recyclerView.getChildAt(i16);
            if (h(childAt, recyclerView)) {
                int y16 = ((int) childAt.getY()) + childAt.getHeight();
                this.f7514d.setBounds(0, y16, width, this.f7515e + y16);
                this.f7514d.draw(canvas);
            }
        }
    }

    public final boolean h(View view, RecyclerView recyclerView) {
        h3 h3VarV0 = recyclerView.v0(view);
        boolean z16 = false;
        if (!((h3VarV0 instanceof f0) && ((f0) h3VarV0).f7490f)) {
            return false;
        }
        boolean z17 = this.f7516f;
        int iIndexOfChild = recyclerView.indexOfChild(view);
        if (iIndexOfChild >= recyclerView.getChildCount() - 1) {
            return z17;
        }
        h3 h3VarV02 = recyclerView.v0(recyclerView.getChildAt(iIndexOfChild + 1));
        if ((h3VarV02 instanceof f0) && ((f0) h3VarV02).f7489e) {
            z16 = true;
        }
        return z16;
    }
}
