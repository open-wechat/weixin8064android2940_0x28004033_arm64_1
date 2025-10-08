package tl1;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes4.dex */
public final class p extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f365410d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s f365411e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z f365412f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f365413g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(s sVar, z zVar, long j16, Continuation continuation) {
        super(2, continuation);
        this.f365411e = sVar;
        this.f365412f = zVar;
        this.f365413g = j16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p(this.f365411e, this.f365412f, this.f365413g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f365410d;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                zk5.w wVar = (zk5.w) ((oh5.n) this.f365411e.f365417d).getValue();
                z zVar = this.f365412f;
                this.f365410d = 1;
                if (wVar.p(zVar, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            m2.j("MicroMsg.ReliableSync.Service", "addSyncTask launch add end session:" + this.f365413g, null);
        } catch (Throwable th6) {
            m2.n("MicroMsg.ReliableSync.Service", th6, "addSyncTask send err", new Object[0]);
        }
        return f0.f319900a;
    }
}
