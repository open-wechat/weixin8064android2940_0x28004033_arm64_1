package va3;

import android.widget.FrameLayout;

/* loaded from: classes9.dex */
public final class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f380677d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f380678e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f380679f;

    public q(v vVar, FrameLayout frameLayout, String str) {
        this.f380677d = vVar;
        this.f380678e = frameLayout;
        this.f380679f = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f380677d.r(this.f380678e, this.f380679f);
    }
}
