package tq0;

import com.tencent.maas.moviecomposing.segments.Segment;
import com.tencent.mm.vfs.r6;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes6.dex */
public final class d extends l implements p {

    /* renamed from: d */
    public int f366516d;

    /* renamed from: e */
    public final /* synthetic */ g f366517e;

    /* renamed from: f */
    public final /* synthetic */ Segment f366518f;

    /* renamed from: g */
    public final /* synthetic */ do0.e f366519g;

    /* renamed from: h */
    public final /* synthetic */ r6 f366520h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(g gVar, Segment segment, do0.e eVar, r6 r6Var, Continuation continuation) {
        super(2, continuation);
        this.f366517e = gVar;
        this.f366518f = segment;
        this.f366519g = eVar;
        this.f366520h = r6Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d(this.f366517e, this.f366518f, this.f366519g, this.f366520h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f366516d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            g gVar = this.f366517e;
            Segment segment = this.f366518f;
            do0.e eVar = this.f366519g;
            String str = eVar.f215123b;
            String str2 = eVar.f215124c;
            String strO = this.f366520h.o();
            o.f(strO, "getAbsolutePath(...)");
            this.f366516d = 1;
            if (g.h(gVar, segment, str, str2, strO, this) == aVar) {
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
