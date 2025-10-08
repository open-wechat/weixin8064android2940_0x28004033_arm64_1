package af1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes5.dex */
public final class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f2857d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f2858e;

    public l(s sVar, di5.l lVar) {
        this.f2857d = sVar;
        this.f2858e = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m2.j(this.f2857d.f2873f, "setupWebGLEnv, done", null);
        this.f2858e.invoke(Boolean.TRUE);
    }
}
