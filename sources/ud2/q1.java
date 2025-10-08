package ud2;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class q1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final q1 f372343d = new q1();

    public q1() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        Resources resources = a3.f181964e;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(R.drawable.f38522c50));
        arrayList.add(resources);
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/view/span/FinderLiveUserLevelConfig$Companion$level70AnimParam$2", "invoke", "()Lcom/tencent/mm/plugin/finder/live/view/span/FinderLiveUserLevelConfig$HightLevelAnimParam;", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource((Resources) arrayList.get(0), ((Integer) arrayList.get(1)).intValue());
        ie0.a.e(obj, bitmapDecodeResource, "com/tencent/mm/plugin/finder/live/view/span/FinderLiveUserLevelConfig$Companion$level70AnimParam$2", "invoke", "()Lcom/tencent/mm/plugin/finder/live/view/span/FinderLiveUserLevelConfig$HightLevelAnimParam;", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
        kotlin.jvm.internal.o.f(bitmapDecodeResource, "decodeResource(...)");
        int color = a3.f181964e.getColor(R.color.f35846nf);
        int color2 = a3.f181964e.getColor(R.color.f35857nq);
        int color3 = a3.f181964e.getColor(R.color.f35845ne);
        int color4 = a3.f181964e.getColor(R.color.f35856np);
        int color5 = a3.f181964e.getColor(R.color.f35866nz);
        c1 c1Var = c1.f372194a;
        return new w1(bitmapDecodeResource, color, color2, color3, color4, color5, ((Number) ((oh5.n) c1.f372200g).getValue()).intValue(), a3.f181964e.getColor(R.color.BW_100_Alpha_0_3), a3.f181964e.getColor(R.color.f35864nx));
    }
}
