package od2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.gq1;
import wq4.sq1;

/* loaded from: classes6.dex */
public final class v7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f318640d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y7 f318641e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ sq1 f318642f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v7(y7 y7Var, sq1 sq1Var, Continuation continuation) {
        super(2, continuation);
        this.f318641e = y7Var;
        this.f318642f = sq1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v7(this.f318641e, this.f318642f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((v7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f318640d;
        y7 y7Var = this.f318641e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            k72.r0 r0Var = y7Var.f318732i;
            this.f318640d = 1;
            obj = r0Var.X3(2, this.f318642f, false, this);
            if (obj == aVar) {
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
        }
        if (((gq1) obj) != null) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveRequestSongPlayListAdapter", "Delete item done", null);
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            u7 u7Var = new u7(y7Var, null);
            this.f318640d = 2;
            if (kotlinx.coroutines.l.g(f3Var, u7Var, this) == aVar) {
                return aVar;
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("FinderLiveRequestSongPlayListAdapter", "Delete item failed", null);
        }
        return oh5.f0.f319900a;
    }
}
