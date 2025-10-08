package p003if;

import af.m;
import android.graphics.Bitmap;

/* loaded from: classes8.dex */
public class q0 implements m {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Runnable f269717a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f269718b;

    public q0(f fVar, Runnable runnable) {
        this.f269718b = fVar;
        this.f269717a = runnable;
    }

    @Override // af.m
    public void a(Bitmap bitmap) {
        this.f269718b.O1 = bitmap;
        this.f269717a.run();
    }
}
