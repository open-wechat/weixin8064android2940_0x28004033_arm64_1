package ah0;

import android.view.View;

/* loaded from: classes6.dex */
public final class g implements View.OnLayoutChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final di5.a f3264d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f3265e;

    public g(di5.a aVar, View view) {
        this.f3265e = view;
        this.f3264d = new f(aVar, view, this);
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        di5.a aVar = this.f3264d;
        View view2 = this.f3265e;
        if (view == null) {
            view2.removeCallbacks(new p(aVar));
            view2.removeOnLayoutChangeListener(this);
        } else {
            view2.removeCallbacks(new p(aVar));
            view2.postDelayed(new p(aVar), 100L);
        }
    }
}
