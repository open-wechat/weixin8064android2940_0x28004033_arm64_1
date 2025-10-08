package m61;

import android.view.View;

/* loaded from: classes6.dex */
public class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f302827d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w f302828e;

    public q(w wVar, View view) {
        this.f302828e = wVar;
        this.f302827d = view;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f302827d.announceForAccessibility(this.f302828e.f302840i);
    }
}
