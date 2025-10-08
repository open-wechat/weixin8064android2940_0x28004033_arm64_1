package bd4;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import android.widget.ImageView;
import java.lang.reflect.InvocationTargetException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.p1;

/* loaded from: classes3.dex */
public final class x0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f14629d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f14630e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z0 f14631f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f14632g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ImageView f14633h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ View f14634i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(Bitmap bitmap, z0 z0Var, View view, ImageView imageView, View view2, Continuation continuation) {
        super(2, continuation);
        this.f14630e = bitmap;
        this.f14631f = z0Var;
        this.f14632g = view;
        this.f14633h = imageView;
        this.f14634i = view2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x0(this.f14630e, this.f14631f, this.f14632g, this.f14633h, this.f14634i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((x0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f14629d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            Bitmap bitmap = null;
            Bitmap bitmap2 = this.f14630e;
            if (bitmap2 != null) {
                View view = this.f14632g;
                int width = view.getWidth();
                int height = view.getHeight();
                this.f14631f.getClass();
                Bitmap bitmapK = com.tencent.mm.sdk.platformtools.x.k(width, height, Bitmap.Config.ARGB_8888, false);
                if (bitmapK != null) {
                    Bitmap bitmapS = com.tencent.mm.sdk.platformtools.x.S(bitmap2, 3);
                    if (width > 0 && bitmapS != null) {
                        Bitmap bitmapF0 = com.tencent.mm.sdk.platformtools.x.f0(bitmapS, bitmapS.getWidth(), (height * bitmapS.getWidth()) / width, true);
                        Canvas canvas = new Canvas(bitmapK);
                        canvas.drawBitmap(bitmapF0, (Rect) null, new Rect(0, 0, canvas.getWidth(), canvas.getHeight()), (Paint) null);
                    }
                    bitmap = bitmapK;
                }
            }
            Bitmap bitmap3 = bitmap;
            kotlinx.coroutines.o0 o0Var = p1.f293214a;
            f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            w0 w0Var = new w0(this.f14633h, this.f14634i, this.f14632g, bitmap3, null);
            this.f14629d = 1;
            if (kotlinx.coroutines.l.g(f3Var, w0Var, this) == aVar) {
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
