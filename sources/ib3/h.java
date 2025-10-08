package ib3;

import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import java.util.Arrays;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import oh5.f0;
import ph5.n0;
import vh5.l;

/* loaded from: classes10.dex */
public final class h extends l implements p {

    /* renamed from: d */
    public int f269205d;

    /* renamed from: e */
    public final /* synthetic */ a f269206e;

    /* renamed from: f */
    public final /* synthetic */ cc4.a f269207f;

    /* renamed from: g */
    public final /* synthetic */ i f269208g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(a aVar, cc4.a aVar2, i iVar, Continuation continuation) {
        super(2, continuation);
        this.f269206e = aVar;
        this.f269207f = aVar2;
        this.f269208g = iVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f269206e, this.f269207f, this.f269208g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f269205d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f269205d = 1;
            if (j1.b(50L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        a aVar2 = this.f269206e;
        List listD0 = n0.D0(n0.Q0(aVar2.f269185b), new g());
        StringBuilder sb6 = new StringBuilder();
        cc4.a aVar3 = this.f269207f;
        sb6.append(aVar3);
        sb6.append(" request ");
        String string = Arrays.toString(listD0.toArray(new Long[0]));
        o.f(string, "toString(...)");
        sb6.append(string);
        sb6.append(", size:[");
        sb6.append(aVar3.f22827a);
        sb6.append(',');
        sb6.append(aVar3.f22828b);
        sb6.append(']');
        m2.j("MicroMsg.ThumbCachedLoader", sb6.toString(), null);
        aVar2.f269186c.addAll(listD0);
        aVar2.f269185b.clear();
        o0 o0Var = p1.f293216c;
        f fVar = new f(this.f269206e, this.f269208g, this.f269207f, listD0, null);
        this.f269205d = 2;
        if (kotlinx.coroutines.l.g(o0Var, fVar, this) == aVar) {
            return aVar;
        }
        return f0.f319900a;
    }
}
