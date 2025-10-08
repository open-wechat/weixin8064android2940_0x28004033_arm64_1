package k83;

import android.graphics.drawable.BitmapDrawable;

/* loaded from: classes7.dex */
public class d1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yu0.b f287343d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e1 f287344e;

    public d1(e1 e1Var, yu0.b bVar) {
        this.f287344e = e1Var;
        this.f287343d = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f287344e.f287364a.f287379d.setBackgroundDrawable(new BitmapDrawable(this.f287343d.f439715d));
    }
}
