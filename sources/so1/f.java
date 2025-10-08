package so1;

import android.util.Size;
import com.tencent.mm.plugin.cloudvoip.cloudvoice.service.y2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import oh5.f0;

/* loaded from: classes13.dex */
public final class f extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f357689d;

    /* renamed from: e */
    public /* synthetic */ Object f357690e;

    /* renamed from: f */
    public final /* synthetic */ k f357691f;

    /* renamed from: g */
    public final /* synthetic */ yo1.c f357692g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(k kVar, yo1.c cVar, Continuation continuation) {
        super(2, continuation);
        this.f357691f = kVar;
        this.f357692g = cVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        f fVar = new f(this.f357691f, this.f357692g, continuation);
        fVar.f357690e = obj;
        return fVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f) create((uo1.b) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f357689d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            uo1.c cVarA = ((uo1.b) this.f357690e).a();
            if (cVarA == null) {
                return null;
            }
            vo1.d dVar = this.f357691f.f357716g;
            Size drawSize = ((y2) cVarA).getRenderSize();
            yo1.c cVar = this.f357692g;
            kotlin.jvm.internal.o.g(cVar, "<this>");
            kotlin.jvm.internal.o.g(drawSize, "drawSize");
            xo1.g gVar = cVar.f438129c;
            if (gVar == null) {
                gVar = new xo1.g(0, 0, 0, false, 0, 24, null);
            }
            vo1.e eVar = new vo1.e(gVar, drawSize, cVar.f438128b.f298746e, true);
            this.f357689d = 1;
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
        return (vo1.f) obj;
    }
}
