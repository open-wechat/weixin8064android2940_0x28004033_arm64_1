package ii1;

import com.tencent.mm.plugin.ball.view.ContentFloatBallView;

/* loaded from: classes13.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f270201d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f270202e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f270203f;

    public f(z zVar, boolean z16, di5.a aVar) {
        this.f270201d = zVar;
        this.f270202e = z16;
        this.f270203f = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        z zVar = this.f270201d;
        ContentFloatBallView contentFloatBallView = zVar.f270243f;
        if (contentFloatBallView != null) {
            contentFloatBallView.V(0.0f);
        }
        z.c(zVar);
        ContentFloatBallView contentFloatBallView2 = zVar.f270243f;
        if (contentFloatBallView2 != null) {
            boolean z16 = this.f270202e;
            contentFloatBallView2.S(z16 ? 1 : 2, z16);
        }
        di5.a aVar = this.f270203f;
        if (aVar != null) {
            aVar.invoke();
        }
        zVar.f270250p = false;
    }
}
