package s72;

import android.content.res.Resources;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.u36;

/* loaded from: classes2.dex */
public final class n2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f353146d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f353147e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p2 f353148f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f353149g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n2(kotlin.jvm.internal.h0 h0Var, p2 p2Var, kotlin.jvm.internal.h0 h0Var2, Continuation continuation) {
        super(2, continuation);
        this.f353147e = h0Var;
        this.f353148f = p2Var;
        this.f353149g = h0Var2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n2(this.f353147e, this.f353148f, this.f353149g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f353146d;
        p2 p2Var = this.f353148f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            long integer = ((u36) this.f353147e.f292782d) != null ? r8.getInteger(0) : 0L;
            com.tencent.mm.sdk.platformtools.m2.j(p2Var.f353211e, "[onFocusFeedCenter] type(1), delay=" + integer, null);
            this.f353146d = 1;
            if (kotlinx.coroutines.j1.b(integer, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        p2.M3(p2Var, ((Number) this.f353149g.f292782d).intValue());
        return oh5.f0.f319900a;
    }
}
