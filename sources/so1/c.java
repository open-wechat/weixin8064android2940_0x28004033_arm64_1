package so1;

import android.util.Size;
import com.tencent.mm.plugin.cloudvoip.cloudvoice.service.y2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes13.dex */
public final class c extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f357677d;

    /* renamed from: e */
    public final /* synthetic */ uo1.b f357678e;

    /* renamed from: f */
    public final /* synthetic */ k f357679f;

    /* renamed from: g */
    public final /* synthetic */ zo1.c f357680g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(uo1.b bVar, k kVar, zo1.c cVar, Continuation continuation) {
        super(2, continuation);
        this.f357678e = bVar;
        this.f357679f = kVar;
        this.f357680g = cVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c(this.f357678e, this.f357679f, this.f357680g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f357677d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            uo1.c cVarA = this.f357678e.a();
            if (cVarA == null) {
                return null;
            }
            xo1.d dVar = this.f357679f.f357715f;
            y2 y2Var = (y2) cVarA;
            Size drawSize = y2Var.getRenderSize();
            int scaleType = y2Var.getScaleType();
            zo1.c cVar = this.f357680g;
            kotlin.jvm.internal.o.g(cVar, "<this>");
            kotlin.jvm.internal.o.g(drawSize, "drawSize");
            xo1.e eVar = new xo1.e(xo1.g.a(cVar.f446506b, 0, 0, 0, false, scaleType, 15, null), drawSize, cVar.f446507c);
            this.f357677d = 1;
            obj = dVar.c(eVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return (xo1.f) obj;
    }
}
