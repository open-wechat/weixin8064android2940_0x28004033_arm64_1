package p62;

import android.app.Activity;
import com.tencent.mm.ui.MMActivity;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import qb2.nc;
import wq4.cp3;
import wq4.jp1;
import wq4.kt1;
import wq4.ms0;
import wq4.r12;
import wq4.rv1;

/* loaded from: classes.dex */
public final class a5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f324614d;

    /* renamed from: e, reason: collision with root package name */
    public int f324615e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l8 f324616f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Continuation f324617g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f324618h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a5(l8 l8Var, Continuation continuation, int i16, Continuation continuation2) {
        super(2, continuation2);
        this.f324616f = l8Var;
        this.f324617g = continuation;
        this.f324618h = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a5(this.f324616f, this.f324617g, this.f324618h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objA;
        Continuation continuation;
        Object objA2;
        Continuation continuation2;
        jp1 jp1Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f324615e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            l8 l8Var = this.f324616f;
            boolean z16 = l8Var.f324936s1.f325027a;
            Continuation continuation3 = this.f324617g;
            if (z16) {
                Result.Companion companion = Result.INSTANCE;
                this.f324614d = continuation3;
                this.f324615e = 1;
                l8Var.getClass();
                th5.n nVar = new th5.n(uh5.f.b(this));
                zd2.x0 x0Var = (zd2.x0) nc.f334681a.i(zd2.x0.class);
                long j16 = (x0Var == null || (jp1Var = x0Var.f444317q) == null) ? 0L : jp1Var.getLong(0);
                r12 r12Var = l8Var.f324936s1.f325029c;
                long j17 = r12Var != null ? r12Var.getLong(4) : 0L;
                String str = l8Var.f324932q1;
                if (str == null) {
                    str = "";
                }
                int i17 = l8Var.f324929p0;
                ms0 ms0Var = new ms0();
                ms0Var.set(0, 11);
                r12 r12Var2 = new r12();
                r12Var2.set(4, Long.valueOf(j17));
                r12Var2.set(3, str);
                r12Var2.set(7, Integer.valueOf(i17));
                ms0Var.set(1, com.tencent.mm.protobuf.g.b(r12Var2.toByteArray()));
                ma5.g gVarJ = new rb2.f1(j16, j17, 11, ms0Var).j();
                gVarJ.K(new y4(l8Var, nVar));
                Activity context = l8Var.getContext();
                kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
                gVarJ.m((MMActivity) context);
                objA2 = nVar.a();
                if (objA2 == aVar) {
                    return aVar;
                }
                continuation2 = continuation3;
                continuation2.resumeWith(Result.m311constructorimpl(objA2));
            } else {
                Result.Companion companion2 = Result.INSTANCE;
                this.f324614d = continuation3;
                this.f324615e = 2;
                l8Var.getClass();
                th5.n nVar2 = new th5.n(uh5.f.b(this));
                ms0 ms0Var2 = new ms0();
                kt1 kt1Var = new kt1();
                ob obVar = l8Var.f324936s1;
                rv1 rv1Var = obVar.f325028b;
                kt1Var.set(0, rv1Var != null ? rv1Var.getString(4) : null);
                kt1Var.set(2, Integer.valueOf(l8Var.f324929p0));
                if (!kotlin.jvm.internal.o.b(l8Var.f324949y0, l8Var.f324932q1)) {
                    cp3 cp3Var = new cp3();
                    cp3Var.set(0, l8Var.f324932q1);
                    String str2 = l8Var.f324932q1;
                    cp3Var.set(1, Integer.valueOf(str2 == null || str2.length() == 0 ? 2 : 1));
                    kt1Var.set(1, cp3Var);
                }
                kt1Var.set(3, Integer.valueOf(this.f324618h));
                rv1 rv1Var2 = obVar.f325028b;
                kt1Var.set(4, Integer.valueOf(rv1Var2 != null ? rv1Var2.getInteger(18) : 0));
                ms0Var2.set(0, 10);
                ms0Var2.set(1, com.tencent.mm.protobuf.g.b(kt1Var.toByteArray()));
                ma5.g gVarJ2 = new rb2.f1(0L, 0L, 7, ms0Var2).j();
                gVarJ2.K(new z4(nVar2));
                Activity context2 = l8Var.getContext();
                kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
                gVarJ2.m((MMActivity) context2);
                objA = nVar2.a();
                if (objA == aVar) {
                    return aVar;
                }
                continuation = continuation3;
                continuation.resumeWith(Result.m311constructorimpl(objA));
            }
        } else if (i16 == 1) {
            continuation2 = (Continuation) this.f324614d;
            ResultKt.throwOnFailure(obj);
            objA2 = obj;
            continuation2.resumeWith(Result.m311constructorimpl(objA2));
        } else {
            if (i16 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            continuation = (Continuation) this.f324614d;
            ResultKt.throwOnFailure(obj);
            objA = obj;
            continuation.resumeWith(Result.m311constructorimpl(objA));
        }
        return oh5.f0.f319900a;
    }
}
