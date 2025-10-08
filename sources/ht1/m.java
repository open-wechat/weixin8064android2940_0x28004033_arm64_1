package ht1;

import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.v3;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y3;
import oh5.f0;

/* loaded from: classes4.dex */
public final class m extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f264793d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n f264794e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f264795f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f264796g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(n nVar, String str, String str2, Continuation continuation) {
        super(2, continuation);
        this.f264794e = nVar;
        this.f264795f = str;
        this.f264796g = str2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m(this.f264794e, this.f264795f, this.f264796g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objB;
        di5.l lVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f264793d;
        f0 f0Var = f0.f319900a;
        n nVar = this.f264794e;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                l lVar2 = new l(this.f264795f, null);
                this.f264793d = 1;
                objB = y3.b(10000L, lVar2, this);
                if (objB == aVar) {
                    return aVar;
                }
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objB = obj;
            }
            pp.f fVar = (pp.f) objB;
            nVar.f264800d = fVar.f329296f;
            m2.j("MicroMsg.SpringLuckyEggHelper", "should play lucky egg:" + fVar.f329295e + " interval=" + nVar.f264800d + ", traceId=" + fVar.f329294d, null);
            if (fVar.f329295e == 1 && (lVar = nVar.f264801e) != null) {
                lVar.invoke(new jt1.b(this.f264795f, fVar.f329294d, this.f264796g, true, fVar.f329296f, null, 32, null));
            }
            return f0Var;
        } catch (a e16) {
            m2.s("MicroMsg.SpringLuckyEggHelper", "Unable to check if we can show lucky egg: " + e16.getMessage(), null);
            return f0Var;
        } catch (v3 unused) {
            m2.s("MicroMsg.SpringLuckyEggHelper", "Timeout to check can show luck egg", null);
            return f0Var;
        } finally {
            nVar.f264801e = null;
        }
    }
}
