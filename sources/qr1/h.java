package qr1;

import android.view.View;

/* loaded from: classes14.dex */
public class h implements View.OnAttachStateChangeListener {

    /* renamed from: d */
    public final /* synthetic */ e f339304d;

    public h(e eVar) {
        this.f339304d = eVar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        this.f339304d.ya(1, 0L);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        this.f339304d.ya(1, 0L);
    }
}
