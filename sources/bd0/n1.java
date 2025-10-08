package bd0;

import android.graphics.Point;
import android.view.ViewGroup;
import io.flutter.Log;
import kotlin.Result;

/* loaded from: classes3.dex */
public final class n1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f14356d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p1 f14357e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f14358f;

    public n1(ViewGroup viewGroup, p1 p1Var, kotlinx.coroutines.q qVar) {
        this.f14356d = viewGroup;
        this.f14357e = p1Var;
        this.f14358f = qVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup = this.f14356d;
        int width = viewGroup.getWidth();
        int height = viewGroup.getHeight();
        Log.i(this.f14357e.k(), "container size:[" + width + ", " + height + ']');
        Result.Companion companion = Result.INSTANCE;
        ((kotlinx.coroutines.r) this.f14358f).resumeWith(Result.m311constructorimpl(new Point(width, height)));
    }
}
