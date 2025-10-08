package v52;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.FinderLiveViewCallback;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class w3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveViewCallback f378703d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w3(FinderLiveViewCallback finderLiveViewCallback) {
        super(0);
        this.f378703d = finderLiveViewCallback;
    }

    @Override // di5.a
    public Object invoke() {
        je2.a aVar = new je2.a();
        AppCompatActivity context = this.f378703d.f105644f.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ArrayList arrayList = aVar.f279573a;
        int size = arrayList.size();
        Integer numValueOf = Integer.valueOf(R.drawable.br7);
        if (size == 0) {
            Resources resources = context.getResources();
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(Integer.valueOf(R.drawable.f38694br3));
            arrayList2.add(resources);
            Object obj = new Object();
            Collections.reverse(arrayList2);
            ie0.a.d(obj, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/widget/manager/ConfettiBitmapManager", "initBitmapList", "(Landroid/content/Context;)V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
            Bitmap bitmapDecodeResource = BitmapFactory.decodeResource((Resources) arrayList2.get(0), ((Integer) arrayList2.get(1)).intValue());
            ie0.a.e(obj, bitmapDecodeResource, "com/tencent/mm/plugin/finder/live/widget/manager/ConfettiBitmapManager", "initBitmapList", "(Landroid/content/Context;)V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
            int i16 = xi0.i.f423960a;
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeResource, i16, i16, true);
            kotlin.jvm.internal.o.f(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
            Resources resources2 = context.getResources();
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(Integer.valueOf(R.drawable.f38695br4));
            arrayList3.add(resources2);
            Object obj2 = new Object();
            Collections.reverse(arrayList3);
            ie0.a.d(obj2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/widget/manager/ConfettiBitmapManager", "initBitmapList", "(Landroid/content/Context;)V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
            Bitmap bitmapDecodeResource2 = BitmapFactory.decodeResource((Resources) arrayList3.get(0), ((Integer) arrayList3.get(1)).intValue());
            ie0.a.e(obj2, bitmapDecodeResource2, "com/tencent/mm/plugin/finder/live/widget/manager/ConfettiBitmapManager", "initBitmapList", "(Landroid/content/Context;)V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
            Bitmap bitmapCreateScaledBitmap2 = Bitmap.createScaledBitmap(bitmapDecodeResource2, i16, i16, true);
            kotlin.jvm.internal.o.f(bitmapCreateScaledBitmap2, "createScaledBitmap(...)");
            Resources resources3 = context.getResources();
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(Integer.valueOf(R.drawable.br5));
            arrayList4.add(resources3);
            Object obj3 = new Object();
            Collections.reverse(arrayList4);
            ie0.a.d(obj3, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/widget/manager/ConfettiBitmapManager", "initBitmapList", "(Landroid/content/Context;)V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
            Bitmap bitmapDecodeResource3 = BitmapFactory.decodeResource((Resources) arrayList4.get(0), ((Integer) arrayList4.get(1)).intValue());
            ie0.a.e(obj3, bitmapDecodeResource3, "com/tencent/mm/plugin/finder/live/widget/manager/ConfettiBitmapManager", "initBitmapList", "(Landroid/content/Context;)V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
            Bitmap bitmapCreateScaledBitmap3 = Bitmap.createScaledBitmap(bitmapDecodeResource3, i16, i16, true);
            kotlin.jvm.internal.o.f(bitmapCreateScaledBitmap3, "createScaledBitmap(...)");
            Resources resources4 = context.getResources();
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(Integer.valueOf(R.drawable.br6));
            arrayList5.add(resources4);
            Object obj4 = new Object();
            Collections.reverse(arrayList5);
            ie0.a.d(obj4, arrayList5.toArray(), "com/tencent/mm/plugin/finder/live/widget/manager/ConfettiBitmapManager", "initBitmapList", "(Landroid/content/Context;)V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
            Bitmap bitmapDecodeResource4 = BitmapFactory.decodeResource((Resources) arrayList5.get(0), ((Integer) arrayList5.get(1)).intValue());
            ie0.a.e(obj4, bitmapDecodeResource4, "com/tencent/mm/plugin/finder/live/widget/manager/ConfettiBitmapManager", "initBitmapList", "(Landroid/content/Context;)V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
            Bitmap bitmapCreateScaledBitmap4 = Bitmap.createScaledBitmap(bitmapDecodeResource4, i16, i16, true);
            kotlin.jvm.internal.o.f(bitmapCreateScaledBitmap4, "createScaledBitmap(...)");
            Resources resources5 = context.getResources();
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add(numValueOf);
            arrayList6.add(resources5);
            Object obj5 = new Object();
            Collections.reverse(arrayList6);
            ie0.a.d(obj5, arrayList6.toArray(), "com/tencent/mm/plugin/finder/live/widget/manager/ConfettiBitmapManager", "initBitmapList", "(Landroid/content/Context;)V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
            Bitmap bitmapDecodeResource5 = BitmapFactory.decodeResource((Resources) arrayList6.get(0), ((Integer) arrayList6.get(1)).intValue());
            ie0.a.e(obj5, bitmapDecodeResource5, "com/tencent/mm/plugin/finder/live/widget/manager/ConfettiBitmapManager", "initBitmapList", "(Landroid/content/Context;)V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
            Bitmap bitmapCreateScaledBitmap5 = Bitmap.createScaledBitmap(bitmapDecodeResource5, i16, i16, true);
            kotlin.jvm.internal.o.f(bitmapCreateScaledBitmap5, "createScaledBitmap(...)");
            Resources resources6 = context.getResources();
            ArrayList arrayList7 = new ArrayList();
            arrayList7.add(Integer.valueOf(R.drawable.br8));
            arrayList7.add(resources6);
            Object obj6 = new Object();
            Collections.reverse(arrayList7);
            ie0.a.d(obj6, arrayList7.toArray(), "com/tencent/mm/plugin/finder/live/widget/manager/ConfettiBitmapManager", "initBitmapList", "(Landroid/content/Context;)V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
            Bitmap bitmapDecodeResource6 = BitmapFactory.decodeResource((Resources) arrayList7.get(0), ((Integer) arrayList7.get(1)).intValue());
            ie0.a.e(obj6, bitmapDecodeResource6, "com/tencent/mm/plugin/finder/live/widget/manager/ConfettiBitmapManager", "initBitmapList", "(Landroid/content/Context;)V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
            Bitmap bitmapCreateScaledBitmap6 = Bitmap.createScaledBitmap(bitmapDecodeResource6, i16, i16, true);
            kotlin.jvm.internal.o.f(bitmapCreateScaledBitmap6, "createScaledBitmap(...)");
            arrayList.add(bitmapCreateScaledBitmap);
            arrayList.add(bitmapCreateScaledBitmap2);
            arrayList.add(bitmapCreateScaledBitmap3);
            arrayList.add(bitmapCreateScaledBitmap4);
            arrayList.add(bitmapCreateScaledBitmap5);
            arrayList.add(bitmapCreateScaledBitmap6);
        }
        ArrayList arrayList8 = aVar.f279574b;
        if (arrayList8.size() == 0) {
            Resources resources7 = context.getResources();
            ArrayList arrayList9 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList9.add(numValueOf);
            arrayList9.add(resources7);
            Object obj7 = new Object();
            Collections.reverse(arrayList9);
            ie0.a.d(obj7, arrayList9.toArray(), "com/tencent/mm/plugin/finder/live/widget/manager/ConfettiBitmapManager", "initBitmapList", "(Landroid/content/Context;)V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
            Bitmap bitmapDecodeResource7 = BitmapFactory.decodeResource((Resources) arrayList9.get(0), ((Integer) arrayList9.get(1)).intValue());
            ie0.a.e(obj7, bitmapDecodeResource7, "com/tencent/mm/plugin/finder/live/widget/manager/ConfettiBitmapManager", "initBitmapList", "(Landroid/content/Context;)V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
            int i17 = xi0.i.f423960a;
            Bitmap bitmapCreateScaledBitmap7 = Bitmap.createScaledBitmap(bitmapDecodeResource7, i17, i17, true);
            kotlin.jvm.internal.o.f(bitmapCreateScaledBitmap7, "createScaledBitmap(...)");
            Resources resources8 = context.getResources();
            ArrayList arrayList10 = new ArrayList();
            arrayList10.add(Integer.valueOf(R.drawable.br9));
            arrayList10.add(resources8);
            Object obj8 = new Object();
            Collections.reverse(arrayList10);
            ie0.a.d(obj8, arrayList10.toArray(), "com/tencent/mm/plugin/finder/live/widget/manager/ConfettiBitmapManager", "initBitmapList", "(Landroid/content/Context;)V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
            Bitmap bitmapDecodeResource8 = BitmapFactory.decodeResource((Resources) arrayList10.get(0), ((Integer) arrayList10.get(1)).intValue());
            ie0.a.e(obj8, bitmapDecodeResource8, "com/tencent/mm/plugin/finder/live/widget/manager/ConfettiBitmapManager", "initBitmapList", "(Landroid/content/Context;)V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
            Bitmap bitmapCreateScaledBitmap8 = Bitmap.createScaledBitmap(bitmapDecodeResource8, i17, i17, true);
            kotlin.jvm.internal.o.f(bitmapCreateScaledBitmap8, "createScaledBitmap(...)");
            arrayList8.add(bitmapCreateScaledBitmap7);
            arrayList8.add(bitmapCreateScaledBitmap8);
        }
        return aVar;
    }
}
