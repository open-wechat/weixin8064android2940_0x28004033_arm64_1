package bd4;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import java.lang.reflect.InvocationTargetException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.p1;

/* loaded from: classes3.dex */
public final class n0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f14586d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageView f14587e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f14588f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(ImageView imageView, View view, Continuation continuation) {
        super(2, continuation);
        this.f14587e = imageView;
        this.f14588f = view;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n0(this.f14587e, this.f14588f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f14586d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            ImageView imageView = this.f14587e;
            Bitmap bitmapA0 = com.tencent.mm.sdk.platformtools.x.a0(R.drawable.f38954ch5, null, null, null, false, 0.0f, imageView.getWidth(), imageView.getHeight());
            kotlinx.coroutines.o0 o0Var = p1.f293214a;
            f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            m0 m0Var = new m0(imageView, this.f14588f, bitmapA0, null);
            this.f14586d = 1;
            if (kotlinx.coroutines.l.g(f3Var, m0Var, this) == aVar) {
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
