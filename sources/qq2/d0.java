package qq2;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes7.dex */
public final class d0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f339038d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h0 f339039e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f339040f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f339041g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(h0 h0Var, Context context, String str, Continuation continuation) {
        super(2, continuation);
        this.f339039e = h0Var;
        this.f339040f = context;
        this.f339041g = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d0(this.f339039e, this.f339040f, this.f339041g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f339038d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            Context context = this.f339040f;
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
            this.f339038d = 1;
            if (this.f339039e.Na((AppCompatActivity) context, this.f339041g, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
