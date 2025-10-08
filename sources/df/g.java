package df;

import android.graphics.Bitmap;

/* loaded from: classes8.dex */
public class g implements af.m {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Runnable f210879a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f210880b;

    public g(b bVar, Runnable runnable) {
        this.f210880b = bVar;
        this.f210879a = runnable;
    }

    @Override // af.m
    public void a(Bitmap bitmap) {
        if (!b.f210828x0) {
            this.f210880b.X = bitmap;
        }
        this.f210879a.run();
    }
}
