package hc4;

import com.tencent.mm.plugin.vlog.ui.timelineeditor.scene.TimelineEditorBaseVideoPluginLayout;
import dc4.l0;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import l65.w;
import oh5.f0;
import vh5.l;

/* loaded from: classes13.dex */
public final class b extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TimelineEditorBaseVideoPluginLayout f260523d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w f260524e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(TimelineEditorBaseVideoPluginLayout timelineEditorBaseVideoPluginLayout, w wVar, Continuation continuation) {
        super(2, continuation);
        this.f260523d = timelineEditorBaseVideoPluginLayout;
        this.f260524e = wVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b(this.f260523d, this.f260524e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        l0 l0Var = (l0) this.f260523d.j(l0.class);
        if (l0Var == null) {
            return null;
        }
        l0.C(l0Var, this.f260524e, false, false, 0L, 14, null);
        return f0.f319900a;
    }
}
