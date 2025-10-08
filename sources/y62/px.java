package y62;

import com.tencent.mm.plugin.finder.live.bubble.FrameBubbleContentLayout;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class px extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f431506d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ sx f431507e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public px(sx sxVar, Continuation continuation) {
        super(2, continuation);
        this.f431507e = sxVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new px(this.f431507e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((px) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f431506d;
        sx sxVar = this.f431507e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            List list = sxVar.f431739n;
            this.f431506d = 1;
            sxVar.getClass();
            obj = kotlinx.coroutines.l.g(kotlinx.coroutines.p1.f293216c, new ix(list, sxVar, null), this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            FrameBubbleContentLayout frameBubbleContentLayoutR3 = sxVar.R3();
            if (frameBubbleContentLayoutR3 != null) {
                frameBubbleContentLayoutR3.c();
            }
            FrameBubbleContentLayout frameBubbleContentLayoutR32 = sxVar.R3();
            if (frameBubbleContentLayoutR32 != null) {
                frameBubbleContentLayoutR32.d();
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.e(sxVar.f431738m, "download res failed", null);
        }
        return oh5.f0.f319900a;
    }
}
