package fr0;

import android.opengl.GLES20;
import android.opengl.GLES30;
import com.github.henryye.nativeiv.bitmap.NativeBitmapStruct;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import oh5.f0;

/* loaded from: classes13.dex */
public final class j implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ o f232929d;

    /* renamed from: e */
    public final /* synthetic */ Continuation f232930e;

    public j(o oVar, Continuation continuation) {
        this.f232929d = oVar;
        this.f232930e = continuation;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object objM311constructorimpl;
        c cVar;
        lm0.c cVar2;
        o oVar = this.f232929d;
        um0.h hVar = oVar.f232942g;
        Continuation continuation = this.f232930e;
        if (hVar == null) {
            continuation.resumeWith(Result.m311constructorimpl(null));
            return;
        }
        i iVar = oVar.f232945m;
        c cVar3 = iVar != null ? iVar.f232927b[iVar.f232928c] : null;
        if (cVar3 == null) {
            continuation.resumeWith(Result.m311constructorimpl(null));
            return;
        }
        h hVar2 = oVar.f232947o;
        if (hVar2 == null) {
            hVar2 = new h(g.TEXTURE_2D, false);
            oVar.f232947o = hVar2;
        }
        lm0.c cVar4 = new lm0.c(true, 24L);
        lm0.c cVar5 = cVar3.f232899a;
        cVar4.a(cVar5.f298751m, cVar5.f298752n, NativeBitmapStruct.GLFormat.GL_RGBA, null, 9729, 33071);
        try {
            Result.Companion companion = Result.INSTANCE;
            cVar = new c(cVar4, cVar3.f232900b);
            cVar2 = cVar.f232899a;
            cVar.f232900b = cVar3.f232900b;
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        if (!hVar2.c(cVar5.f298746e, cVar2.f298746e, cVar5.f298751m, cVar5.f298752n)) {
            cVar2.close();
            m2.e("TextureVideoFrameSender", "Failed to render texture", null);
            continuation.resumeWith(Result.m311constructorimpl(null));
            return;
        }
        cVar.f232901c = GLES30.glFenceSync(37143, 0);
        GLES20.glFlush();
        continuation.resumeWith(Result.m311constructorimpl(cVar));
        objM311constructorimpl = Result.m311constructorimpl(f0.f319900a);
        Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl);
        if (thM314exceptionOrNullimpl != null) {
            cVar4.close();
            m2.e("TextureVideoFrameSender", "Failed to render: " + thM314exceptionOrNullimpl, null);
            continuation.resumeWith(Result.m311constructorimpl(null));
        }
    }
}
