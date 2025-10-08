package os0;

import gf5.ms;
import gf5.ns;
import gf5.zr;
import java.util.LinkedList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes8.dex */
public final class c extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f321811d;

    /* renamed from: e */
    public final /* synthetic */ zr f321812e;

    /* renamed from: f */
    public final /* synthetic */ boolean f321813f;

    /* renamed from: g */
    public final /* synthetic */ List f321814g;

    /* renamed from: h */
    public final /* synthetic */ String f321815h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(zr zrVar, boolean z16, List list, String str, Continuation continuation) {
        super(2, continuation);
        this.f321812e = zrVar;
        this.f321813f = z16;
        this.f321814g = list;
        this.f321815h = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c(this.f321812e, this.f321813f, this.f321814g, this.f321815h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f321811d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f321811d = 1;
            com.tencent.mm.modelbase.i iVar = new com.tencent.mm.modelbase.i();
            com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
            ms msVar = new ms();
            msVar.f242518d = this.f321812e;
            boolean[] zArr = msVar.f242522h;
            zArr[2] = true;
            msVar.f242519e = this.f321813f;
            zArr[3] = true;
            msVar.f242520f = new LinkedList(this.f321814g);
            zArr[4] = true;
            msVar.f242521g = this.f321815h;
            zArr[5] = true;
            lVar.f66574a = msVar;
            lVar.f66575b = new ns();
            lVar.f66577d = 8337;
            lVar.f66576c = "/cgi-bin/micromsg-bin/findertranscribe";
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
            return (ns) fVar.f66523d;
        }
        return null;
    }
}
