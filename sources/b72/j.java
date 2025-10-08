package b72;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.anchormilestoneshare.view.AnchorMilestoneShareView;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes3.dex */
public final class j extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AnchorMilestoneShareView f12890d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f12891e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f12892f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(AnchorMilestoneShareView anchorMilestoneShareView, View view, View view2, Continuation continuation) {
        super(2, continuation);
        this.f12890d = anchorMilestoneShareView;
        this.f12891e = view;
        this.f12892f = view2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j(this.f12890d, this.f12891e, this.f12892f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Bitmap bitmapCreateBitmap;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        View view = this.f12891e;
        int width = view.getWidth();
        int height = view.getHeight();
        AnchorMilestoneShareView anchorMilestoneShareView = this.f12890d;
        if (anchorMilestoneShareView.f105720s == 0) {
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            ArrayList arrayList = new ArrayList();
            arrayList.add(config);
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(height));
            arrayList.add(Integer.valueOf(width));
            Object obj2 = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj2, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/controller/anchormilestoneshare/view/AnchorMilestoneShareView", "getBgBitmap", "(II)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
            ie0.a.e(obj2, bitmapCreateBitmap, "com/tencent/mm/plugin/finder/live/controller/anchormilestoneshare/view/AnchorMilestoneShareView", "getBgBitmap", "(II)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            kotlin.jvm.internal.o.f(bitmapCreateBitmap, "createBitmap(...)");
            new Canvas(bitmapCreateBitmap).drawColor(anchorMilestoneShareView.getResources().getColor(R.color.f35354v, null));
        } else {
            int i16 = width + (((int) (anchorMilestoneShareView.getResources().getDisplayMetrics().density * 28.0f)) * 2);
            int i17 = height + (((int) (anchorMilestoneShareView.getResources().getDisplayMetrics().density * 24.0f)) * 2);
            Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(config2);
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(Integer.valueOf(i17));
            arrayList2.add(Integer.valueOf(i16));
            Object obj3 = new Object();
            Collections.reverse(arrayList2);
            ie0.a.d(obj3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/controller/anchormilestoneshare/view/AnchorMilestoneShareView", "getBgBitmap", "(II)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList2.get(0)).intValue(), ((Integer) arrayList2.get(1)).intValue(), (Bitmap.Config) arrayList2.get(2));
            ie0.a.e(obj3, bitmapCreateBitmap, "com/tencent/mm/plugin/finder/live/controller/anchormilestoneshare/view/AnchorMilestoneShareView", "getBgBitmap", "(II)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            kotlin.jvm.internal.o.f(bitmapCreateBitmap, "createBitmap(...)");
            new Canvas(bitmapCreateBitmap).drawColor(-16777216);
        }
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setFilterBitmap(true);
        Bitmap bitmapW = com.tencent.mm.sdk.platformtools.x.W(view);
        if (bitmapW != null) {
            canvas.drawBitmap(bitmapW, (canvas.getWidth() - bitmapW.getWidth()) / 2.0f, (canvas.getHeight() - bitmapW.getHeight()) / 2.0f, paint);
        }
        z zVar = (z) ((LinkedHashMap) anchorMilestoneShareView.f105719r).getOrDefault(this.f12892f, null);
        Bitmap bitmap = zVar != null ? zVar.f12931b : null;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, (canvas.getWidth() - bitmap.getWidth()) / 2.0f, (canvas.getHeight() - bitmap.getHeight()) / 2.0f, paint);
        }
        return bitmapCreateBitmap;
    }
}
