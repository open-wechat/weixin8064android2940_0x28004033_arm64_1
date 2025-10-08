package t32;

import android.graphics.Bitmap;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class e1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f360423d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ zk5.w f360424e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Bitmap f360425f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(zk5.w wVar, Bitmap bitmap, Continuation continuation) {
        super(2, continuation);
        this.f360424e = wVar;
        this.f360425f = bitmap;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e1(this.f360424e, this.f360425f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f360423d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f360423d = 1;
            if (this.f360424e.p(this.f360425f, this) == aVar) {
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
