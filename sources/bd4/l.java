package bd4;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tencent.mm.R;
import java.lang.reflect.InvocationTargetException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.p1;

/* loaded from: classes3.dex */
public final class l extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f14576d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageView f14577e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(ImageView imageView, Continuation continuation) {
        super(2, continuation);
        this.f14577e = imageView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l(this.f14577e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f14576d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            ImageView imageView = this.f14577e;
            Bitmap bitmapA0 = com.tencent.mm.sdk.platformtools.x.a0(R.drawable.f38954ch5, null, null, null, false, 0.0f, imageView.getWidth(), imageView.getHeight());
            kotlinx.coroutines.o0 o0Var = p1.f293214a;
            f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            k kVar = new k(imageView, bitmapA0, null);
            this.f14576d = 1;
            if (kotlinx.coroutines.l.g(f3Var, kVar, this) == aVar) {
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
