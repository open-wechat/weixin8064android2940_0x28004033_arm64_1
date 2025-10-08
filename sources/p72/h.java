package p72;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes2.dex */
public final class h extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f325611d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int[] f325612e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Bitmap bitmap, int[] iArr, Continuation continuation) {
        super(2, continuation);
        this.f325611d = bitmap;
        this.f325612e = iArr;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f325611d, this.f325612e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        int[] iArr = this.f325612e;
        int i16 = iArr[0];
        int i17 = iArr[2];
        int i18 = iArr[1];
        int i19 = iArr[3];
        je0.a aVar2 = new je0.a();
        ThreadLocal threadLocal = je0.c.f279565a;
        aVar2.c(Boolean.FALSE);
        aVar2.c(null);
        aVar2.c(Integer.valueOf(i19));
        aVar2.c(Integer.valueOf(i18));
        aVar2.c(Integer.valueOf(i17));
        aVar2.c(Integer.valueOf(i16));
        aVar2.c(this.f325611d);
        Object obj2 = new Object();
        ie0.a.d(obj2, aVar2.b(), "com/tencent/mm/plugin/finder/live/controller/screenshotshare/view/ScreenShotView$render$afterCropBitmap$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) aVar2.a(0), ((Integer) aVar2.a(1)).intValue(), ((Integer) aVar2.a(2)).intValue(), ((Integer) aVar2.a(3)).intValue(), ((Integer) aVar2.a(4)).intValue(), (Matrix) aVar2.a(5), ((Boolean) aVar2.a(6)).booleanValue());
        ie0.a.e(obj2, bitmapCreateBitmap, "com/tencent/mm/plugin/finder/live/controller/screenshotshare/view/ScreenShotView$render$afterCropBitmap$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
        return bitmapCreateBitmap;
    }
}
