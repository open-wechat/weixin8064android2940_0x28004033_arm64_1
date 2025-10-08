package od2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.gq1;
import wq4.sq1;
import wq4.xq1;

/* loaded from: classes9.dex */
public final class s7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f318546d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y7 f318547e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ x4 f318548f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.x0 f318549g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ h7 f318550h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ sq1 f318551i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s7(y7 y7Var, x4 x4Var, kotlinx.coroutines.x0 x0Var, h7 h7Var, sq1 sq1Var, Continuation continuation) {
        super(2, continuation);
        this.f318547e = y7Var;
        this.f318548f = x4Var;
        this.f318549g = x0Var;
        this.f318550h = h7Var;
        this.f318551i = sq1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s7(this.f318547e, this.f318548f, this.f318549g, this.f318550h, this.f318551i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objC4;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f318546d;
        x4 x4Var = this.f318548f;
        y7 y7Var = this.f318547e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            k72.r0 r0Var = y7Var.f318732i;
            xq1 xq1Var = new xq1();
            xq1Var.f414548d = 2;
            this.f318546d = 1;
            objC4 = r0Var.c4(x4Var, xq1Var, this);
            if (objC4 == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
            objC4 = obj;
        }
        gq1 gq1Var = (gq1) objC4;
        if (gq1Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveRequestSongPlayListAdapter", "Request item done", null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("FinderLiveRequestSongPlayListAdapter", "Request item failed", null);
        }
        kotlinx.coroutines.x0 x0Var = this.f318549g;
        if (x0Var != null) {
            kotlinx.coroutines.l.d(x0Var, null, null, new q7(this.f318550h, this.f318547e, this.f318551i, this.f318548f, null), 3, null);
        }
        if (gq1Var != null) {
            k72.r0 r0Var2 = y7Var.f318732i;
            r7 r7Var = new r7(y7Var, x4Var, this.f318550h, this.f318551i);
            this.f318546d = 2;
            if (r0Var2.P3(x4Var, gq1Var, r7Var, this) == aVar) {
                return aVar;
            }
        }
        return oh5.f0.f319900a;
    }
}
