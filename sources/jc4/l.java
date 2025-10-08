package jc4;

import com.tencent.mm.plugin.vlog.ui.video.EditorVideoCompositionPluginLayout;
import java.util.List;
import kk3.m0;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class l extends vh5.l implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public int f279207d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ EditorVideoCompositionPluginLayout f279208e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(EditorVideoCompositionPluginLayout editorVideoCompositionPluginLayout, Continuation continuation) {
        super(1, continuation);
        this.f279208e = editorVideoCompositionPluginLayout;
    }

    @Override // vh5.a
    public final Continuation create(Continuation continuation) {
        return new l(this.f279208e, continuation);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return ((l) create((Continuation) obj)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f279207d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f279207d = 1;
            obj = EditorVideoCompositionPluginLayout.y(this.f279208e, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        oh5.l lVar = (oh5.l) obj;
        return new m0((List) lVar.f319907d, (List) lVar.f319908e);
    }
}
