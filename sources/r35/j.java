package r35;

import android.graphics.Bitmap;
import android.os.Build;
import android.os.Looper;
import android.view.PixelCopy;
import android.view.SurfaceView;
import com.tencent.mm.sdk.platformtools.q3;
import di5.p;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.r;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes3.dex */
public final class j extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public Object f341849d;

    /* renamed from: e, reason: collision with root package name */
    public int f341850e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ SurfaceView f341851f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(SurfaceView surfaceView, Continuation continuation) {
        super(2, continuation);
        this.f341851f = surfaceView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j(this.f341851f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f341850e;
        if (i16 != 0) {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        SurfaceView surfaceView = this.f341851f;
        this.f341849d = surfaceView;
        this.f341850e = 1;
        r rVar = new r(uh5.f.b(this), 1);
        rVar.j();
        int width = surfaceView.getWidth();
        int height = surfaceView.getHeight();
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(height));
        arrayList.add(Integer.valueOf(width));
        Object obj2 = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj2, arrayList.toArray(), "com/tencent/mm/ui/snapshot/SnapShotUtilKt$captureSurfaceView$2$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj2, bitmapCreateBitmap, "com/tencent/mm/ui/snapshot/SnapShotUtilKt$captureSurfaceView$2$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        o.f(bitmapCreateBitmap, "createBitmap(...)");
        if (Build.VERSION.SDK_INT >= 26) {
            PixelCopy.request(surfaceView, bitmapCreateBitmap, new i(rVar, bitmapCreateBitmap), q3.createFreeHandler(Looper.getMainLooper()));
        } else {
            rVar.resumeWith(Result.m311constructorimpl(null));
        }
        Object objI = rVar.i();
        return objI == aVar ? aVar : objI;
    }
}
