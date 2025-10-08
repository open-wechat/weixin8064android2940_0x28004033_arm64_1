package pb3;

import com.tencent.mm.plugin.mvvmlist.MvvmList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.y0;
import kotlinx.coroutines.x0;

/* loaded from: classes4.dex */
public final class n extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f326454d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MvvmList f326455e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k f326456f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f326457g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ n0 f326458h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(MvvmList mvvmList, k kVar, int i16, n0 n0Var, Continuation continuation) {
        super(2, continuation);
        this.f326455e = mvvmList;
        this.f326456f = kVar;
        this.f326457g = i16;
        this.f326458h = n0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n(this.f326455e, this.f326456f, this.f326457g, this.f326458h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f326454d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            MvvmList mvvmList = this.f326455e;
            mvvmList.j(true);
            k kVar = k.f326436h;
            k kVar2 = this.f326456f;
            if (kVar2 == kVar) {
                mvvmList.f143240p.clear();
            }
            mvvmList.f143231d.onCreate();
            ah0.v.V(new l(mvvmList));
            mvvmList.g(new qb3.o(qb3.p.f335234e, null), 0);
            qb3.f fVar = mvvmList.f143231d;
            us4.i iVar = mvvmList.f143234g;
            int size = mvvmList.f143240p.size();
            n0 n0Var = this.f326458h;
            kotlinx.coroutines.flow.j jVarQ = kotlinx.coroutines.flow.l.q(fVar.a(iVar, new qb3.c(this.f326457g, size, n0Var.f326460b, n0Var.f326462d)), 1);
            m mVar = new m(mvvmList, kVar2, n0Var);
            this.f326454d = 1;
            if (((y0) jVarQ).a(mVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
