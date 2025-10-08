package md2;

import android.content.Context;
import com.tencent.mm.R;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class g2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f304044d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f304045e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f304046f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(kotlin.jvm.internal.h0 h0Var, Context context, Continuation continuation) {
        super(2, continuation);
        this.f304045e = h0Var;
        this.f304046f = context;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g2(this.f304045e, this.f304046f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f304044d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f304044d = 1;
            if (kotlinx.coroutines.j1.b(1000L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Context context = this.f304046f;
        this.f304045e.f292782d = com.tencent.mm.ui.widget.dialog.r3.g(context, context.getString(R.string.ggc), false, 0, null);
        return oh5.f0.f319900a;
    }
}
