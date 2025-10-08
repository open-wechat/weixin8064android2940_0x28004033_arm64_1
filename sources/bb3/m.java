package bb3;

import android.view.View;
import com.tencent.mm.plugin.mv.ui.MusicMvMakerUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public final class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MusicMvMakerUI f14038d;

    public m(MusicMvMakerUI musicMvMakerUI) {
        this.f14038d = musicMvMakerUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = MusicMvMakerUI.f142053v;
        View viewO6 = this.f14038d.O6();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewO6, arrayList.toArray(), "com/tencent/mm/plugin/mv/ui/MusicMvMakerUI$makeMediaThumbTransition$1$onAnimationEnd$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewO6.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewO6, "com/tencent/mm/plugin/mv/ui/MusicMvMakerUI$makeMediaThumbTransition$1$onAnimationEnd$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
