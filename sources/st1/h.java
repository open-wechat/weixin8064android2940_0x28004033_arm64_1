package st1;

import di5.p;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.r;
import kotlinx.coroutines.x0;
import l65.k;
import oh5.f0;
import vh5.l;

/* loaded from: classes10.dex */
public final class h extends l implements p {

    /* renamed from: d */
    public Object f358878d;

    /* renamed from: e */
    public Object f358879e;

    /* renamed from: f */
    public Object f358880f;

    /* renamed from: g */
    public Object f358881g;

    /* renamed from: h */
    public Object f358882h;

    /* renamed from: i */
    public Object f358883i;

    /* renamed from: m */
    public int f358884m;

    /* renamed from: n */
    public /* synthetic */ Object f358885n;

    /* renamed from: o */
    public final /* synthetic */ k f358886o;

    /* renamed from: p */
    public final /* synthetic */ List f358887p;

    /* renamed from: q */
    public final /* synthetic */ com.tencent.mm.plugin.gif.a f358888q;

    /* renamed from: r */
    public final /* synthetic */ i f358889r;

    /* renamed from: s */
    public final /* synthetic */ ByteBuffer f358890s;

    /* renamed from: t */
    public final /* synthetic */ Set f358891t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(k kVar, List list, com.tencent.mm.plugin.gif.a aVar, i iVar, ByteBuffer byteBuffer, Set set, Continuation continuation) {
        super(2, continuation);
        this.f358886o = kVar;
        this.f358887p = list;
        this.f358888q = aVar;
        this.f358889r = iVar;
        this.f358890s = byteBuffer;
        this.f358891t = set;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        h hVar = new h(this.f358886o, this.f358887p, this.f358888q, this.f358889r, this.f358890s, this.f358891t, continuation);
        hVar.f358885n = obj;
        return hVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f358884m;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            x0 x0Var = (x0) this.f358885n;
            List list = this.f358887p;
            com.tencent.mm.plugin.gif.a aVar2 = this.f358888q;
            i iVar = this.f358889r;
            ByteBuffer byteBuffer = this.f358890s;
            Set set = this.f358891t;
            this.f358885n = x0Var;
            k kVar = this.f358886o;
            this.f358878d = kVar;
            this.f358879e = list;
            this.f358880f = aVar2;
            this.f358881g = iVar;
            this.f358882h = byteBuffer;
            this.f358883i = set;
            this.f358884m = 1;
            r rVar = new r(uh5.f.b(this), 1);
            rVar.j();
            rVar.l(new e(kVar, aVar2));
            kVar.a(list, new g(iVar, byteBuffer, aVar2, x0Var, set, list, rVar));
            if (rVar.i() == aVar) {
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
