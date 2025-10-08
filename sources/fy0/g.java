package fy0;

import android.view.View;

/* loaded from: classes12.dex */
public class g implements View.OnAttachStateChangeListener {

    /* renamed from: d */
    public final /* synthetic */ j f234036d;

    public g(j jVar) {
        this.f234036d = jVar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        this.f234036d.g();
    }
}
