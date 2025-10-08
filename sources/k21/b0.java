package k21;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class b0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ c0 f285754d;

    public b0(c0 c0Var) {
        this.f285754d = c0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/custom_loading/MagicGameLoadingImpl$setUpDefaultView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("MicroMsg.MagicGameLoadingImpl", "[gameload] requestFullScreen", null);
        e eVar = this.f285754d.f285770n;
        if (eVar != null) {
            ((h) eVar).f285778b.f285772b.f79178z2.c();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/custom_loading/MagicGameLoadingImpl$setUpDefaultView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
