package rq0;

import android.view.View;
import android.widget.HorizontalScrollView;

/* loaded from: classes6.dex */
public final class f implements View.OnLayoutChangeListener {

    /* renamed from: d */
    public final /* synthetic */ h f347910d;

    /* renamed from: e */
    public final /* synthetic */ View f347911e;

    /* renamed from: f */
    public final /* synthetic */ HorizontalScrollView f347912f;

    public f(h hVar, View view, HorizontalScrollView horizontalScrollView) {
        this.f347910d = hVar;
        this.f347911e = view;
        this.f347912f = horizontalScrollView;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        view.removeOnLayoutChangeListener(this);
        View view2 = this.f347911e;
        kotlin.jvm.internal.o.d(view2);
        h.O3(this.f347910d, view2, this.f347912f.canScrollHorizontally(1));
    }
}
