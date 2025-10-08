package he2;

import android.graphics.Bitmap;
import android.view.View;
import com.tencent.mm.plugin.finder.live.widget.bulletcommet.LightStartFrameLayout;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tav.core.AssetExtension;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LightStartFrameLayout f260882d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f260883e;

    public r(LightStartFrameLayout lightStartFrameLayout, Bitmap bitmap) {
        this.f260882d = lightStartFrameLayout;
        this.f260883e = bitmap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LightStartFrameLayout lightStartFrameLayout = this.f260882d;
        lightStartFrameLayout.getClass();
        Bitmap bitmap = this.f260883e;
        kotlin.jvm.internal.o.g(bitmap, "bitmap");
        i1 i1Var = lightStartFrameLayout.f111364e;
        if (i1Var == null) {
            i1Var = new i1(lightStartFrameLayout);
        }
        lightStartFrameLayout.f111364e = i1Var;
        m2.j(i1Var.f260822b, "play!", null);
        i1Var.f260824d = bitmap;
        if (i1Var.f260823c) {
            return;
        }
        i1Var.f260823c = true;
        View view = i1Var.f260821a;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/bulletcommet/LightStarProxy", AssetExtension.SCENE_PLAY, "(Landroid/graphics/Bitmap;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/bulletcommet/LightStarProxy", AssetExtension.SCENE_PLAY, "(Landroid/graphics/Bitmap;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        i1Var.f260821a.post(new f1(i1Var));
    }
}
