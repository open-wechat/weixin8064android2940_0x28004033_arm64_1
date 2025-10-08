package androidx.slidingpanelayout.widget;

import android.graphics.Paint;
import android.view.View;
import android.view.ViewParent;
import androidx.slidingpanelayout.widget.SlidingPaneLayout;
import g4.o1;
import g4.y0;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public class b implements Runnable {

    /* renamed from: d */
    public final View f8032d;

    /* renamed from: e */
    public final /* synthetic */ SlidingPaneLayout f8033e;

    public b(SlidingPaneLayout slidingPaneLayout, View view) {
        this.f8033e = slidingPaneLayout;
        this.f8032d = view;
    }

    @Override // java.lang.Runnable
    public void run() {
        View view = this.f8032d;
        ViewParent parent = view.getParent();
        SlidingPaneLayout slidingPaneLayout = this.f8033e;
        if (parent == slidingPaneLayout) {
            view.setLayerType(0, null);
            slidingPaneLayout.getClass();
            Paint paint = ((SlidingPaneLayout.LayoutParams) view.getLayoutParams()).f8028d;
            WeakHashMap weakHashMap = o1.f235921a;
            y0.i(view, paint);
        }
        slidingPaneLayout.f8023y.remove(this);
    }
}
