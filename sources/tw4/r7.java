package tw4;

import android.app.Activity;

/* loaded from: classes2.dex */
public class r7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d5 f367781d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Activity f367782e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f367783f;

    public r7(d5 d5Var, Activity activity, int i16) {
        this.f367781d = d5Var;
        this.f367782e = activity;
        this.f367783f = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f367781d.showAtLocation(this.f367782e.getWindow().getDecorView(), 48, 0, this.f367783f);
    }
}
