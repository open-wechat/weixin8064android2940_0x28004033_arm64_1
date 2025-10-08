package b32;

import android.graphics.Bitmap;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public final class j implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f11566a;

    public j(View view) {
        this.f11566a = view;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        Bitmap.Config config = bitmap != null ? bitmap.getConfig() : null;
        if (config == null) {
            m2.j("FinderLoaderApi", "setBlurBitmap error, result is null!", null);
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Boolean.TRUE);
        arrayList.add(config);
        Collections.reverse(arrayList);
        ie0.a.d(bitmap, arrayList.toArray(), "com/tencent/mm/plugin/finder/api/FinderLoaderApi$loadImageForSns$1", "onImageLoadComplete", "(Lcom/tencent/mm/loader/model/data/DataItem;Lcom/tencent/mm/loader/impr/target/ViewWeakHolder;Landroid/graphics/Bitmap;)V", "android/graphics/Bitmap_EXEC_", "copy", "(Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;");
        Bitmap bitmapCopy = bitmap.copy((Bitmap.Config) arrayList.get(0), ((Boolean) arrayList.get(1)).booleanValue());
        ie0.a.e(bitmap, bitmapCopy, "com/tencent/mm/plugin/finder/api/FinderLoaderApi$loadImageForSns$1", "onImageLoadComplete", "(Lcom/tencent/mm/loader/model/data/DataItem;Lcom/tencent/mm/loader/impr/target/ViewWeakHolder;Landroid/graphics/Bitmap;)V", "android/graphics/Bitmap_EXEC_", "copy", "(Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;");
        ah0.v.V(new i(this.f11566a, bitmapCopy));
    }
}
