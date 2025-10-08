package y62;

import android.widget.ImageView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class g4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f430701d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j4 f430702e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ImageView f430703f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g4(j4 j4Var, ImageView imageView, Continuation continuation) {
        super(2, continuation);
        this.f430702e = j4Var;
        this.f430703f = imageView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g4(this.f430702e, this.f430703f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f430701d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f430701d = 1;
            obj = this.f430702e.a(this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.f430703f.setImageBitmap(com.tencent.mm.graphics.e.c((String) obj));
        return oh5.f0.f319900a;
    }
}
