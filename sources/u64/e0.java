package u64;

import android.graphics.Bitmap;

/* loaded from: classes10.dex */
public final class e0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f370298d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f370299e;

    public e0(h0 h0Var, Bitmap bitmap) {
        this.f370298d = h0Var;
        this.f370299e = bitmap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        di5.l lVar = this.f370298d.G;
        if (lVar != null) {
            lVar.invoke(this.f370299e);
        }
    }
}
