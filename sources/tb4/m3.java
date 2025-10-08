package tb4;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class m3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f363193d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f363194e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f363195f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Matrix f363196g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m3(kotlin.jvm.internal.h0 h0Var, int i16, int i17, Matrix matrix, Continuation continuation) {
        super(2, continuation);
        this.f363193d = h0Var;
        this.f363194e = i16;
        this.f363195f = i17;
        this.f363196g = matrix;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m3(this.f363193d, this.f363194e, this.f363195f, this.f363196g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        kotlin.jvm.internal.h0 h0Var = this.f363193d;
        Object obj2 = h0Var.f292782d;
        Bitmap bitmap = (Bitmap) obj2;
        int width = ((Bitmap) obj2).getWidth();
        int i16 = this.f363194e;
        int height = ((Bitmap) h0Var.f292782d).getHeight();
        int i17 = this.f363195f;
        je0.a aVar2 = new je0.a();
        ThreadLocal threadLocal = je0.c.f279565a;
        aVar2.c(Boolean.TRUE);
        aVar2.c(this.f363196g);
        aVar2.c(Integer.valueOf(i17));
        aVar2.c(Integer.valueOf(i16));
        aVar2.c(Integer.valueOf((height - i17) / 2));
        aVar2.c(Integer.valueOf((width - i16) / 2));
        aVar2.c(bitmap);
        Object obj3 = new Object();
        ie0.a.d(obj3, aVar2.b(), "com/tencent/mm/plugin/vlog/ui/plugin/ThumbLoadingPlugin$showThumbLoading$1$2", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) aVar2.a(0), ((Integer) aVar2.a(1)).intValue(), ((Integer) aVar2.a(2)).intValue(), ((Integer) aVar2.a(3)).intValue(), ((Integer) aVar2.a(4)).intValue(), (Matrix) aVar2.a(5), ((Boolean) aVar2.a(6)).booleanValue());
        ie0.a.e(obj3, bitmapCreateBitmap, "com/tencent/mm/plugin/vlog/ui/plugin/ThumbLoadingPlugin$showThumbLoading$1$2", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
        return bitmapCreateBitmap;
    }
}
