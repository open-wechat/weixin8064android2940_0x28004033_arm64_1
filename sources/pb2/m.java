package pb2;

import ah0.v;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import wq4.ws1;
import y62.ok;
import y62.wk;

/* loaded from: classes3.dex */
public final class m extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f326372d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o f326373e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ok f326374f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ws1 f326375g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.l f326376h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(o oVar, ok okVar, ws1 ws1Var, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f326373e = oVar;
        this.f326374f = okVar;
        this.f326375g = ws1Var;
        this.f326376h = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m(this.f326373e, this.f326374f, this.f326375g, this.f326376h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f326372d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            wk wkVar = (wk) this.f326373e.controller(wk.class);
            if (wkVar != null) {
                ok okVar = this.f326374f;
                ws1 ws1Var = this.f326375g;
                boolean zY = v.y(ws1Var.f413674g, 1);
                di5.l lVar = this.f326376h;
                this.f326372d = 1;
                if (wkVar.P3(okVar, ws1Var, zY, true, lVar, this) == aVar) {
                    return aVar;
                }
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
