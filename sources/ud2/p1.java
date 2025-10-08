package ud2;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class p1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final p1 f372338d = new p1();

    public p1() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        Resources resources = a3.f181964e;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(R.drawable.f38523c51));
        arrayList.add(resources);
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/view/span/FinderLiveUserLevelConfig$Companion$level100AnimParam$2", "invoke", "()Lcom/tencent/mm/plugin/finder/live/view/span/FinderLiveUserLevelConfig$HightLevelAnimParam;", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource((Resources) arrayList.get(0), ((Integer) arrayList.get(1)).intValue());
        ie0.a.e(obj, bitmapDecodeResource, "com/tencent/mm/plugin/finder/live/view/span/FinderLiveUserLevelConfig$Companion$level100AnimParam$2", "invoke", "()Lcom/tencent/mm/plugin/finder/live/view/span/FinderLiveUserLevelConfig$HightLevelAnimParam;", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
        kotlin.jvm.internal.o.f(bitmapDecodeResource, "decodeResource(...)");
        return new w1(bitmapDecodeResource, a3.f181964e.getColor(R.color.f35842nb), a3.f181964e.getColor(R.color.f35853nm), a3.f181964e.getColor(R.color.f35842nb), a3.f181964e.getColor(R.color.f35853nm), a3.f181964e.getColor(R.color.f35865ny), ((Number) ((oh5.n) c1.f372204k).getValue()).intValue(), a3.f181964e.getColor(R.color.BW_100_Alpha_0_1), a3.f181964e.getColor(R.color.UN_BW_0_Alpha_0_1));
    }
}
