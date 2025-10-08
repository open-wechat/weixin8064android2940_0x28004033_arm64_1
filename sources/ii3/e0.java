package ii3;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes12.dex */
public class e0 extends e {

    /* renamed from: y */
    public final ArrayList f270341y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(c65.b lifeCycleKeeper, ArrayList images, int i16) {
        super(lifeCycleKeeper, null);
        kotlin.jvm.internal.o.g(lifeCycleKeeper, "lifeCycleKeeper");
        kotlin.jvm.internal.o.g(images, "images");
        ArrayList arrayList = new ArrayList();
        this.f270341y = arrayList;
        arrayList.addAll(images);
        this.f270326j = i16;
    }

    @Override // ii3.e
    public boolean i() {
        return this instanceof d0;
    }

    @Override // ii3.e
    public Bitmap j(int i16) {
        ArrayList arrayList = this.f270341y;
        if (arrayList == null || arrayList.isEmpty()) {
            int i17 = this.f270330n;
            int i18 = this.f270331o;
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(config);
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(Integer.valueOf(i18));
            arrayList2.add(Integer.valueOf(i17));
            Object obj = new Object();
            Collections.reverse(arrayList2);
            ie0.a.d(obj, arrayList2.toArray(), "com/tencent/mm/plugin/recordvideo/model/audio/GetImageListRecommendAudioTask", "nextBitmap", "(I)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList2.get(0)).intValue(), ((Integer) arrayList2.get(1)).intValue(), (Bitmap.Config) arrayList2.get(2));
            ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/recordvideo/model/audio/GetImageListRecommendAudioTask", "nextBitmap", "(I)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            kotlin.jvm.internal.o.f(bitmapCreateBitmap, "createBitmap(...)");
            return bitmapCreateBitmap;
        }
        int i19 = this.f270323g[i16];
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        String str = (String) arrayList.get(i19);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(options);
        arrayList3.add(str);
        Object obj2 = new Object();
        Collections.reverse(arrayList3);
        ie0.a.d(obj2, arrayList3.toArray(), "com/tencent/mm/plugin/recordvideo/model/audio/GetImageListRecommendAudioTask", "nextBitmap", "(I)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeFile", "(Ljava/lang/String;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
        ie0.a.e(obj2, BitmapFactory.decodeFile((String) arrayList3.get(0), (BitmapFactory.Options) arrayList3.get(1)), "com/tencent/mm/plugin/recordvideo/model/audio/GetImageListRecommendAudioTask", "nextBitmap", "(I)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeFile", "(Ljava/lang/String;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
        options.inSampleSize = com.tencent.mm.sdk.platformtools.x.e(options.outWidth, options.outHeight, this.f270330n, this.f270331o);
        options.inJustDecodeBounds = false;
        Bitmap bitmapD = com.tencent.mm.graphics.e.d((String) arrayList.get(i19), options);
        if (bitmapD != null) {
            return bitmapD;
        }
        int i26 = this.f270330n;
        int i27 = this.f270331o;
        Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(config2);
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList4.add(Integer.valueOf(i27));
        arrayList4.add(Integer.valueOf(i26));
        Object obj3 = new Object();
        Collections.reverse(arrayList4);
        ie0.a.d(obj3, arrayList4.toArray(), "com/tencent/mm/plugin/recordvideo/model/audio/GetImageListRecommendAudioTask", "nextBitmap", "(I)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(((Integer) arrayList4.get(0)).intValue(), ((Integer) arrayList4.get(1)).intValue(), (Bitmap.Config) arrayList4.get(2));
        ie0.a.e(obj3, bitmapCreateBitmap2, "com/tencent/mm/plugin/recordvideo/model/audio/GetImageListRecommendAudioTask", "nextBitmap", "(I)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        kotlin.jvm.internal.o.f(bitmapCreateBitmap2, "createBitmap(...)");
        return bitmapCreateBitmap2;
    }

    @Override // ii3.e
    public void k() {
    }

    @Override // ii3.e
    public void m() {
        int i16 = this.f270326j;
        ei3.v vVar = ei3.v.f221696d;
        if (i16 == 10) {
            this.f270325i = 60000L;
        } else {
            this.f270325i = 15000L;
        }
        this.f270323g = new int[]{0, 0, 0};
        ArrayList arrayList = this.f270341y;
        if (arrayList.size() >= 3) {
            this.f270323g[1] = arrayList.size() / 2;
            this.f270323g[2] = arrayList.size() - 1;
        } else if (arrayList.size() == 2) {
            int[] iArr = this.f270323g;
            iArr[1] = 1;
            iArr[2] = 1;
        }
    }
}
