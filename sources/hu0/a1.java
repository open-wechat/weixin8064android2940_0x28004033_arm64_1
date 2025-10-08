package hu0;

import com.tencent.mm.sdk.coroutines.LifecycleScope;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class a1 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f264855d;

    /* renamed from: e */
    public final /* synthetic */ c1 f264856e;

    /* renamed from: f */
    public final /* synthetic */ dm.l f264857f;

    /* renamed from: g */
    public final /* synthetic */ e1 f264858g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(c1 c1Var, dm.l lVar, e1 e1Var, Continuation continuation) {
        super(2, continuation);
        this.f264856e = c1Var;
        this.f264857f = lVar;
        this.f264858g = e1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a1(this.f264856e, this.f264857f, this.f264858g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f264855d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        c1 c1Var = this.f264856e;
        dm.l lVar = this.f264857f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            String field_mediaId = lVar.field_mediaId;
            kotlin.jvm.internal.o.f(field_mediaId, "field_mediaId");
            n0 n0Var = new n0(field_mediaId, this.f264858g, lVar);
            this.f264855d = 1;
            obj = c1.I3(c1Var, n0Var, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 == 2) {
                    ResultKt.throwOnFailure(obj);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnMediaFSC", "add task " + lVar.field_mediaId + ", res:" + ((Boolean) obj).booleanValue() + ", size:" + lVar.field_totalLen + ", md5:" + lVar.field_filemd5 + ", now task count:" + c1Var.N3().size(), null);
        this.f264855d = 2;
        us4.i.d((LifecycleScope) ((oh5.n) c1Var.f264875i).getValue(), null, new t0(c1Var, null), 1, null);
        return f0Var == aVar ? aVar : f0Var;
    }
}
