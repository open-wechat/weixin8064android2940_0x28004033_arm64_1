package i72;

import android.content.Context;
import dz0.w6;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import pp2.f5;
import tw4.u7;
import wq4.aj1;
import wq4.xx1;

/* loaded from: classes.dex */
public final class a3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f267672d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m82.h f267673e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ qp2.f f267674f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.l f267675g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ m3 f267676h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f267677i;

    /* renamed from: m, reason: collision with root package name */
    public Object f267678m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a3(m82.h hVar, Continuation continuation, qp2.f fVar, di5.l lVar, m3 m3Var, String str) {
        super(2, continuation);
        this.f267673e = hVar;
        this.f267674f = fVar;
        this.f267675g = lVar;
        this.f267676h = m3Var;
        this.f267677i = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a3(this.f267673e, continuation, this.f267674f, this.f267675g, this.f267676h, this.f267677i);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        xx1 xx1Var;
        String string;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f267672d;
        di5.l lVar = this.f267675g;
        qp2.f fVar = this.f267674f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            xx1 xx1Var2 = (xx1) ((m82.i) this.f267673e).f303345b;
            com.tencent.mm.protobuf.g byteString = xx1Var2.getByteString(1);
            m3 m3Var = this.f267676h;
            if (byteString == null && ((aj1) xx1Var2.getCustom(4)) != null) {
                aj1 aj1Var = (aj1) xx1Var2.getCustom(4);
                if (aj1Var != null && (string = aj1Var.getString(1)) != null) {
                    u7.makeText(m3Var.B3(), string, 0).show();
                }
                fVar.b();
                lVar.invoke(Boolean.FALSE);
                return oh5.f0.f319900a;
            }
            f5 f5Var = (f5) bv4.n0.c(f5.class);
            Context contextB3 = m3Var.B3();
            com.tencent.mm.protobuf.g byteString2 = xx1Var2.getByteString(1);
            byte[] bArrG = byteString2 != null ? byteString2.g() : null;
            if (bArrG == null) {
                bArrG = new byte[0];
            }
            this.f267678m = xx1Var2;
            this.f267672d = 1;
            Object objMf = ((w6) f5Var).mf(contextB3, bArrG, this.f267677i, this);
            if (objMf == aVar) {
                return aVar;
            }
            xx1Var = xx1Var2;
            obj = objMf;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xx1Var = (xx1) this.f267678m;
            ResultKt.throwOnFailure(obj);
        }
        oh5.l lVar2 = (oh5.l) obj;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLivePayMicControl", "addPayPriceRequest success, pay result: " + lVar2 + " session_id: " + xx1Var.getString(3), null);
        fVar.b();
        lVar.invoke(lVar2.f319907d);
        return oh5.f0.f319900a;
    }
}
