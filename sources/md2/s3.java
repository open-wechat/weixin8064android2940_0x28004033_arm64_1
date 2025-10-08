package md2;

import android.content.Context;
import com.tencent.mm.R;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import tw4.u7;

/* loaded from: classes.dex */
public final class s3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f304189d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s3(Context context, Continuation continuation) {
        super(2, continuation);
        this.f304189d = context;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s3(this.f304189d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        s3 s3Var = (s3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        s3Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        Context context = this.f304189d;
        u7.g(context, context.getString(R.string.d6c));
        return oh5.f0.f319900a;
    }
}
