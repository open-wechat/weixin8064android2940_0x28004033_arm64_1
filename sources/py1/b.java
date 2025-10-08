package py1;

import android.app.Activity;
import android.view.View;
import android.view.Window;

/* loaded from: classes11.dex */
public final class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f331818d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f331819e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f331820f;

    public b(Activity activity, long j16, int i16) {
        this.f331818d = activity;
        this.f331819e = j16;
        this.f331820f = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Window window;
        View decorView;
        Activity activity = this.f331818d;
        if (activity == null || (window = activity.getWindow()) == null || (decorView = window.getDecorView()) == null) {
            return;
        }
        decorView.post(new a(this.f331819e, activity, this.f331820f));
    }
}
