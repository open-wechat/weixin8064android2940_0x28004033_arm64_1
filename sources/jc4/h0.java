package jc4;

import com.tencent.mm.plugin.vlog.ui.video.VideoCompositionRemuxUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;

/* loaded from: classes10.dex */
public final class h0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f279202d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ VideoCompositionRemuxUI f279203e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f279204f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ List f279205g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Integer[] f279206h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(VideoCompositionRemuxUI videoCompositionRemuxUI, List list, List list2, Integer[] numArr, Continuation continuation) {
        super(2, continuation);
        this.f279203e = videoCompositionRemuxUI;
        this.f279204f = list;
        this.f279205g = list2;
        this.f279206h = numArr;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h0(this.f279203e, this.f279204f, this.f279205g, this.f279206h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f279202d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            VideoCompositionRemuxUI videoCompositionRemuxUI = this.f279203e;
            m2.j(videoCompositionRemuxUI.f166044f, "in IO to init MediaModel", null);
            videoCompositionRemuxUI.f166046h.f(this.f279204f, this.f279205g, ph5.z.u0(this.f279206h));
            videoCompositionRemuxUI.f166046h.e(w.f279232d);
            videoCompositionRemuxUI.f166046h.b();
            o0 o0Var = p1.f293214a;
            f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            g0 g0Var = new g0(videoCompositionRemuxUI, null);
            this.f279202d = 1;
            if (kotlinx.coroutines.l.g(f3Var, g0Var, this) == aVar) {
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
