package u75;

import android.util.Size;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes13.dex */
public final class x2 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c4 f371258d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i85.c f371259e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f371260f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ f85.f f371261g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ y75.a f371262h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x2(c4 c4Var, i85.c cVar, int i16, f85.f fVar, y75.a aVar) {
        super(2);
        this.f371258d = c4Var;
        this.f371259e = cVar;
        this.f371260f = i16;
        this.f371261g = fVar;
        this.f371262h = aVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        d85.l textureRender = (d85.l) obj;
        Size renderSize = (Size) obj2;
        kotlin.jvm.internal.o.g(textureRender, "$this$textureRender");
        kotlin.jvm.internal.o.g(renderSize, "renderSize");
        y3 y3Var = (y3) textureRender;
        boolean zB = false;
        if (y3Var.a()) {
            f85.l lVar = this.f371258d.f370892n;
            int i16 = this.f371260f;
            i85.c yuvGroup = this.f371259e;
            kotlin.jvm.internal.o.g(yuvGroup, "yuvGroup");
            f85.f renderInfo = this.f371261g;
            kotlin.jvm.internal.o.g(renderInfo, "renderInfo");
            lVar.getClass();
            ReentrantLock reentrantLock = yuvGroup.f268376e;
            if (reentrantLock.isLocked()) {
                n85.c.f309425a.i("MicroMsg.YuvRenderLogic", "execute: texture uploading, skip frame", new Object[0]);
            } else {
                reentrantLock.lock();
                try {
                    g85.a aVar = (g85.a) ((oh5.n) lVar.f227390a).getValue();
                    aVar.f236774u = i16;
                    aVar.d(renderInfo.f227376a, renderInfo.f227377b);
                    int width = renderSize.getWidth();
                    aVar.f236778d = renderSize.getHeight();
                    aVar.f236777c = width;
                    aVar.f236783i = renderInfo.f227378c;
                    aVar.f236773t = yuvGroup;
                    aVar.b();
                } finally {
                    reentrantLock.unlock();
                }
            }
            zB = y3Var.b("SWDecode");
        } else {
            n85.c.f309425a.e("MicroMsg.MVR.ILinkVoIPRenderLogic", "handleResult: sw decode make current for " + this.f371262h.f432794a + " error", new Object[0]);
        }
        return Boolean.valueOf(zB);
    }
}
