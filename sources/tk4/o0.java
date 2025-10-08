package tk4;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes14.dex */
public final class o0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z0 f365265d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f365266e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f365267f;

    public o0(z0 z0Var, int i16, int i17) {
        this.f365265d = z0Var;
        this.f365266e = i16;
        this.f365267f = i17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        z0 z0Var = this.f365265d;
        int i16 = this.f365266e;
        int i17 = this.f365267f;
        if (!z0Var.I) {
            m2.j(z0Var.x(), "onMediaPlayerError, mp released", null);
            return;
        }
        m2.j(z0Var.x(), "onError, what:%d, extra:%d", Integer.valueOf(i16), Integer.valueOf(i17));
        kf.d dVar = z0Var.V;
        if (dVar != null) {
            ((g) dVar).a(i16, i17);
        }
    }
}
