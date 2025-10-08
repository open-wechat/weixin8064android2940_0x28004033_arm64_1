package k83;

import android.view.ViewGroup;

/* loaded from: classes12.dex */
public final class o0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f287535d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f287536e;

    public o0(a1 a1Var, ViewGroup viewGroup) {
        this.f287535d = a1Var;
        this.f287536e = viewGroup;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a1.a(this.f287535d, (int) this.f287536e.getY());
    }
}
