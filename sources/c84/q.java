package c84;

import com.tencent.mm.sdk.platformtools.m2;
import gf5.cc0;
import gf5.fz;
import gf5.hc0;
import gf5.kb0;
import gf5.sy;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import oh5.f0;
import y64.v;

/* loaded from: classes9.dex */
public final class q extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f20889d;

    /* renamed from: e */
    public int f20890e;

    /* renamed from: f */
    public final /* synthetic */ hc0 f20891f;

    /* renamed from: g */
    public final /* synthetic */ r f20892g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(hc0 hc0Var, r rVar, Continuation continuation) {
        super(2, continuation);
        this.f20891f = hc0Var;
        this.f20892g = rVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q(this.f20891f, this.f20892g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((q) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objG;
        kb0 kb0Var;
        sy syVarG;
        sy syVarG2;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f20890e;
        f0 f0Var = f0.f319900a;
        r rVar = this.f20892g;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kb0 kb0VarB = this.f20891f.b();
            kotlin.jvm.internal.o.f(kb0VarB, "getPlayingItem(...)");
            fz fzVarD = kb0VarB.d();
            String tid = (fzVarD == null || (syVarG2 = fzVarD.g()) == null) ? null : syVarG2.getTid();
            String str = tid == null ? "" : tid;
            fz fzVarD2 = kb0VarB.d();
            String strB = (fzVarD2 == null || (syVarG = fzVarD2.g()) == null) ? null : syVarG.b();
            String str2 = strB == null ? "" : strB;
            if (!(str.length() == 0)) {
                if (!(str2.length() == 0)) {
                    o0 o0Var = p1.f293216c;
                    p pVar = new p(this.f20892g, str, str2, kb0VarB, null);
                    this.f20889d = kb0VarB;
                    this.f20890e = 1;
                    objG = kotlinx.coroutines.l.g(o0Var, pVar, this);
                    if (objG == aVar) {
                        return aVar;
                    }
                    kb0Var = kb0VarB;
                }
            }
            a84.a aVar2 = rVar.f20893a;
            if (aVar2 != null) {
                a84.a.a(aVar2, 12, null, 2, null);
            }
            return f0Var;
        }
        if (i16 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kb0Var = (kb0) this.f20889d;
        ResultKt.throwOnFailure(obj);
        objG = obj;
        r64.a aVar3 = (r64.a) objG;
        if (aVar3 == null) {
            a84.a aVar4 = rVar.f20893a;
            if (aVar4 != null) {
                a84.a.a(aVar4, 12, null, 2, null);
            }
            return f0Var;
        }
        String str3 = aVar3.f342882r;
        if (str3 == null || str3.length() == 0) {
            aVar3.f342882r = aVar3.f342866b;
        }
        rVar.f20899g = kb0Var;
        rVar.getClass();
        String url = aVar3.f342885u;
        kotlin.jvm.internal.o.f(url, "url");
        aVar3.f342871g *= 1000;
        v vVar = (v) rVar.f20902j;
        vVar.B(aVar3);
        rVar.f20894b = aVar3.f342871g;
        vVar.f432468k = true;
        kb0 kb0Var2 = rVar.f20899g;
        if (kb0Var2 == null) {
            kotlin.jvm.internal.o.o("mPlayingItem");
            throw null;
        }
        long j16 = kb0Var2.c() != null ? r2.f238922e * 1000 : 0L;
        kb0 kb0Var3 = rVar.f20899g;
        if (kb0Var3 == null) {
            kotlin.jvm.internal.o.o("mPlayingItem");
            throw null;
        }
        cc0 cc0VarC = kb0Var3.c();
        float f16 = cc0VarC != null ? cc0VarC.f238921d : 1.0f;
        m2.j(rVar.f20904l, "real call startPlay decryptionKey:" + rVar.f20900h, null);
        rVar.f20897e = false;
        vVar.G(new l(rVar, j16, f16));
        vVar.d(rVar.f20900h);
        return f0Var;
    }
}
