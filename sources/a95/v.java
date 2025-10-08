package a95;

import android.util.Size;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes13.dex */
public final class v extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f1953d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l95.c f1954e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f1955f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ i95.e f1956g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ c95.a f1957h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(a1 a1Var, l95.c cVar, int i16, i95.e eVar, c95.a aVar) {
        super(2);
        this.f1953d = a1Var;
        this.f1954e = cVar;
        this.f1955f = i16;
        this.f1956g = eVar;
        this.f1957h = aVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean zB;
        g95.o textureRender = (g95.o) obj;
        Size renderSize = (Size) obj2;
        kotlin.jvm.internal.o.g(textureRender, "$this$textureRender");
        kotlin.jvm.internal.o.g(renderSize, "renderSize");
        w0 w0Var = (w0) textureRender;
        boolean zA = w0Var.a();
        c95.a aVar = this.f1957h;
        if (zA) {
            a1 a1Var = this.f1953d;
            i95.k kVar = a1Var.f1824n;
            int i16 = this.f1955f;
            l95.c yuvGroup = this.f1954e;
            kotlin.jvm.internal.o.g(yuvGroup, "yuvGroup");
            i95.e renderInfo = this.f1956g;
            kotlin.jvm.internal.o.g(renderInfo, "renderInfo");
            kVar.getClass();
            ReentrantLock reentrantLock = yuvGroup.f296907e;
            if (reentrantLock.isLocked()) {
                m2.j("MicroMsg.YuvRenderLogic", "execute: texture uploading, skip frame", null);
            } else {
                reentrantLock.lock();
                try {
                    j95.a aVar2 = (j95.a) ((oh5.n) kVar.f268598a).getValue();
                    aVar2.f278735u = i16;
                    aVar2.d(renderInfo.f268584a, renderInfo.f268585b);
                    int width = renderSize.getWidth();
                    aVar2.f278739d = renderSize.getHeight();
                    aVar2.f278738c = width;
                    aVar2.f278744i = renderInfo.f268586c;
                    aVar2.f278734t = yuvGroup;
                    aVar2.b();
                } finally {
                    reentrantLock.unlock();
                }
            }
            zB = w0Var.b("SWDecode");
            k95.g gVarB = a1Var.f1814d.f236930p.b(aVar.f21093a, "SWDecode");
            k95.h hVarA = gVarB != null ? gVarB.a() : null;
            if (hVarA != null) {
                hVarA.setNeedRecreate(!zB);
            }
        } else {
            m2.e("MicroMsg.MVR.VoIPMPRenderLogic", "handleResult: sw decode make current for " + aVar.f21093a + " error", null);
            zB = false;
        }
        return Boolean.valueOf(zB);
    }
}
