package jc4;

import android.graphics.Rect;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.vlog.ui.video.VideoCompositionRemuxUI;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes13.dex */
public final class g0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ VideoCompositionRemuxUI f279201d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(VideoCompositionRemuxUI videoCompositionRemuxUI, Continuation continuation) {
        super(2, continuation);
        this.f279201d = videoCompositionRemuxUI;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g0(this.f279201d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        g0 g0Var = (g0) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        g0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        xh3.n nVar = xh3.n.f423880a;
        Rect rect = xh3.n.f423883d;
        VideoCompositionRemuxUI videoCompositionRemuxUI = this.f279201d;
        rect.set(videoCompositionRemuxUI.f166046h.f279240g);
        String str = videoCompositionRemuxUI.f166044f;
        m2.j(str, "startRemux in main", null);
        x xVar = videoCompositionRemuxUI.f166046h;
        if (!xVar.c()) {
            m2.e(str, "size is not valid,return this click", null);
        } else if (xVar.f279243j.f165526c.isEmpty()) {
            m2.e(str, "composition track is empty", null);
        } else {
            fn0.b bVar = videoCompositionRemuxUI.f166048m;
            kotlin.jvm.internal.o.d(bVar);
            int i16 = bVar.f231926d;
            fn0.b bVar2 = videoCompositionRemuxUI.f166048m;
            kotlin.jvm.internal.o.d(bVar2);
            ei3.s sVar = new ei3.s(false, null, null, null, new float[]{0.0f, 0.0f, hi3.p.f261969a, hi3.p.f261970b}, i16, bVar2.f231927e, null, null, new float[]{rect.left, rect.top, rect.right, rect.bottom}, 399, null);
            m2.j(str, "edit config: " + sVar, null);
            f0 f0Var = videoCompositionRemuxUI.f166045g;
            if (f0Var != null) {
                fn0.b bVar3 = videoCompositionRemuxUI.f166048m;
                kotlin.jvm.internal.o.d(bVar3);
                RecordConfigProvider recordConfigProvider = videoCompositionRemuxUI.f166047i;
                kotlin.jvm.internal.o.d(recordConfigProvider);
                f0Var.d(bVar3, recordConfigProvider);
            }
            f0 f0Var2 = videoCompositionRemuxUI.f166045g;
            if (f0Var2 != null) {
                f0Var2.f(sVar, xVar);
            }
        }
        return oh5.f0.f319900a;
    }
}
