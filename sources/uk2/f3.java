package uk2;

import android.content.Context;
import android.widget.TextView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class f3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f373676d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextView f373677e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f373678f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f373679g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ float f373680h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f373681i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f3(TextView textView, String str, int i16, float f16, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f373677e = textView;
        this.f373678f = str;
        this.f373679g = i16;
        this.f373680h = f16;
        this.f373681i = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f3(this.f373677e, this.f373678f, this.f373679g, this.f373680h, this.f373681i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f373676d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            i3 i3Var = i3.f373753a;
            Context context = this.f373677e.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            String str = this.f373678f;
            int i17 = (int) (this.f373679g * this.f373680h);
            boolean z16 = !this.f373681i;
            this.f373676d = 1;
            obj = i3Var.p(context, str, i17, z16, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
