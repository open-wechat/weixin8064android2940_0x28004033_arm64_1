package o35;

import android.view.View;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes12.dex */
public final class j implements View.OnAttachStateChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f316395d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o f316396e;

    public j(View view, o oVar) {
        this.f316395d = view;
        this.f316396e = oVar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        AtomicBoolean atomicBoolean;
        this.f316395d.removeOnAttachStateChangeListener(this);
        o oVar = this.f316396e;
        g gVar = oVar.f316414l;
        if (gVar != null && (atomicBoolean = gVar.f316391n) != null) {
            atomicBoolean.set(true);
        }
        oVar.f316408f.removeCallbacksAndMessages(null);
    }
}
