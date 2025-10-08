package mr0;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import j7.r3;
import j7.t2;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes8.dex */
public final class o extends lj0.b {
    @Override // jj0.i
    public rj0.g a(mj0.n targetView, fj0.h reaper, tj0.f input) throws IOException {
        kotlin.jvm.internal.o.g(targetView, "targetView");
        kotlin.jvm.internal.o.g(reaper, "reaper");
        kotlin.jvm.internal.o.g(input, "input");
        t2 t2VarG = new r3().g(input.b(), true);
        int iCeil = (int) Math.ceil(t2VarG.c());
        int iCeil2 = (int) Math.ceil(t2VarG.b());
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(iCeil2));
        arrayList.add(Integer.valueOf(iCeil));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/utils/McSvgLoader$SvgBitmapProducer", "asResource", "(Lcom/tencent/mm/loader/impr/target/ViewWeakHolder;Lcom/tencent/mm/loader/Reaper;Lcom/tencent/mm/loader/model/datasource/DataSource;)Lcom/tencent/mm/loader/model/Resource;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/mj_publisher/finder/utils/McSvgLoader$SvgBitmapProducer", "asResource", "(Lcom/tencent/mm/loader/impr/target/ViewWeakHolder;Lcom/tencent/mm/loader/Reaper;Lcom/tencent/mm/loader/model/datasource/DataSource;)Lcom/tencent/mm/loader/model/Resource;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        kotlin.jvm.internal.o.f(bitmapCreateBitmap, "createBitmap(...)");
        t2VarG.f(new Canvas(bitmapCreateBitmap));
        return new rj0.g(bitmapCreateBitmap);
    }
}
