package mn2;

import android.os.HandlerThread;
import android.view.Surface;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes13.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ t f305983d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(t tVar) {
        super(0);
        this.f305983d = tVar;
    }

    @Override // di5.a
    public Object invoke() {
        t tVar = this.f305983d;
        m2.j(tVar.f305988c, "release", null);
        lm0.c cVar = tVar.f305995j;
        if (cVar != null) {
            cVar.close();
        }
        Surface surface = tVar.f305993h;
        if (surface != null) {
            surface.release();
        }
        tVar.f305996k.b();
        lm0.c cVar2 = tVar.f305998m;
        if (cVar2 != null) {
            cVar2.close();
        }
        um0.h hVar = tVar.f305989d;
        if (hVar != null) {
            um0.i.f374260a.s(hVar);
        }
        HandlerThread handlerThread = tVar.f305990e;
        if (handlerThread != null) {
            handlerThread.quitSafely();
        }
        tVar.f305990e = null;
        tVar.f305991f = null;
        return f0.f319900a;
    }
}
