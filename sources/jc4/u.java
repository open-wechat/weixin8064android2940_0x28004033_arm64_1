package jc4;

import com.tencent.mm.plugin.vlog.ui.video.EditorVideoCompositionPluginLayout;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;

/* loaded from: classes10.dex */
public final class u extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f279226d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ EditorVideoCompositionPluginLayout f279227e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f279228f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ List f279229g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Integer[] f279230h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(EditorVideoCompositionPluginLayout editorVideoCompositionPluginLayout, List list, List list2, Integer[] numArr, Continuation continuation) {
        super(2, continuation);
        this.f279227e = editorVideoCompositionPluginLayout;
        this.f279228f = list;
        this.f279229g = list2;
        this.f279230h = numArr;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u(this.f279227e, this.f279228f, this.f279229g, this.f279230h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((u) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f279226d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            EditorVideoCompositionPluginLayout editorVideoCompositionPluginLayout = this.f279227e;
            editorVideoCompositionPluginLayout.getMediaModel().f(this.f279228f, this.f279229g, ph5.z.u0(this.f279230h));
            editorVideoCompositionPluginLayout.getMediaModel().e(w.f279232d);
            editorVideoCompositionPluginLayout.getMediaModel().b();
            o0 o0Var = p1.f293214a;
            f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            t tVar = new t(editorVideoCompositionPluginLayout, null);
            this.f279226d = 1;
            if (kotlinx.coroutines.l.g(f3Var, tVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
