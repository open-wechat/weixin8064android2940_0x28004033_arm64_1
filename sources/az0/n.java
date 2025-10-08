package az0;

import com.tencent.mm.plugin.thumbplayer.view.ThumbPlayerViewContainer;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes10.dex */
public final class n extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f10410d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(p pVar, Continuation continuation) {
        super(2, continuation);
        this.f10410d = pVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n(this.f10410d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        n nVar = (n) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        nVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        p pVar = this.f10410d;
        pVar.f10422o = true;
        ThumbPlayerViewContainer thumbPlayerViewContainer = pVar.f10414g;
        if (thumbPlayerViewContainer == null) {
            kotlin.jvm.internal.o.o("tpPlayerView");
            throw null;
        }
        bz0.c cVar = pVar.f10418k;
        if (cVar != null) {
            thumbPlayerViewContainer.setVideoPath(cVar.f18683c);
            return f0.f319900a;
        }
        kotlin.jvm.internal.o.o("sourceConfig");
        throw null;
    }
}
