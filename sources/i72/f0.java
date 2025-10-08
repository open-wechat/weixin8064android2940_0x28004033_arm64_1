package i72;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import tw4.u7;

/* loaded from: classes3.dex */
public final class f0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f267724d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ xd2.p f267725e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r0 f267726f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.l f267727g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f267728h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(m82.h hVar, Continuation continuation, xd2.p pVar, r0 r0Var, di5.l lVar, boolean z16) {
        super(2, continuation);
        this.f267724d = hVar;
        this.f267725e = pVar;
        this.f267726f = r0Var;
        this.f267727g = lVar;
        this.f267728h = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f0(this.f267724d, continuation, this.f267725e, this.f267726f, this.f267727g, this.f267728h);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        f0 f0Var = (f0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        f0Var.invokeSuspend(f0Var2);
        return f0Var2;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String str;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ch0.j jVar = ((m82.a) ((m82.b) this.f267724d).f303333b).f303331a;
        if (jVar == null || (str = jVar.f23799g) == null) {
            str = "";
        }
        int i16 = jVar != null ? jVar.f23798f : 0;
        int i17 = jVar != null ? jVar.f23797e : 0;
        xd2.p pVar = this.f267725e;
        if (pVar != null) {
            pVar.f422730l = 0;
        }
        if (str.length() > 0) {
            u7.g(this.f267726f.B3(), str);
        }
        di5.l lVar = this.f267727g;
        if (lVar != null) {
            lVar.invoke(Boolean.FALSE);
        }
        if (pVar != null) {
            zb2.h.f443354a.d(pVar.f422721c);
        }
        com.tencent.mm.sdk.platformtools.m2.j("AnchorMicTRTCController", "close pk response fail, errCode: " + i16 + " errMsg: " + str + " errType: " + i17 + " isAnchorSelfExit: " + this.f267728h, null);
        return oh5.f0.f319900a;
    }
}
