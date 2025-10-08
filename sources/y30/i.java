package y30;

import bv4.n0;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import di5.p;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.r;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes7.dex */
public final class i extends vh5.l implements p {

    /* renamed from: d */
    public Object f428889d;

    /* renamed from: e */
    public Object f428890e;

    /* renamed from: f */
    public Object f428891f;

    /* renamed from: g */
    public Object f428892g;

    /* renamed from: h */
    public Object f428893h;

    /* renamed from: i */
    public Object f428894i;

    /* renamed from: m */
    public Object f428895m;

    /* renamed from: n */
    public int f428896n;

    /* renamed from: o */
    public final /* synthetic */ l30.d f428897o;

    /* renamed from: p */
    public final /* synthetic */ l30.g f428898p;

    /* renamed from: q */
    public final /* synthetic */ List f428899q;

    /* renamed from: r */
    public final /* synthetic */ l30.d f428900r;

    /* renamed from: s */
    public final /* synthetic */ l30.d f428901s;

    /* renamed from: t */
    public final /* synthetic */ boolean f428902t;

    /* renamed from: u */
    public final /* synthetic */ l30.d f428903u;

    /* renamed from: v */
    public final /* synthetic */ on4.d f428904v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(l30.d dVar, l30.g gVar, List list, l30.d dVar2, l30.d dVar3, boolean z16, l30.d dVar4, on4.d dVar5, Continuation continuation) {
        super(2, continuation);
        this.f428897o = dVar;
        this.f428898p = gVar;
        this.f428899q = list;
        this.f428900r = dVar2;
        this.f428901s = dVar3;
        this.f428902t = z16;
        this.f428903u = dVar4;
        this.f428904v = dVar5;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i(this.f428897o, this.f428898p, this.f428899q, this.f428900r, this.f428901s, this.f428902t, this.f428903u, this.f428904v, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object next;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f428896n;
        if (i16 != 0) {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        l30.d dVar = this.f428897o;
        l30.g gVar = this.f428898p;
        List<l30.d> list = this.f428899q;
        l30.d dVar2 = this.f428900r;
        boolean z16 = this.f428902t;
        l30.d dVar3 = this.f428903u;
        on4.d dVar4 = this.f428904v;
        this.f428889d = dVar;
        this.f428890e = gVar;
        this.f428891f = list;
        this.f428892g = dVar2;
        l30.d dVar5 = this.f428901s;
        this.f428893h = dVar5;
        this.f428894i = dVar3;
        this.f428895m = dVar4;
        this.f428896n = 1;
        r rVar = new r(uh5.f.b(this), 1);
        rVar.j();
        h hVar = new h(gVar, dVar3, dVar4, dVar, list, dVar2, z16, rVar);
        ap4.g gVar2 = new ap4.g();
        gVar2.f8637c = hVar;
        gVar2.f8636b = 1;
        gVar2.f8639e = dVar.f295472g;
        if (gVar.f295491f == 1) {
            for (l30.d dVar6 : list) {
                if (dVar6.f295467b == l30.c.f295462h) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        if (((l30.d) next).f295467b == l30.c.f295464m) {
                            break;
                        }
                    }
                    l30.d dVar7 = (l30.d) next;
                    gVar2.f8635a = 1;
                    gVar2.f8640f = dVar2.f295472g;
                    gVar2.f8641g = dVar2.f295473h;
                    gVar2.f8638d = dVar6.f295472g;
                    if (dVar5 != null && dVar7 != null) {
                        gVar2.f8642h = dVar5.f295472g;
                        gVar2.f8643i = dVar7.f295472g;
                        gVar2.f8635a = 25;
                        gVar2.f8651q = 2;
                    }
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
        gVar2.f8635a = 2;
        String str = dVar2.f295472g;
        gVar2.f8640f = str;
        gVar2.f8641g = dVar2.f295473h;
        gVar2.f8638d = str;
        if (dVar5 != null) {
            gVar2.f8642h = dVar5.f295472g;
            gVar2.f8635a = 24;
            gVar2.f8651q = 1;
        }
        gVar2.f8650p = CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL;
        ((qo4.r) ((ro4.f) n0.c(ro4.f.class))).getClass();
        ap4.e eVar = new ap4.e();
        eVar.f8633m = z16;
        eVar.d(gVar2);
        rVar.l(new g(gVar, eVar));
        Object objI = rVar.i();
        uh5.a aVar2 = uh5.a.f373049d;
        return objI == aVar ? aVar : objI;
    }
}
