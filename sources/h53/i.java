package h53;

import android.app.Activity;
import android.view.View;
import android.view.ViewTreeObserver;

/* loaded from: classes3.dex */
public final class i implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f259178d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Activity f259179e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m f259180f;

    public i(View view, Activity activity, m mVar) {
        this.f259178d = view;
        this.f259179e = activity;
        this.f259180f = mVar;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        this.f259178d.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        Activity activity = this.f259179e;
        boolean zIsFinishing = activity.isFinishing();
        m mVar = this.f259180f;
        if (zIsFinishing || activity.isDestroyed()) {
            mVar.getClass();
            return;
        }
        int iB = is4.a.B(activity);
        int iK = is4.a.k(activity);
        mVar.getClass();
        c cVar = mVar.f259187b;
        if ((iB > iK || !mVar.b(activity)) && !(eo.h.c(24) && activity.isInMultiWindowMode())) {
            if (cVar != null) {
                cVar.v();
            }
        } else if (cVar != null) {
            cVar.u();
        }
    }
}
