package m54;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.q;

/* loaded from: classes3.dex */
public final class d extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final d f302733d = new d();

    public d() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        Resources resources = a3.f181960a.getResources();
        ArrayList arrayList = new ArrayList();
        arrayList.add(null);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(R.drawable.btk));
        arrayList.add(resources);
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/textstatus/download/TextStatusLoader$unReadIcon$2", "invoke", "()Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;ILandroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource((Resources) arrayList.get(0), ((Integer) arrayList.get(1)).intValue(), (BitmapFactory.Options) arrayList.get(2));
        ie0.a.e(obj, bitmapDecodeResource, "com/tencent/mm/plugin/textstatus/download/TextStatusLoader$unReadIcon$2", "invoke", "()Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;ILandroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
        return bitmapDecodeResource;
    }
}
