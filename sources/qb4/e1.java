package qb4;

import com.tencent.mm.plugin.vlog.ui.MultiVideoPluginLayout;
import com.tencent.mm.videocomposition.play.VideoCompositionPlayView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class e1 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ MultiVideoPluginLayout f335265d;

    /* renamed from: e */
    public final /* synthetic */ boolean f335266e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(MultiVideoPluginLayout multiVideoPluginLayout, kb4.b bVar, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f335265d = multiVideoPluginLayout;
        this.f335266e = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e1(this.f335265d, null, this.f335266e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        e1 e1Var = (e1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        e1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        MultiVideoPluginLayout multiVideoPluginLayout = this.f335265d;
        VideoCompositionPlayView videoCompositionPlayView = multiVideoPluginLayout.getMultiPreviewPlugin().f363152m;
        if (videoCompositionPlayView != null) {
            videoCompositionPlayView.pause();
        }
        multiVideoPluginLayout.G.getClass();
        kotlin.jvm.internal.o.g(null, "template");
        throw null;
    }
}
