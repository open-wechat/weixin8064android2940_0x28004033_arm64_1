package oe2;

import android.graphics.Bitmap;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class f1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f318933d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ zk5.w f318934e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Bitmap f318935f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Bitmap f318936g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(zk5.w wVar, Bitmap bitmap, Bitmap bitmap2, Continuation continuation) {
        super(2, continuation);
        this.f318934e = wVar;
        this.f318935f = bitmap;
        this.f318936g = bitmap2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f1(this.f318934e, this.f318935f, this.f318936g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f318933d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            Bitmap bitmap = this.f318935f;
            if (bitmap == null) {
                Bitmap originBitmap = this.f318936g;
                kotlin.jvm.internal.o.f(originBitmap, "$originBitmap");
                bitmap = originBitmap;
            }
            this.f318933d = 1;
            if (this.f318934e.p(bitmap, this) == aVar) {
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
