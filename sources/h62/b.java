package h62;

import bv4.n0;
import com.tencent.mm.feature.finder.live.v4;
import java.util.LinkedList;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import wq4.m22;

/* loaded from: classes13.dex */
public final class b extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f259236d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f259237e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m22 f259238f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(g gVar, m22 m22Var, Continuation continuation) {
        super(2, continuation);
        this.f259237e = gVar;
        this.f259238f = m22Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b(this.f259237e, this.f259238f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f259236d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            g gVar = this.f259237e;
            LinkedList list = this.f259238f.getList(0);
            kotlin.jvm.internal.o.f(list, "getBubble_list(...)");
            Map mapC3 = this.f259237e.C3();
            kotlin.jvm.internal.o.f(mapC3, "access$getStickerBubbleCache(...)");
            dd2.x xVar = (dd2.x) ((oh5.n) ((v4) n0.c(v4.class)).A).getValue();
            this.f259236d = 1;
            if (g.A3(gVar, "loadBubbleResource", list, mapC3, xVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0.f319900a;
    }
}
