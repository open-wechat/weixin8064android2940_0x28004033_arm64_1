package ql0;

import android.graphics.SurfaceTexture;
import android.os.Process;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes13.dex */
public final class k extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f337940d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f337941e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(x xVar, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f337940d = xVar;
        this.f337941e = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k(this.f337940d, this.f337941e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        x xVar;
        SurfaceTexture surfaceTexture;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        x xVar2 = this.f337940d;
        if (xVar2.f337970h == null) {
            xVar2.f337969g = lm0.b.b(false, 21L);
            x xVar3 = this.f337940d;
            lm0.c cVar = xVar3.f337969g;
            if (cVar != null) {
                int i16 = xVar3.f337972m.f4315b.f4312a;
                int i17 = this.f337940d.f337972m.f4315b.f4313b;
                cVar.f298751m = i16;
                cVar.f298752n = i17;
            }
            x xVar4 = this.f337940d;
            lm0.c cVar2 = this.f337940d.f337969g;
            kotlin.jvm.internal.o.d(cVar2);
            xVar4.f337970h = new SurfaceTexture(cVar2.f298746e);
            if (this.f337940d.f337984y != 1) {
                m2.j("MicroMsg.Camera.GLEnvBuilder", "getGLInputTexture >> camerax to setDefault size", null);
                x xVar5 = this.f337940d;
                SurfaceTexture surfaceTexture2 = xVar5.f337970h;
                if (surfaceTexture2 != null) {
                    surfaceTexture2.setDefaultBufferSize(xVar5.f337972m.f4315b.f4312a, this.f337940d.f337972m.f4315b.f4313b);
                }
            }
            if (this.f337941e && (surfaceTexture = (xVar = this.f337940d).f337970h) != null) {
                final di5.l lVar = xVar.f337985z;
                surfaceTexture.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener(lVar) { // from class: ql0.p

                    /* renamed from: d, reason: collision with root package name */
                    public final /* synthetic */ di5.l f337949d;

                    {
                        kotlin.jvm.internal.o.g(lVar, "function");
                        this.f337949d = lVar;
                    }

                    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
                    public final /* synthetic */ void onFrameAvailable(SurfaceTexture surfaceTexture3) {
                        this.f337949d.invoke(surfaceTexture3);
                    }
                });
            }
            StringBuilder sb6 = new StringBuilder("getGLInputTexture [");
            SurfaceTexture surfaceTexture3 = this.f337940d.f337970h;
            sb6.append(surfaceTexture3 != null ? new Integer(surfaceTexture3.hashCode()) : null);
            sb6.append("] thread-id:[");
            sb6.append(Process.myTid());
            sb6.append("] name:");
            sb6.append(Thread.currentThread().getName());
            sb6.append(" texturePreview:");
            sb6.append(this.f337941e);
            m2.j("MicroMsg.Camera.GLEnvBuilder", sb6.toString(), null);
        }
        SurfaceTexture surfaceTexture4 = this.f337940d.f337970h;
        kotlin.jvm.internal.o.d(surfaceTexture4);
        return surfaceTexture4;
    }
}
