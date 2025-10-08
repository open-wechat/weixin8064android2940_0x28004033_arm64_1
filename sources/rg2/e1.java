package rg2;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.View;
import com.tencent.mm.autogen.events.FinderLiveSquareRefreshedEvent;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class e1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f345690d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z1 f345691e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(z1 z1Var, Continuation continuation) {
        super(2, continuation);
        this.f345691e = z1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e1(this.f345691e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f345690d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f345690d = 1;
            if (kotlinx.coroutines.j1.b(300L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        MMActivity activity = this.f345691e.f345863a;
        kotlin.jvm.internal.o.g(activity, "activity");
        View decorView = activity.getWindow().getDecorView();
        kotlin.jvm.internal.o.f(decorView, "getDecorView(...)");
        int width = decorView.getWidth();
        int height = decorView.getHeight();
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(height));
        arrayList.add(Integer.valueOf(width));
        Object obj2 = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj2, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/FinderLiveScreenShotOperations", "takeScreenShot", "(Landroid/app/Activity;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj2, bitmapCreateBitmap, "com/tencent/mm/plugin/finder/assist/FinderLiveScreenShotOperations", "takeScreenShot", "(Landroid/app/Activity;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        kotlin.jvm.internal.o.f(bitmapCreateBitmap, "createBitmap(...)");
        decorView.draw(new Canvas(bitmapCreateBitmap));
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveEntranceFragmentViewCallback", "take screenshot successfully", null);
        FinderLiveSquareRefreshedEvent finderLiveSquareRefreshedEvent = new FinderLiveSquareRefreshedEvent();
        finderLiveSquareRefreshedEvent.f51638g.f214461a = bitmapCreateBitmap;
        finderLiveSquareRefreshedEvent.e();
        return oh5.f0.f319900a;
    }
}
