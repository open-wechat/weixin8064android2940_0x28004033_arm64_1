package rv2;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class t1 implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d */
    public final /* synthetic */ a2 f349971d;

    public t1(a2 a2Var) {
        this.f349971d = a2Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        a2 a2Var = this.f349971d;
        a2Var.f349746p.dismiss();
        a2Var.c();
        View view = a2Var.f349739f;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/game/media/GamePublishGalleryView", "showWeakNetView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/game/media/GamePublishGalleryView", "showWeakNetView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        return false;
    }
}
