package h62;

import bv4.n0;
import com.tencent.mm.feature.finder.live.v4;
import java.util.LinkedList;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import wq4.n22;

/* loaded from: classes13.dex */
public final class c extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f259239d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f259240e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n22 f259241f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(g gVar, n22 n22Var, Continuation continuation) {
        super(2, continuation);
        this.f259240e = gVar;
        this.f259241f = n22Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c(this.f259240e, this.f259241f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f259239d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            g gVar = this.f259240e;
            LinkedList list = this.f259241f.getList(0);
            kotlin.jvm.internal.o.f(list, "getFont_list(...)");
            Map mapE3 = this.f259240e.E3();
            kotlin.jvm.internal.o.f(mapE3, "access$getStickerFontCache(...)");
            dd2.y yVar = (dd2.y) ((oh5.n) ((v4) n0.c(v4.class)).B).getValue();
            this.f259239d = 1;
            if (g.A3(gVar, "loadFontResource", list, mapE3, yVar, this) == aVar) {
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
