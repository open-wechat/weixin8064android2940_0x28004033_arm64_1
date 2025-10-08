package rv2;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class s3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ t3 f349947d;

    public s3(t3 t3Var) {
        this.f349947d = t3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        View view = this.f349947d.f349975a;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/game/media/GameVideoDownloadUI$5$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/game/media/GameVideoDownloadUI$5$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
