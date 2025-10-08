package h53;

import android.app.Activity;
import android.view.View;
import android.view.ViewTreeObserver;

/* loaded from: classes3.dex */
public final class j implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f259181d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Activity f259182e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m f259183f;

    public j(View view, Activity activity, m mVar) {
        this.f259181d = view;
        this.f259182e = activity;
        this.f259183f = mVar;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        this.f259181d.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        Activity activity = this.f259182e;
        boolean zIsFinishing = activity.isFinishing();
        m mVar = this.f259183f;
        if (zIsFinishing || activity.isDestroyed()) {
            mVar.getClass();
            return;
        }
        mVar.getClass();
        c cVar = mVar.f259187b;
        if (cVar != null) {
            cVar.u();
        }
    }
}
