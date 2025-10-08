package qb4;

import com.tencent.mm.plugin.vlog.ui.MultiVideoFullScreenPluginLayout;
import com.tencent.mm.videocomposition.play.VideoCompositionPlayView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class d0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ MultiVideoFullScreenPluginLayout f335258d;

    /* renamed from: e */
    public final /* synthetic */ boolean f335259e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(MultiVideoFullScreenPluginLayout multiVideoFullScreenPluginLayout, kb4.b bVar, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f335258d = multiVideoFullScreenPluginLayout;
        this.f335259e = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d0(this.f335258d, null, this.f335259e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        d0 d0Var = (d0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        d0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        MultiVideoFullScreenPluginLayout multiVideoFullScreenPluginLayout = this.f335258d;
        VideoCompositionPlayView videoCompositionPlayView = multiVideoFullScreenPluginLayout.getMultiPreviewPlugin().f363152m;
        if (videoCompositionPlayView != null) {
            videoCompositionPlayView.pause();
        }
        multiVideoFullScreenPluginLayout.H.getClass();
        kotlin.jvm.internal.o.g(null, "template");
        throw null;
    }
}
