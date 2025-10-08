package lo0;

import bv4.n0;
import com.tencent.mm.maas_api.MJMediaItem;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import iw1.d0;
import iw1.e0;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes6.dex */
public final class f extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f298882d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MJMediaItem f298883e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(MJMediaItem mJMediaItem, Continuation continuation) {
        super(2, continuation);
        this.f298883e = mJMediaItem;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        f fVar = new f(this.f298883e, continuation);
        fVar.f298882d = obj;
        return fVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objM311constructorimpl;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        MJMediaItem mJMediaItem = this.f298883e;
        try {
            Result.Companion companion = Result.INSTANCE;
            boolean z16 = true;
            if (mJMediaItem.f64643g <= 0 || mJMediaItem.f64644h <= 0) {
                if (g.a(mJMediaItem)) {
                    g.d(mJMediaItem);
                } else {
                    if (((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_album_get_video_info, 0) == 1) {
                        g.d(mJMediaItem);
                    } else {
                        g.c(mJMediaItem);
                    }
                }
            }
            int i16 = mJMediaItem.f64643g;
            int i17 = mJMediaItem.f64644h;
            int i18 = mJMediaItem.f64645i;
            xf.c cVar = xf.c.Video;
            if (i18 != 90 && i18 != 270) {
                z16 = false;
            }
            objM311constructorimpl = Result.m311constructorimpl(g.b(mJMediaItem, i16, i17, cVar, z16));
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl);
        if (thM314exceptionOrNullimpl != null) {
            m2.e("MovieComp.MCMediaFile", "toMCMediaFile: video " + thM314exceptionOrNullimpl, thM314exceptionOrNullimpl);
        }
        if (Result.m317isFailureimpl(objM311constructorimpl)) {
            return null;
        }
        return objM311constructorimpl;
    }
}
