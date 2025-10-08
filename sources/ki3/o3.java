package ki3;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class o3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ r3 f290170d;

    public o3(r3 r3Var) {
        this.f290170d = r3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r3 r3Var = this.f290170d;
        r3Var.f290226g.setVisibility(4);
        View view = r3Var.f290227h;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/RecordButtonPlugin$showPermissionAfterHint$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/recordvideo/plugin/RecordButtonPlugin$showPermissionAfterHint$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
