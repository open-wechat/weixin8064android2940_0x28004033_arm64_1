package os0;

import gf5.bs;
import gf5.fb;
import gf5.gb;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class b extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f321796d;

    /* renamed from: e */
    public final /* synthetic */ bs f321797e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.protobuf.g f321798f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(bs bsVar, com.tencent.mm.protobuf.g gVar, Continuation continuation) {
        super(2, continuation);
        this.f321797e = bsVar;
        this.f321798f = gVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b(this.f321797e, this.f321798f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f321796d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f321796d = 1;
            com.tencent.mm.modelbase.i iVar = new com.tencent.mm.modelbase.i();
            com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
            fb fbVar = new fb();
            fbVar.f239930d = this.f321797e;
            boolean[] zArr = fbVar.f239932f;
            zArr[2] = true;
            fbVar.f239931e = this.f321798f;
            zArr[3] = true;
            lVar.f66574a = fbVar;
            lVar.f66575b = new gb();
            lVar.f66577d = 18979;
            lVar.f66576c = "/cgi-bin/micromsg-bin/findergettranscriberesult";
            lVar.f66578e = 0;
            lVar.f66579f = 0;
            iVar.k(lVar.a());
            obj = ch0.h.b(iVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (fVar.b()) {
            return (gb) fVar.f66523d;
        }
        return null;
    }
}
