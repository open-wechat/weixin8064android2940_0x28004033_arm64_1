package so1;

import android.util.Size;
import com.tencent.mm.plugin.cloudvoip.cloudvoice.service.y2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import oh5.f0;

/* loaded from: classes13.dex */
public final class g extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f357693d;

    /* renamed from: e */
    public Object f357694e;

    /* renamed from: f */
    public int f357695f;

    /* renamed from: g */
    public /* synthetic */ Object f357696g;

    /* renamed from: h */
    public final /* synthetic */ k f357697h;

    /* renamed from: i */
    public final /* synthetic */ o f357698i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(k kVar, o oVar, Continuation continuation) {
        super(2, continuation);
        this.f357697h = kVar;
        this.f357698i = oVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        g gVar = new g(this.f357697h, this.f357698i, continuation);
        gVar.f357696g = obj;
        return gVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g) create((uo1.b) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        o oVar;
        Object objC;
        Size drawSize;
        xo1.d dVar;
        Object objC2;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f357695f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            uo1.c cVarA = ((uo1.b) this.f357696g).a();
            if (cVarA == null) {
                return null;
            }
            k kVar = this.f357697h;
            xo1.d dVar2 = kVar.f357715f;
            Size renderSize = ((y2) cVarA).getRenderSize();
            oVar = this.f357698i;
            String str = ((l) oVar).f357717a;
            this.f357696g = renderSize;
            this.f357693d = oVar;
            this.f357694e = dVar2;
            this.f357695f = 1;
            objC = kVar.f357712c.c(str, this);
            if (objC == aVar) {
                return aVar;
            }
            drawSize = renderSize;
            dVar = dVar2;
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objC2 = obj;
                return (xo1.f) objC2;
            }
            dVar = (xo1.d) this.f357694e;
            o oVar2 = (o) this.f357693d;
            drawSize = (Size) this.f357696g;
            ResultKt.throwOnFailure(obj);
            oVar = oVar2;
            objC = obj;
        }
        yo1.e yuvTextureGroupWrapper = (yo1.e) objC;
        kotlin.jvm.internal.o.g(oVar, "<this>");
        kotlin.jvm.internal.o.g(drawSize, "drawSize");
        kotlin.jvm.internal.o.g(yuvTextureGroupWrapper, "yuvTextureGroupWrapper");
        xo1.g gVar = yuvTextureGroupWrapper.f438138f;
        if (gVar == null) {
            gVar = new xo1.g(0, 0, 0, false, 0, 24, null);
        }
        xo1.e eVar = new xo1.e(gVar, drawSize, yuvTextureGroupWrapper);
        this.f357696g = null;
        this.f357693d = null;
        this.f357694e = null;
        this.f357695f = 2;
        objC2 = dVar.c(eVar, this);
        if (objC2 == aVar) {
            return aVar;
        }
        return (xo1.f) objC2;
    }
}
