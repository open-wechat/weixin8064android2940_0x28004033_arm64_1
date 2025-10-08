package kw4;

import android.view.ViewPropertyAnimator;

/* loaded from: classes10.dex */
public final class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f294407d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f294408e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f294409f;

    public d(g gVar, di5.a aVar, ViewPropertyAnimator viewPropertyAnimator) {
        this.f294407d = gVar;
        this.f294408e = aVar;
        this.f294409f = viewPropertyAnimator;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f294407d.a();
        di5.a aVar = this.f294408e;
        if (aVar != null) {
            aVar.invoke();
        }
        this.f294409f.setUpdateListener(null);
    }
}
